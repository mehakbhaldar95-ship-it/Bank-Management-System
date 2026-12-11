package main;


import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private Customer customer;
    private JLabel balanceLabel;

    public Dashboard(Customer customer) {

        this.customer = customer;

        setTitle("Bank Management System - Dashboard");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel heading = new JLabel("Welcome to Bank Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel detailsPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        JLabel nameLabel = new JLabel(
                "Customer Name: " + customer.getName());

        JLabel accountLabel = new JLabel(
                "Account Number: " + customer.getAccountNumber());

        balanceLabel = new JLabel(
                "Available Balance: ₹" + customer.getBalance());

        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        accountLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));

        detailsPanel.add(nameLabel);
        detailsPanel.add(accountLabel);
        detailsPanel.add(balanceLabel);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 15, 15));

        JButton detailsButton = new JButton("Account Details");
        JButton bankingButton = new JButton("Banking Services");
        JButton historyButton = new JButton("Transaction History");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(detailsButton);
        buttonPanel.add(bankingButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(logoutButton);

        detailsButton.addActionListener(e -> showAccountDetails());

        bankingButton.addActionListener(e -> {
            new BankGUI(customer);
            dispose();
        });

        historyButton.addActionListener(e -> {
            new TransactionHistory(customer.getTransactions());
        });

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                new LoginPage();
                dispose();
            }
        });

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    private void showAccountDetails() {

        JOptionPane.showMessageDialog(
                this,
                "Customer Name: " + customer.getName()
                + "\nAccount Number: " + customer.getAccountNumber()
                + "\nUsername: " + customer.getUsername()
                + "\nCurrent Balance: ₹" + customer.getBalance(),
                "Account Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
