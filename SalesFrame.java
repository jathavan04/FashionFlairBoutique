/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SalesFrame extends JFrame {

    private static ArrayList<Sale> sales = new ArrayList<>();
    public static ArrayList<Sale> getSales() {
    return sales;
}

    private JComboBox<Customer> customerBox;
    private JComboBox<Product> productBox;

    private JTextField quantityField;

    private JTable salesTable;
    private DefaultTableModel tableModel;

    private static int nextSaleId = 1;

    public SalesFrame() {

        setTitle("Fashion Flair Boutique - Sales Management");
        setSize(1000, 650);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "SALES MANAGEMENT",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(120, 40, 80));

        mainPanel.add(title, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        customerBox = new JComboBox<>();
        productBox = new JComboBox<>();

        quantityField = new JTextField();

        inputPanel.add(new JLabel("Select Customer:"));
        inputPanel.add(customerBox);

        inputPanel.add(new JLabel("Select Product:"));
        inputPanel.add(productBox);

        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(quantityField);

        // Load Existing Data
        loadCustomers();
        loadProducts();

        // Sales Table
        String[] columns = {
            "Sale ID",
            "Customer",
            "Product",
            "Quantity",
            "Total Amount",
            "Date"
        };

        tableModel = new DefaultTableModel(columns, 0);

        salesTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(salesTable);

        // Buttons
        JButton processButton = new JButton("PROCESS SALE");
        JButton billButton = new JButton("GENERATE BILL");
        JButton historyButton = new JButton("SALES HISTORY");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(processButton);
        buttonPanel.add(billButton);
        buttonPanel.add(historyButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        processButton.addActionListener(e -> processSale());

        billButton.addActionListener(e -> generateBill());

        historyButton.addActionListener(e -> viewSalesHistory());

        viewSalesHistory();
    }

    // Load Customers
    private void loadCustomers() {

        customerBox.removeAllItems();

        for (Customer c : CustomerFrame.getCustomers()) {

            customerBox.addItem(c);
        }
    }

    // Load Products
    private void loadProducts() {

        productBox.removeAllItems();

        for (Product p : ProductFrame.getProducts()) {

            productBox.addItem(p);
        }
    }

 // Process Sale
private void processSale() {

    try {

        Customer customer =
                (Customer) customerBox.getSelectedItem();

        Product product =
                (Product) productBox.getSelectedItem();

        if (customer == null || product == null) {

            JOptionPane.showMessageDialog(this,
                    "Please add customers and products first!");

            return;
        }

        int quantity = Integer.parseInt(
                quantityField.getText().trim()
        );

        if (quantity <= 0) {

            JOptionPane.showMessageDialog(this,
                    "Quantity must be greater than zero!");

            return;
        }

        Sale sale = new Sale(
                nextSaleId,
                customer,
                product,
                quantity
        );

        // Save Sale to MySQL Database
        SaleDAO saleDAO = new SaleDAO();

        boolean saved = saleDAO.addSale(sale);

        if (saved) {

            sales.add(sale);

            nextSaleId++;

            viewSalesHistory();

            JOptionPane.showMessageDialog(this,
                    "Sale Processed Successfully!");

            quantityField.setText("");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Sale could not be saved to Database!");

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Please enter a valid quantity!");
    }
}

 // View Sales History from MySQL Database
private void viewSalesHistory() {

    tableModel.setRowCount(0);

    sales.clear();

    SaleDAO saleDAO = new SaleDAO();

    ArrayList<Sale> databaseSales = saleDAO.getAllSales();

    for (Sale s : databaseSales) {

        sales.add(s);

        tableModel.addRow(new Object[]{

            s.getSaleId(),

            s.getCustomer().getCustomerName(),

            s.getProduct().getItemName(),

            s.getQuantity(),

            s.getTotalAmount(),

            s.getSaleDate()

        });
    }
}

    // Generate Bill
    private void generateBill() {

        int row = salesTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a sale from the table!");

            return;
        }

        Sale sale = sales.get(
                salesTable.convertRowIndexToModel(row)
        );

        String bill = "";

        bill += "================================\n";
        bill += "     FASHION FLAIR BOUTIQUE\n";
        bill += "================================\n\n";

        bill += "Sale ID: " + sale.getSaleId() + "\n";

        bill += "Customer: "
                + sale.getCustomer().getCustomerName() + "\n";

        bill += "Product: "
                + sale.getProduct().getItemName() + "\n";

        bill += "Brand: "
                + sale.getProduct().getBrand() + "\n";

        bill += "Quantity: "
                + sale.getQuantity() + "\n";

        bill += "Unit Price: Rs. "
                + sale.getProduct().getPrice() + "\n";

        bill += "--------------------------------\n";

        bill += "TOTAL: Rs. "
                + sale.getTotalAmount() + "\n";

        bill += "================================\n";

        bill += "Thank You! Visit Again.\n";

        JTextArea billArea = new JTextArea(bill);

        billArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(billArea),
                "Customer Bill",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}