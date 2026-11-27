/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.HashMap;

public class InventoryDAO {

    // Update Stock in MySQL Database
    public boolean updateStock(int productId, int quantity) {

        String sql = "INSERT INTO inventory "
                + "(product_id, stock_quantity) "
                + "VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "stock_quantity = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, productId);
            statement.setInt(2, quantity);
            statement.setInt(3, quantity);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Inventory Update Error: "
                    + e.getMessage());

            return false;
        }
    }
// Get Stock Details from MySQL Database
public HashMap<Integer, Integer> getAllStock() {

    HashMap<Integer, Integer> stockList = new HashMap<>();

    String sql = "SELECT product_id, stock_quantity FROM inventory";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet result = statement.executeQuery()) {

        while (result.next()) {

            stockList.put(
                    result.getInt("product_id"),
                    result.getInt("stock_quantity")
            );
        }

    } catch (SQLException e) {

        System.out.println("Inventory View Error: " + e.getMessage());
    }

    return stockList;
}}