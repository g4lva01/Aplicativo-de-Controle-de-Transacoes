package org.repository;

import org.expcetion.NotFoundsEnoughException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.model.Money;
import org.model.MoneyAudit;
import org.model.Wallet;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static org.model.BankService.ACCOUNT;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CommonsRepository {
    public static void checkFundsForTransaction(final Wallet source, final long amount){
        if (source.getFunds() < amount){
            throw new NotFoundsEnoughException("Sua conta não tem dinheiro o suficente para realizar essa transação");
        }
    }

    public static List<Money> generateMoney(final UUID transactionId, final long funds, final String description){
        var history = new MoneyAudit(transactionId, ACCOUNT, description, OffsetDateTime.now());
        return Stream.generate(() -> new Money(history)).limit(funds).toList();
    }
}
