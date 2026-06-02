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

        String sql = "SELECT products.ProductName FROM products;";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                String name = resultSet.getString("products.ProductName");
                System.out.printf("Product name: %s%n", name);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
