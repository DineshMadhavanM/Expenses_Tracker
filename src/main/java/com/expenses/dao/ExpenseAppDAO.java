package com.expenses.dao;

import com.expenses.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ExpenseAppDAO {

    private static final Logger LOGGER = Logger.getLogger(ExpenseAppDAO.class.getName());

    public void addExpense(String name, double amount) {
        String query = "INSERT INTO expenses (name, amount) VALUES (?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, name);
            preparedStatement.setDouble(2, amount);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error adding expense", e);
        }
    }

    public void getExpenses() {
        String query = "SELECT * FROM expenses";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id") + ", Name: " + resultSet.getString("name") + ", Amount: " + resultSet.getDouble("amount"));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving expenses", e);
        }
    }
}
