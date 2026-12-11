package main;


import javax.swing.*;
import java.awt.*;

public class RegisterPage extends JFrame {

    private JTextField nameField;
    private JTextField accountField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public RegisterPage() {

        setTitle("Bank Management System - Registration");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Create New Account");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        nameField = new JTextField();
        accountField = new JTextField();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton registerButton = new JButton("Register");
        JButton loginButton = new JButton("Go to Login");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Account Number:"));
        panel.add(accountField);

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(registerButton);
        panel.add(loginButton);

        add(panel);

        registerButton.addActionListener(e -> registerCustomer());

        loginButton.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        setVisible(true);
    }

    private void registerCustomer() {

        String name = nameField.getText().trim();
        String accountNumber = accountField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || accountNumber.isEmpty()
                || username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all fields.");

            return;
        }

        if (!accountNumber.matches("\\d+")) {

            JOptionPane.showMessageDialog(
                    this, "Account number must contain digits only.");

            return;
        }

        if (password.length() < 4) {

            JOptionPane.showMessageDialog(
                    this, "Password must be at least 4 characters.");

            return;
        }

        Customer customer = new Customer(
                name, accountNumber, username, password);

        boolean added = CustomerStore.addCustomer(customer);

        if (added) {

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful!\n\n"
                    + "Name: " + name
                    + "\nAccount Number: " + accountNumber
                    + "\nUsername: " + username
                    + "\nOpening Balance: ₹5000.00");

            new LoginPage();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Username or Account Number already exists!");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new RegisterPage());
    }
}
