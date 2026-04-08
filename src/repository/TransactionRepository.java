package repository;

import domain.Transaction;

import java.util.*;

public class TransactionRepository {



    private final Map<String, List<Transaction>> txByAccount = new HashMap<>();

    public void save(Transaction tx) {
        txByAccount
                .computeIfAbsent(tx.getAccountNumber(), k -> new ArrayList<>())
                .add(tx);
    }

    public List<Transaction> findByAccount(String accountNumber) {
        return txByAccount.getOrDefault(accountNumber, new ArrayList<>());
    }
}