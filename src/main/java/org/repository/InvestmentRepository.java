package org.repository;

import org.expcetion.AccountWithInvestmentException;
import org.expcetion.InvestmentNotFoundException;
import org.expcetion.WalletNotFoundException;
import org.model.Investment;
import org.model.InvestmentWallet;
import org.model.AccountWallet;

import java.util.ArrayList;
import java.util.List;

import static org.repository.CommonsRepository.checkFundsForTransaction;

public class InvestmentRepository {
    private long nextId;
    private final List<Investment> investments = new ArrayList<>();
    private final List<InvestmentWallet> wallets = new ArrayList<>();

    public List<Investment> list() {
        return this.investments;
    }

    public List<InvestmentWallet> listWallets() {
        return this.wallets;
    }

    public InvestmentWallet findWalletAccountPix(final String pix) {
        return wallets.stream().filter(w -> w.getAccount().getPix().contains(pix))
                .findFirst()
                .orElseThrow(() -> new WalletNotFoundException("A carteira não foi encontrada"));
    }

    public Investment findById(final long id) {
        return investments.stream().filter(a -> a.id() == id).findFirst()
                .orElseThrow(() -> new InvestmentNotFoundException("O investimento '"+id+"' não foi encontrado"));
    }

    public void updateAmount() {
        wallets.forEach(w -> w.updateAmount(w.getInvestment().tax()));
    }

    public InvestmentWallet withdraw(final String pix, final long funds) {
        var wallet = findWalletAccountPix(pix);
        checkFundsForTransaction(wallet, funds);
        wallet.getAccount().addMoney(wallet.reduceMoney(funds), wallet.getService(), "saque de investimentos");
        if (wallet.getFunds() == 0) {
            wallets.remove(wallet);
        }
        return wallet;
    }

    public InvestmentWallet deposit(final AccountWallet account, final long funds) {
        var accountsInUse = wallets.stream().map(InvestmentWallet::getAccount).toList();
        if (accountsInUse.contains(account)) {
            throw new AccountWithInvestmentException("A conta '"+account+"' já possui um investimento");
        }
        var wallet = findWalletAccountPix(pix);
        wallet.addMoney(wallet.getAccount().reduceMoney(funds), wallet.getService(), "Investimento");
        return wallet;
    }

    public Investment create(final long tax, final long initialFunds) {
        this.nextId ++;
        var investment = new Investment(this.nextId, tax, initialFunds);
        investments.add(investment);
        return investment;
    }

    public InvestmentWallet initInvestment(final  AccountWallet account, final long id) {
        var investment = findById(id);
        checkFundsForTransaction(account, investment.initialFunds());
        var wallet = new InvestmentWallet(investment,  account, investment.initialFunds());
        wallets.add(wallet);
        return wallet;
    }
}
