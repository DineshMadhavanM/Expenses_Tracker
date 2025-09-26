package com.expenses.gui;

import com.expenses.util.DatabaseConnection;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseAppGUI {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Expense Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JButton categoryButton = new JButton("Category");
        JButton expensesButton = new JButton("Expenses");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(categoryButton, gbc);

        gbc.gridx = 1;
        centerPanel.add(expensesButton, gbc);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        categoryButton.addActionListener(e -> {
            JPanel categoryPanel = new JPanel(new BorderLayout());

            String[] columnNames = {"ID", "Category Name"};
            Object[][] data = {};

            try (Connection conn = DatabaseConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, category_name FROM categories")) {

                List<Object[]> rows = new ArrayList<>();
                while (rs.next()) {
                    rows.add(new Object[]{rs.getInt("id"), rs.getString("category_name")});
                }
                data = rows.toArray(new Object[0][]);

            } catch (SQLException ex) {
                System.err.println("Error fetching data: " + ex.getMessage());
            }

            JTable categoryTable = new JTable(data, columnNames);
            JScrollPane scrollPane = new JScrollPane(categoryTable);
            categoryPanel.add(scrollPane, BorderLayout.CENTER);

            frame.getContentPane().removeAll();
            frame.getContentPane().add(categoryPanel);
            frame.revalidate();
            frame.repaint();
        });
        expensesButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Expenses Button Clicked"));
    }
}
