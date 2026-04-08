package service.impl;

import domain.*;
import repository.*;
import service.BankService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {

    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();

    @Override
    public String openAccount(String name, String email, String accountType) {

        String accountNumber = getAccountNumber();
        Double balance = 0.0;
        String customerId = UUID.randomUUID().toString();

        Account account = new Account(accountNumber, accountType, balance, customerId);
        accountRepository.save(account);

        return accountNumber;
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String note) {

        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Not Found: " + accountNumber));

        account.setBalance(account.getBalance() + amount);

        Transaction tx = new Transaction(
                accountNumber,
                amount,
                UUID.randomUUID().toString(),
                note,
                LocalDateTime.now(),
                Type.DEPOSIT
        );

        transactionRepository.save(tx);
    }

    @Override
    public void withdraw(String accountNumber, Double amount) {

        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Not Found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance!");
        }

        account.setBalance(account.getBalance() - amount);

        Transaction tx = new Transaction(
                accountNumber,
                amount,
                UUID.randomUUID().toString(),
                "Withdraw",
                LocalDateTime.now(),
                Type.WITHDRAWN
        );

        transactionRepository.save(tx);
    }

    @Override
    public List<Transaction> getStatement(String accountNumber) {
        return transactionRepository.findByAccount(accountNumber);


    }


    private String getAccountNumber() {
        int size = accountRepository.findAll().size() + 1;
        return String.format("AC%06d", size);
    }
}