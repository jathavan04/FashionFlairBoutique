/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import java.awt.*;

public class BoutiqueDashboard extends JFrame {

    private String userRole;

    public BoutiqueDashboard(String role) {

        this.userRole = role;

        setTitle("Fashion Flair Boutique - Dashboard");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Dashboard Header
        JLabel title = new JLabel(
                "FASHION FLAIR BOUTIQUE",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(120, 40, 80));
        title.setBorder(BorderFactory.createEmptyBorder(25, 10, 15, 10));

        mainPanel.add(title, BorderLayout.NORTH);

        // Welcome Message
        JLabel welcome = new JLabel(
                "Welcome - " + userRole,
                SwingConstants.CENTER
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 18));

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        buttonPanel.add(createButton("View Products"));
        buttonPanel.add(createButton("Add Products"));
        buttonPanel.add(createButton("Search Products"));
        buttonPanel.add(createButton("Process Sales"));
        buttonPanel.add(createButton("Inventory Management"));
        

        // Manager Only Functions
        if (userRole.equals("Boutique Manager")) {

            buttonPanel.add(createButton("Manage Users"));
            buttonPanel.add(createButton("Manage Customers"));
            buttonPanel.add(createButton("Update Prices"));
            buttonPanel.add(createButton("Manage Discounts"));
            buttonPanel.add(createButton("Sales Reports"));
        }

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(welcome, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Logout Button
        JButton logoutButton = new JButton("LOGOUT");

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(logoutButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));

        button.setBackground(new Color(120, 40, 80));
        button.setForeground(Color.WHITE);

        button.addActionListener(e -> {
            

    if (text.equals("View Products")
            || text.equals("Add Products")
            || text.equals("Search Products")
            || text.equals("Update Prices")) {

        new ProductFrame().setVisible(true);
 
    } else if (text.equals("Manage Customers")) {

    new CustomerFrame().setVisible(true);
 
    } else if (text.equals("Process Sales")) {

    new SalesFrame().setVisible(true);
    } else if (text.equals("Manage Discounts")) {

    new DiscountFrame().setVisible(true);



            
} else if (text.equals("Sales Reports")) {

    new SalesReportFrame().setVisible(true);

} else if (text.equals("Inventory Management")) {

    new InventoryFrame().setVisible(true);

} else if (text.equals("Manage Users")) {

    new UserFrame().setVisible(true);

} else {
        

        JOptionPane.showMessageDialog(
                this,
                text + " - Coming Soon!"
        );
    }
});
        return button;
    }
}