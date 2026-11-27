/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            if (connection != null) {

                System.out.println(
                        "DATABASE CONNECTION SUCCESSFUL!"
                );

                System.out.println(
                        "Connected to: fashion_flair_db"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "DATABASE CONNECTION FAILED!"
            );

            e.printStackTrace();
        }
    }
}
