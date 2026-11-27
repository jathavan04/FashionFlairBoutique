/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;

public class InventoryFrame extends JFrame {

    private JComboBox<Product> productCombo;
    private JTextField quantityField;
    private DefaultTableModel model;

    private static HashMap<Integer, Integer> stock =
            new HashMap<>();

    public InventoryFrame() {

        setTitle("Inventory Management");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        productCombo = new JComboBox<>();

ProductDAO productDAO = new ProductDAO();

for (Product product : productDAO.getAllProducts()) {

    productCombo.addItem(product);
}

        quantityField = new JTextField();

        topPanel.add(new JLabel("Select Product:"));
        topPanel.add(productCombo);

        topPanel.add(new JLabel("Stock Quantity:"));
        topPanel.add(quantityField);

        JButton updateButton = new JButton("Update Stock");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(updateButton);
        buttonPanel.add(refreshButton);

        model = new DefaultTableModel(
                new String[]{"Product ID", "Product Name", "Stock Quantity"}, 0
        );

        JTable table = new JTable(model);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        updateButton.addActionListener(e -> updateStock());
        refreshButton.addActionListener(e -> loadInventory());

        loadInventory();
    }

   private void updateStock() {

    Product product = (Product) productCombo.getSelectedItem();

    if (product == null) {

        JOptionPane.showMessageDialog(this,
                "Please add a product first!");

        return;
    }

    try {

        int quantity = Integer.parseInt(
                quantityField.getText().trim()
        );

        if (quantity < 0) {

            JOptionPane.showMessageDialog(this,
                    "Quantity cannot be negative!");

            return;
        }

        // Save Stock to MySQL Database
        InventoryDAO inventoryDAO = new InventoryDAO();

        boolean updated = inventoryDAO.updateStock(
                product.getProductId(), quantity
        );

        if (updated) {

            stock.put(product.getProductId(), quantity);

            JOptionPane.showMessageDialog(this,
                    "Stock Updated Successfully!");

            quantityField.setText("");

            loadInventory();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Stock Update Failed!");

        }

    } catch (NumberFormatException ex) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid quantity!");
    }
}

    // Load Inventory from MySQL Database
private void loadInventory() {

    model.setRowCount(0);

    stock.clear();

    InventoryDAO inventoryDAO = new InventoryDAO();

    stock.putAll(inventoryDAO.getAllStock());

    ProductDAO productDAO = new ProductDAO();

    for (Product product : productDAO.getAllProducts()) {

        int quantity = stock.getOrDefault(
                product.getProductId(), 0
        );

        model.addRow(new Object[]{
            product.getProductId(),
            product.getItemName(),
            quantity
        });
    }
}
}
