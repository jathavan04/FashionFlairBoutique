/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {

    // Add Product to Database
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                + "(product_id, item_name, brand, category, "
                + "product_size, color, price) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, product.getProductId());
            statement.setString(2, product.getItemName());
            statement.setString(3, product.getBrand());
            statement.setString(4, product.getCategory());
            statement.setString(5, product.getSize());
            statement.setString(6, product.getColor());
            statement.setDouble(7, product.getPrice());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Product Insert Error: " + e.getMessage());
            return false;
        }
    }

    // Get All Products from Database
    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> productList = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Product product = new Product(
                        result.getInt("product_id"),
                        result.getString("item_name"),
                        result.getString("brand"),
                        result.getString("category"),
                        result.getString("product_size"),
                        result.getString("color"),
                        result.getDouble("price")
                );

                productList.add(product);
            }

        } catch (SQLException e) {

            System.out.println("Product View Error: " + e.getMessage());
        }

        return productList;
    }
// Update Product Price in Database
public boolean updateProductPrice(int productId, double price) {

    String sql = "UPDATE products SET price = ? WHERE product_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setDouble(1, price);
        statement.setInt(2, productId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Product Update Error: " + e.getMessage());
        return false;
    }
}
// Delete Product from MySQL Database
public boolean deleteProduct(int productId) {

    String deleteInventory =
            "DELETE FROM inventory WHERE product_id = ?";

    String deleteProduct =
            "DELETE FROM products WHERE product_id = ?";

    try (Connection connection = DatabaseConnection.getConnection()) {

        connection.setAutoCommit(false);

        try {

            // First delete related inventory record
            try (PreparedStatement inventoryStatement =
                    connection.prepareStatement(deleteInventory)) {

                inventoryStatement.setInt(1, productId);
                inventoryStatement.executeUpdate();
            }

            // Then delete product
            try (PreparedStatement productStatement =
                    connection.prepareStatement(deleteProduct)) {

                productStatement.setInt(1, productId);

                int result = productStatement.executeUpdate();

                if (result > 0) {
                    connection.commit();
                    return true;
                } else {
                    connection.rollback();
                    return false;
                }
            }

        } catch (SQLException e) {

            connection.rollback();
            throw e;
        }

    } catch (SQLException e) {

        System.out.println("Product Delete Error: " + e.getMessage());
        return false;
    }
}}