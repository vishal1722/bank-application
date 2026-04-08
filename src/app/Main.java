package app;

import domain.Transaction;
import service.BankService;
import service.impl.BankServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        BankService bankService = new BankServiceImpl();

        boolean running = true;
        System.out.println("Welcome To Bank");

        while (running) {

            System.out.println("""
1) Open Account
2) Deposit
3) Withdraw
4) Account Statement
5) List Accounts
0) Exit
""");

            System.out.print("Choose: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> openAccount(bankService);
                case "2" -> deposit(bankService);
                case "3" -> withdraw(bankService);
                case "4" -> statement(bankService);
                case "5" -> list(bankService);
                case "0" -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void openAccount(BankService bankService) {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Type: ");
        String type = sc.nextLine();

        String accNo = bankService.openAccount(name, email, type);
        System.out.println("Account Created: " + accNo);
    }

    private static void deposit(BankService bankService) {
        System.out.print("Account: ");
        String acc = sc.nextLine();

        System.out.print("Amount: ");
        Double amt = Double.valueOf(sc.nextLine());

        bankService.deposit(acc, amt, "Deposit");
        System.out.println("Deposited!");
    }

    private static void withdraw(BankService bankService) {
        System.out.print("Account: ");
        String acc = sc.nextLine();

        System.out.print("Amount: ");
        Double amt = Double.valueOf(sc.nextLine());

        bankService.withdraw(acc, amt);
        System.out.println("Withdraw Done!");
    }

    private static void statement(BankService bankService) {
        System.out.print("Account: ");
        String acc = sc.nextLine();

        List<Transaction> list = bankService.getStatement(acc);

        list.forEach(tx ->
                System.out.println(tx.getType() + " | " + tx.getAmount() + " | " + tx.getTimestamp())
        );
    }

    private static void list(BankService bankService) {
        bankService.listAccounts().forEach(a ->
                System.out.println(a.getAccountNumber() + " | " + a.getBalance())
        );
    }
}