package com.library.gui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Library Management System");

        setSize(400, 300);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JButton addBookBtn =
                new JButton("Add Book");

        JButton addUserBtn =
                new JButton("Add User");

        JButton borrowBookBtn =
                new JButton("Borrow Book");

        JButton returnBookBtn =
                new JButton("Return Book");

        JButton transactionBtn =
                new JButton("View Transactions");

        panel.add(addBookBtn);
        panel.add(addUserBtn);
        panel.add(borrowBookBtn);
        panel.add(returnBookBtn);
        panel.add(transactionBtn);

        add(panel);

        addBookBtn.addActionListener(e -> {

            new AddBookFrame();

        });

        setVisible(true);
    }
}