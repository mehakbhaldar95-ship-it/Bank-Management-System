package main;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TransactionHistory extends JFrame {

    public TransactionHistory(ArrayList<String> transactions) {

        setTitle("Bank Management System - Transaction History");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Transaction History");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setHorizontalAlignment(SwingConstants.CENTER);

        DefaultListModel<String> listModel = new DefaultListModel<>();

        if (transactions == null || transactions.isEmpty()) {

            listModel.addElement("No transactions available.");

        } else {

            for (int i = 0; i < transactions.size(); i++) {

                listModel.addElement(
                        (i + 1) + ". " + transactions.get(i));
            }
        }

        JList<String> transactionList = new JList<>(listModel);
        transactionList.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scrollPane = new JScrollPane(transactionList);

        JButton closeButton = new JButton("Close");

        closeButton.addActionListener(e -> dispose());

        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(closeButton, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }
}
