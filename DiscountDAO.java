/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DiscountDAO {

    // Add Discount to MySQL Database
    public boolean addDiscount(Discount discount) {

        String sql = "INSERT INTO discounts "
                + "(discount_id, discount_name, discount_percentage) "
                + "VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, discount.getDiscountId());
            statement.setString(2, discount.getDiscountName());
            statement.setDouble(3, discount.getDiscountPercentage());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Discount Insert Error: "
                    + e.getMessage());

            return false;
        }
    }
// Get All Discounts from MySQL Database
public ArrayList<Discount> getAllDiscounts() {

    ArrayList<Discount> discountList = new ArrayList<>();

    String sql = "SELECT * FROM discounts";

    try (Connection connection = DatabaseConnection.getConnection()) {

        System.out.println("Connected Database: "
                + connection.getCatalog());

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                Discount discount = new Discount(
                        result.getInt("discount_id"),
                        result.getString("discount_name"),
                        result.getDouble("discount_percentage")
                );

                discountList.add(discount);

                System.out.println("Discount Found: "
                        + discount.getDiscountName());
            }
        }

    } catch (SQLException e) {

        System.out.println("Discount View Error: " + e.getMessage());

        e.printStackTrace();
    }

    System.out.println("Total Discounts: " + discountList.size());

    return discountList;
}
// Update Discount in MySQL
public boolean updateDiscount(Discount discount) {

    String sql = "UPDATE discounts SET discount_name = ?, "
            + "discount_percentage = ? WHERE discount_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, discount.getDiscountName());
        statement.setDouble(2, discount.getDiscountPercentage());
        statement.setInt(3, discount.getDiscountId());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Discount Update Error: " + e.getMessage());
        return false;
    }
}
// Delete Discount from MySQL
public boolean deleteDiscount(int discountId) {

    String sql = "DELETE FROM discounts WHERE discount_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, discountId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Discount Delete Error: " + e.getMessage());
        return false;
    }
}}