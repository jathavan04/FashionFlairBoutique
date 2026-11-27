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

public class CustomerDAO {

    // Add Customer to MySQL Database
    public boolean addCustomer(Customer customer) {

        String sql = "INSERT INTO customers "
                + "(customer_id, customer_name, phone, email, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getPhone());
            statement.setString(4, customer.getEmail());
            statement.setString(5, customer.getAddress());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {

            System.out.println("Customer Insert Error: "
                    + e.getMessage());

            return false;
        }
    }
// Get All Customers from MySQL Database
public ArrayList<Customer> getAllCustomers() {

    ArrayList<Customer> customerList = new ArrayList<>();

    String sql = "SELECT * FROM customers";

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

            customerList.add(customer);
        }

    } catch (SQLException e) {

        System.out.println("Customer View Error: " + e.getMessage());
    }

    return customerList;
}
// Update Customer in MySQL Database
public boolean updateCustomer(Customer customer) {

    String sql = "UPDATE customers SET customer_name = ?, "
            + "phone = ?, email = ?, address = ? "
            + "WHERE customer_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, customer.getCustomerName());
        statement.setString(2, customer.getPhone());
        statement.setString(3, customer.getEmail());
        statement.setString(4, customer.getAddress());
        statement.setInt(5, customer.getCustomerId());

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Customer Update Error: " + e.getMessage());
        return false;
    }
}
// Delete Customer from MySQL Database
public boolean deleteCustomer(int customerId) {

    String sql = "DELETE FROM customers WHERE customer_id = ?";

    try (Connection connection = DatabaseConnection.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, customerId);

        return statement.executeUpdate() > 0;

    } catch (SQLException e) {

        System.out.println("Customer Delete Error: " + e.getMessage());
        return false;
    }
}}