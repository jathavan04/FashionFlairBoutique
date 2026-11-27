/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SalesReportFrame extends JFrame {

    private DefaultTableModel model;
    private JLabel totalLabel;

    public SalesReportFrame() {

        setTitle("Sales Reports");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(
                new String[]{
                    "Sale ID",
                    "Customer",
                    "Product",
                    "Quantity",
                    "Total Amount",
                    "Sale Date"
                }, 0
        );

        JTable table = new JTable(model);

        totalLabel = new JLabel("Total Sales: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton refreshButton = new JButton("Refresh Report");

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(totalLabel);
        bottomPanel.add(refreshButton);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadSalesReport());

        loadSalesReport();
    }

    // Load Sales Report from MySQL Database
private void loadSalesReport() {

    model.setRowCount(0);

    double totalSales = 0;

    SaleDAO saleDAO = new SaleDAO();

    for (Sale sale : saleDAO.getAllSales()) {

        model.addRow(new Object[]{
            sale.getSaleId(),
            sale.getCustomer().getCustomerName(),
            sale.getProduct().getItemName(),
            sale.getQuantity(),
            sale.getTotalAmount(),
            sale.getSaleDate()
        });

        totalSales += sale.getTotalAmount();
    }

    totalLabel.setText(
            "Total Sales: Rs. " + String.format("%.2f", totalSales)
    );
}
}