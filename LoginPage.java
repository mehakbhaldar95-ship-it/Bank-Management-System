package main;


import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPage() {

        setTitle("Bank Management System - Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Customer Login");
        title.setFont(new Font("Arial", Font.BOLD, 22));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Create Account");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);

        loginButton.addActionListener(e -> loginCustomer());

        registerButton.addActionListener(e -> {
            new RegisterPage();
            dispose();
        });

        setVisible(true);
    }

    private void loginCustomer() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter username and password.");

            return;
        }

        Customer customer = CustomerStore.login(username, password);

        if (customer != null) {

            JOptionPane.showMessageDialog(
                    this, "Login Successful! Welcome " + customer.getName());

            new Dashboard(customer);
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new LoginPage());
    }
}
