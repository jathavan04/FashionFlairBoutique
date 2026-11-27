/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ProductFrame extends JFrame {

    // Store products using ArrayList
    private static ArrayList<Product> products = new ArrayList<>();

    private JTextField idField, nameField, brandField;
    private JTextField sizeField, colorField, priceField;

    private JComboBox<String> categoryBox;

    private JTable productTable;
    private DefaultTableModel tableModel;

    public ProductFrame() {

        setTitle("Fashion Flair Boutique - Product Management");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel(
                "PRODUCT MANAGEMENT",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(120, 40, 80));

        mainPanel.add(title, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        brandField = new JTextField();
        sizeField = new JTextField();
        colorField = new JTextField();
        priceField = new JTextField();

        categoryBox = new JComboBox<>(new String[]{
            "Casual Wear",
            "Formal Wear",
            "Sportswear",
            "Footwear",
            "Accessories"
        });

        inputPanel.add(new JLabel("Product ID:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Brand:"));
        inputPanel.add(brandField);

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryBox);

        inputPanel.add(new JLabel("Size:"));
        inputPanel.add(sizeField);

        inputPanel.add(new JLabel("Color:"));
        inputPanel.add(colorField);

        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);

        // Table
        String[] columns = {
            "ID", "Name", "Brand",
            "Category", "Size", "Color", "Price"
        };

        tableModel = new DefaultTableModel(columns, 0);

        productTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(productTable);

        // Buttons
        JButton addButton = new JButton("ADD PRODUCT");
        JButton viewButton = new JButton("VIEW PRODUCTS");
        JButton searchButton = new JButton("SEARCH");
        JButton updateButton = new JButton("UPDATE");
        JButton deleteButton = new JButton("DELETE");
        JButton clearButton = new JButton("CLEAR");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 10)
        );

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addProduct());
        viewButton.addActionListener(e -> viewProducts());
        searchButton.addActionListener(e -> searchProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());

        productTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && productTable.getSelectedRow() != -1) {

                int row = productTable.getSelectedRow();

                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                brandField.setText(tableModel.getValueAt(row, 2).toString());

                categoryBox.setSelectedItem(
                        tableModel.getValueAt(row, 3).toString()
                );

                sizeField.setText(tableModel.getValueAt(row, 4).toString());
                colorField.setText(tableModel.getValueAt(row, 5).toString());
                priceField.setText(tableModel.getValueAt(row, 6).toString());
            }
        });

        add(mainPanel);

        viewProducts();
    }

    // Add new product
private void addProduct() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();
        String brand = brandField.getText().trim();
        String category = categoryBox.getSelectedItem().toString();
        String size = sizeField.getText().trim();
        String color = colorField.getText().trim();

        double price = Double.parseDouble(priceField.getText().trim());

        if (name.isEmpty() || brand.isEmpty()
                || size.isEmpty() || color.isEmpty()
                || price <= 0) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid product details.");

            return;
        }

        for (Product p : products) {

            if (p.getProductId() == id) {

                JOptionPane.showMessageDialog(this,
                        "Product ID already exists!");

                return;
            }
        }

        Product product = new Product(
                id, name, brand, category, size, color, price
        );

        // Connect with MySQL Database
        ProductDAO productDAO = new ProductDAO();

        boolean saved = productDAO.addProduct(product);

        if (saved) {

            products.add(product);

            viewProducts();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Product Added Successfully to Database!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Product could not be saved to Database!");

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Product ID and Price!");

    }
}

 // Display all products from MySQL Database
private void viewProducts() {

    tableModel.setRowCount(0);

    products.clear();

    ProductDAO productDAO = new ProductDAO();

    ArrayList<Product> databaseProducts =
            productDAO.getAllProducts();

    for (Product p : databaseProducts) {

        products.add(p);

        tableModel.addRow(new Object[]{
            p.getProductId(),
            p.getItemName(),
            p.getBrand(),
            p.getCategory(),
            p.getSize(),
            p.getColor(),
            p.getPrice()
        });
    }
}

    // Search product
    private void searchProduct() {

        String search = JOptionPane.showInputDialog(
                this, "Enter Product Name or Category:"
        );

        if (search == null || search.trim().isEmpty()) {
            return;
        }

        tableModel.setRowCount(0);

        for (Product p : products) {

            if (p.getItemName().toLowerCase().contains(search.toLowerCase())
                    || p.getCategory().toLowerCase().contains(search.toLowerCase())) {

                tableModel.addRow(new Object[]{
                    p.getProductId(),
                    p.getItemName(),
                    p.getBrand(),
                    p.getCategory(),
                    p.getSize(),
                    p.getColor(),
                    p.getPrice()
                });
            }
        }
    }

    private void updateProduct() {

    try {

        int id = Integer.parseInt(idField.getText().trim());
        double price = Double.parseDouble(priceField.getText().trim());

        if (price <= 0) {
            JOptionPane.showMessageDialog(this,
                    "Price must be greater than zero!");
            return;
        }

        Product selectedProduct = null;

        for (Product p : products) {
            if (p.getProductId() == id) {
                selectedProduct = p;
                break;
            }
        }

        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(this,
                    "Product Not Found!");
            return;
        }

        ProductDAO productDAO = new ProductDAO();

        boolean updated = productDAO.updateProductPrice(id, price);

        if (updated) {

            selectedProduct.setPrice(price);

            viewProducts();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Product Price Updated Successfully!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Product Price Update Failed!");
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter valid Product ID and Price!");
    }
}

  // Delete product
private void deleteProduct() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        Product selectedProduct = null;

        for (Product p : products) {

            if (p.getProductId() == id) {
                selectedProduct = p;
                break;
            }
        }

        if (selectedProduct == null) {

            JOptionPane.showMessageDialog(this,
                    "Product Not Found!");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            ProductDAO productDAO = new ProductDAO();

            boolean deleted = productDAO.deleteProduct(id);

            if (deleted) {

                products.remove(selectedProduct);

                viewProducts();
                clearFields();

                JOptionPane.showMessageDialog(this,
                        "Product Deleted Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Product could not be deleted! "
                        + "It may be used in existing sales.");

            }
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Product ID!");

    }
}

    // Clear input fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        brandField.setText("");
        sizeField.setText("");
        colorField.setText("");
        priceField.setText("");

        categoryBox.setSelectedIndex(0);
        productTable.clearSelection();
    }
public static ArrayList<Product> getProducts() {
    return products;
}}