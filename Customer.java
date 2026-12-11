package main;


import java.io.Serializable;
import java.util.ArrayList;

public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String accountNumber;
    private String username;
    private String password;
    private double balance;

    private ArrayList<String> transactions;

    public Customer(String name, String accountNumber,
                    String username, String password) {

        this.name = name;
        this.accountNumber = accountNumber;
        this.username = username;
        this.password = password;
        this.balance = 5000.00;

        transactions = new ArrayList<>();
        transactions.add("Account Created - ₹5000.00");
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getUsername() {
        return username;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<String> getTransactions() {
        return transactions;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactions.add("Deposited: ₹" + amount);

        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        transactions.add("Withdrawn: ₹" + amount);

        return true;
    }
}
