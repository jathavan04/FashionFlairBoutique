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

public class SaleDAO {

    // Save Sale to MySQL Database
    public boolean addSale(Sale sale) {

        String sql = "INSERT INTO sales "
                + "(customer_id, product_id, quantity, "
                + "unit_price, total_amount) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, sale.getCustomer().getCustomerId());

            statement.setInt(2, sale.getProduct().getProductId());

            statement.setInt(3, sale.getQuantity());

            statement.setDouble(4, sale.getProduct().getPrice());

            statement.setDouble(5, sale.getTotalAmount());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Sale Insert Error: " + e.getMessage());

            return false;
        }
    }
// Get All Sales from MySQL Database
public ArrayList<Sale> getAllSales() {

    ArrayList<Sale> saleList = new ArrayList<>();

    String sql = "SELECT "
            + "s.sale_id, s.quantity, s.unit_price, "
            + "s.total_amount, s.sale_date, "
            + "c.customer_id, c.customer_name, "
            + "c.phone, c.email, c.address, "
            + "p.product_id, p.item_name, p.brand, "
            + "p.category, p.product_size, p.color "
            + "FROM sales s "
            + "JOIN customers c ON s.customer_id = c.customer_id "
            + "JOIN products p ON s.product_id = p.product_id "
            + "ORDER BY s.sale_id DESC";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet result = statement.executeQuery()) {

        while (result.next()) {

            Customer customer = new Customer(
                    result.getInt("customer_id"),
                    result.getString("customer_name"),
                    result.getString("phone"),
                    result.getString("email"),
                    result.getString("address")
            );

            Product product = new Product(
                    result.getInt("product_id"),
                    result.getString("item_name"),
                    result.getString("brand"),
                    result.getString("category"),
                    result.getString("product_size"),
                    result.getString("color"),
                    result.getDouble("unit_price")
            );

            Sale sale = new Sale(
                    result.getInt("sale_id"),
                    customer,
                    product,
                    result.getInt("quantity"),
                    result.getDouble("total_amount"),
                    result.getTimestamp("sale_date").toLocalDateTime()
            );

            saleList.add(sale);
        }

    } catch (SQLException e) {

        System.out.println("Sales History Error: " + e.getMessage());
    }

    return saleList;
}}
