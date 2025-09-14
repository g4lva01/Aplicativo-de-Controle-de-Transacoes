package org;

import org.expcetion.AccountNotFoundException;
import org.expcetion.NotFoundsEnoughException;
import org.repository.AccountRepository;
import org.repository.InvestmentRepository;
import org.model.AccountWallet;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

import static java.util.concurrent.TimeUnit.SECONDS;

public class Main {
    private final static AccountRepository accountRepository = new AccountRepository();
    private final static InvestmentRepository investmentRepository = new InvestmentRepository();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
       System.out.println("Olá seja bem vindo ao GS Bank");
       while (true) {
           System.out.println("Selecione a operação desejada:");
           System.out.println("01 - Criar uma conta");
           System.out.println("02 - criar um investimento");
           System.out.println("03 - fazer um investimento");
           System.out.println("04 - depositar na conta");
           System.out.println("05 - sacar da conta");
           System.out.println("06 - transferencia entre conta");
           System.out.println("07 - investir");
           System.out.println("08 - sacar investimento");
           System.out.println("09 - listar contas");
           System.out.println("10 - listar investimentos");
           System.out.println("11 - listar carteiras de investimento");
           System.out.println("12 - atualizar investimento");
           System.out.println("13 - historico de conta");
           System.out.println("14 - sair");
           var option = sc.nextLine();
           switch (option) {
               case "01": createAccount();
               case "02": createInvestment();
               case "03": createWalletInvestment();
               case "04": deposit();
               case "05": withdraw();
               case "06": transferToAccount();
               case "07": incInvestment();
               case "08": rescueInvestment();
               case "09": accountRepository.list().forEach(System.out::println);
               case "10": investmentRepository.list().forEach(System.out::println);
               case "11": investmentRepository.listWallets().forEach(System.out::println);
               case "12": {
                   investmentRepository.updateAmount();
                   System.out.println("Investimento reajustado com sucesso!");
               }
               case "13": checkHistory();
               case "14": System.exit(0);
               default: System.out.println("Opção inválida");
           }
       }
    }

    private static void createAccount() {
        System.out.println("Informe as chaves pix (separadas por ';')");
        var pix = Arrays.stream(sc.next().split(";")).toList();
        System.out.println("Informe o valor inicial de deposito");
        var amount = sc.nextLong();
        var wallet = accountRepository.create(pix,amount);
        System.out.println("Conta criada: "+wallet);
    }

    private static void createInvestment() {
        System.out.println("Informe a taxa do investimento");
        var tax = sc.nextLong();
        System.out.println("Informe o valor inicial de deposito");
        var initialFunds = sc.nextLong();
        var investment = investmentRepository.create(tax,initialFunds);
        System.out.println("Investimento criado: "+ investment);
    }

    private static void withdraw() {
        System.out.println("Informe a chave pix da conta para saque: ");
        var pix = sc.next();
        System.out.println("Informe o valor que será sacado: ");
        var amount = sc.nextLong();
        try {
            accountRepository.withdraw(pix,amount);
        } catch (NotFoundsEnoughException |  AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void deposit() {
        System.out.println("Informe a chave pix da conta para deposito: ");
        var pix = sc.next();
        System.out.println("Informe o valor que será depositado: ");
        var amount = sc.nextLong();
        try {
            accountRepository.deposit(pix,amount);
        } catch (AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void transferToAccount() {
        System.out.println("Informe a chave pix da conta de origem: ");
        var source = sc.next();
        System.out.println("Informe a chave pix da conta de destino: ");
        var target = sc.next();
        System.out.println("Informe o valor que será depositado: ");
        var amount = sc.nextLong();
        try {
            accountRepository.transferMoney(source, target,amount);
        } catch (AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void createWalletInvestment() {
        System.out.println("Informe a chave pix da conta: ");
        var pix = sc.next();
        var account = accountRepository.findByPix(pix);
        System.out.println("Informe o identiifcador do investimento: ");
        var investmentId = sc.nextInt();
        var investementWallet = investmentRepository.initInvestment(account, investmentId);
        System.out.println("Conta de investimento criado: "+investementWallet);
    }

    private static void incInvestment() {
        System.out.println("Informe a chave pix da conta para investimento: ");
        var pix = sc.next();
        System.out.println("Informe o valor que será investido: ");
        var amount = sc.nextLong();
        try {
            investmentRepository.deposit(pix,amount);
        } catch (AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void rescueInvestment() {
        System.out.println("Informe a chave pix da conta para resgate do investimento: ");
        var pix = sc.next();
        System.out.println("Informe o valor que será sacado: ");
        var amount = sc.nextLong();
        try {
            investmentRepository.withdraw(pix,amount);
        } catch (NotFoundsEnoughException |  AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void checkHistory() {
        System.out.println("Informe a chave pix da conta para verificar extrato: ");
        var pix = sc.next();
        AccountWallet wallet;
        try {
            wallet = accountRepository.findByPix(pix);
            var audit = wallet.getFinancialTransactions();
            var group = audit.stream().collect(Collections.groupingBy(t -> t.createdAt().truncatedTo(SECONDS)));
        } catch (AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }
}