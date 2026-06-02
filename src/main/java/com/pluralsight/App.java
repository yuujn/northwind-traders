package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("pluralsight");
        dataSource.setPassword("pluralsight");

        String sql = "SELECT products.productID, products.ProductName, products.UnitPrice, products.UnitsInStock " +
                     "FROM products;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            System.out.println("ID     Name                                           Price     Stock");
            System.out.println("---    ------------------------------------------     --------  ------");
            String fmt =       "%-7d%-47s$%-9.2f%d%n";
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
}
