package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("What do you want to do?");
        System.out.println("  1) Display all products");
        System.out.println("  2) Display all customers");
        System.out.println("  3) Display all categories");
        System.out.println("  0) Exit");
        int choice = 0;
        boolean isLooping = true;
        while (isLooping) {
            System.out.print("Select an option: ");
            choice = scan.nextInt();
            switch (choice) {
                case 0, 1, 2, 3 -> {
                    isLooping = false;
                }
                default -> {
                    System.out.println("Please enter 0, 1, 2, or 3.");
                }
            }
        }
        if (choice == 0) {
            return;
        }

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("pluralsight");
        dataSource.setPassword("pluralsight");

        switch (choice) {
            case 1 -> displayProducts(dataSource);
            case 2 -> displayCustomers(dataSource);
            case 3 -> displayCategories(dataSource);
        }
    }

    static void displayProducts(BasicDataSource dataSource) {
        String sql = "SELECT products.productID, products.ProductName, products.UnitPrice, products.UnitsInStock " +
                "FROM products;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            System.out.println("ID     Name                                           Price     Stock");
            System.out.println("---    ------------------------------------------     --------  ------");
            String fmt = "%-7d%-47s$%-9.2f%d%n";
            while (resultSet.next()) {
                int id = resultSet.getInt("products.ProductID");
                String name = resultSet.getString("products.ProductName");
                double unitPrice = resultSet.getDouble("products.UnitPrice");
                int unitsInStock = resultSet.getInt("products.UnitsInStock");
                System.out.printf(fmt, id, name, unitPrice, unitsInStock);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void displayProductCategory(BasicDataSource dataSource, int categoryId) {
        String sql =
                " SELECT products.productID," +
                        "     products.ProductName," +
                        "     products.UnitPrice," +
                        "     products.UnitsInStock " +
                        " FROM products" +
                        " WHERE products.CategoryID = ?;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
        ) {
            statement.setInt(1, categoryId);
            try (
                    ResultSet resultSet = statement.executeQuery();
            ) {
                System.out.println("ID     Name                                           Price     Stock");
                System.out.println("---    ------------------------------------------     --------  ------");
                String fmt = "%-7d%-47s$%-9.2f%d%n";
                while (resultSet.next()) {
                    int id = resultSet.getInt("products.ProductID");
                    String name = resultSet.getString("products.ProductName");
                    double unitPrice = resultSet.getDouble("products.UnitPrice");
                    int unitsInStock = resultSet.getInt("products.UnitsInStock");
                    System.out.printf(fmt, id, name, unitPrice, unitsInStock);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void displayCustomers(BasicDataSource dataSource) {
        String sql =
                " SELECT customers.ContactName," +
                        "     customers.CompanyName," +
                        "     customers.City," +
                        "     customers.Country," +
                        "     customers.Phone" +
                        " FROM customers" +
                        " ORDER BY customers.Country;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                String contact = resultSet.getString("ContactName");
                String company = resultSet.getString("CompanyName");
                String city = resultSet.getString("City");
                String country = resultSet.getString("Country");
                String phone = resultSet.getString("Phone");
                System.out.println("-------------------------");
                System.out.printf("Contact Name: %s%n", contact);
                System.out.printf("Company Name: %s%n", company);
                System.out.printf("City: %s%n", city);
                System.out.printf("Country: %s%n", country);
                System.out.printf("Phone: %s%n", phone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void displayCategories(BasicDataSource dataSource) {
        String sql =
                " SELECT categories.CategoryID, categories.CategoryName FROM categories" +
                        " ORDER BY categories.CategoryID;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            System.out.println("ID         Category Name");
            System.out.println("-----      -------------------------");
            String fmt = "%-11d%s%n";
            while (resultSet.next()) {
                int id = resultSet.getInt("categories.CategoryID");
                String name = resultSet.getString("categories.CategoryName");
                System.out.printf(fmt, id, name);
            }

            System.out.println("---------------------------");
            System.out.print("Enter a category ID: ");
            int choice = scan.nextInt();
            displayProductCategory(dataSource, choice);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
