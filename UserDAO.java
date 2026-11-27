/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public static String login(String username, String password) {

        String sql = "SELECT role FROM users "
                   + "WHERE username = ? "
                   + "AND password_hash = SHA2(?, 256)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getString("role");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
// Add New User
public static boolean addUser(String username, String password, String role) {

    String sql = "INSERT INTO users (username, password_hash, role) "
               + "VALUES (?, SHA2(?, 256), ?)";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, username);
        pst.setString(2, password);
        pst.setString(3, role);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
// View All Users
public static java.util.List<Object[]> getAllUsers() {

    java.util.List<Object[]> users = new java.util.ArrayList<>();

    String sql = "SELECT user_id, username, role FROM users";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            Object[] user = {
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("role")
            };

            users.add(user);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return users;
}
// Update User
public static boolean updateUser(int userId, String username,
                                 String password, String role) {

    String sql = "UPDATE users SET username = ?, "
               + "password_hash = SHA2(?, 256), role = ? "
               + "WHERE user_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, username);
        pst.setString(2, password);
        pst.setString(3, role);
        pst.setInt(4, userId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
// Delete User
public static boolean deleteUser(int userId) {

    String sql = "DELETE FROM users WHERE user_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, userId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}}
