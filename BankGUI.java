package main;


import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {

    private Customer customer;
    private JLabel balanceLabel;

    public BankGUI(Customer customer) {

        this.customer = customer;

        setTitle("Bank Management System - Banking Services");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 50, 25, 50));

        JLabel heading = new JLabel("Banking Services");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton depositButton = new JButton("Deposit Money");
        JButton withdrawButton = new JButton("Withdraw Money");
        JButton checkBalanceButton = new JButton("Check Balance");
        JButton historyButton = new JButton("Transaction History");
        JButton backButton = new JButton("Back to Dashboard");

        updateBalance();

        panel.add(heading);
        panel.add(balanceLabel);
        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(checkBalanceButton);
        panel.add(historyButton);

        add(panel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Deposit Button
        depositButton.addActionListener(e -> depositMoney());

        // Withdraw Button
        withdrawButton.addActionListener(e -> withdrawMoney());

        // Check Balance Button
        checkBalanceButton.addActionListener(e -> checkBalance());

        // Transaction History Button
        historyButton.addActionListener(e -> {
            new TransactionHistory(customer.getTransactions());
        });

        // Back Button
        backButton.addActionListener(e -> {
            new Dashboard(customer);
            dispose();
        });

        setVisible(true);
    }

    private void depositMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter amount to deposit:");

        if (input == null) {
            return;
        }

        try {
            double amount = Double.parseDouble(input.trim());

            if (customer.deposit(amount)) {

                CustomerStore.saveCustomers();
                updateBalance();

                JOptionPane.showMessageDialog(
                        this,
                        "Deposit Successful!\nAmount: ₹" + amount
                        + "\nNew Balance: ₹" + customer.getBalance());

            } else {

                JOptionPane.showMessageDialog(
                        this, "Please enter a valid positive amount!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid number!");
        }
    }

    private void withdrawMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter amount to withdraw:");

        if (input == null) {
            return;
        }

        try {
            double amount = Double.parseDouble(input.trim());

            if (customer.withdraw(amount)) {

                CustomerStore.saveCustomers();
                updateBalance();

                JOptionPane.showMessageDialog(
                        this,
                        "Withdrawal Successful!\nAmount: ₹" + amount
                        + "\nRemaining Balance: ₹" + customer.getBalance());

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid amount or insufficient balance!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid number!");
        }
    }

    private void checkBalance() {

        JOptionPane.showMessageDialog(
                this,
                "Current Balance: ₹" + customer.getBalance(),
                "Balance Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateBalance() {

        balanceLabel.setText(
                "Available Balance: ₹" + customer.getBalance());
    }
}
