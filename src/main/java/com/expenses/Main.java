package com.expenses;

import com.expenses.dao.ExpenseAppDAO;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseAppDAO expenseAppDAO = new ExpenseAppDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nExpense Tracker Menu:");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter expense name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter expense amount: ");
                        double amount = scanner.nextDouble();
                        expenseAppDAO.addExpense(name, amount);
                        System.out.println("Expense added successfully.");
                        break;
                    case 2:
                        System.out.println("\nExpenses:");
                        expenseAppDAO.getExpenses();
                        break;
                    case 3:
                        System.out.println("Exiting Expense Tracker. Goodbye!");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }
}
