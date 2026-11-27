/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DiscountFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField percentageField;

    private DefaultTableModel model;

    private static ArrayList<Discount> discounts = new ArrayList<>();

    public DiscountFrame() {

        setTitle("Discount Management");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Discount ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Discount Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Discount Percentage:"));
        percentageField = new JTextField();
        panel.add(percentageField);

        JButton addButton = new JButton("Add Discount");
        JButton clearButton = new JButton("Clear");
        JButton updateButton = new JButton("Update Discount");
JButton deleteButton = new JButton("Delete Discount");

        panel.add(addButton);
        panel.add(clearButton);
        panel.add(updateButton);
        panel.add(deleteButton);

        model = new DefaultTableModel(
                new String[]{"ID", "Discount Name", "Percentage"}, 0
        );

        JTable table = new JTable(model);
        table.getSelectionModel().addListSelectionListener(e -> {

    if (!e.getValueIsAdjusting()
            && table.getSelectedRow() != -1) {

        int row = table.getSelectedRow();

        idField.setText(model.getValueAt(row, 0).toString());

        nameField.setText(model.getValueAt(row, 1).toString());

        percentageField.setText(
                model.getValueAt(row, 2).toString().replace("%", "")
        );
    }
});

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> addDiscount());
        updateButton.addActionListener(e -> updateDiscount());
        deleteButton.addActionListener(e -> deleteDiscount());

        clearButton.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            percentageField.setText("");
        });
        loadDiscounts();
    }

   // Add Discount
private void addDiscount() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();

        double percentage = Double.parseDouble(
                percentageField.getText().trim()
        );

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter discount name!");

            return;
        }

        if (percentage <= 0 || percentage > 100) {

            JOptionPane.showMessageDialog(this,
                    "Percentage must be between 1 and 100!");

            return;
        }

        Discount discount = new Discount(
                id, name, percentage
        );

        // Save Discount to MySQL Database
        DiscountDAO discountDAO = new DiscountDAO();

        boolean saved = discountDAO.addDiscount(discount);

        if (saved) {

            discounts.add(discount);

            model.addRow(new Object[]{
                id,
                name,
                percentage + "%"
            });

            JOptionPane.showMessageDialog(this,
                    "Discount Added Successfully to Database!");

            idField.setText("");
            nameField.setText("");
            percentageField.setText("");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Discount could not be saved to Database!");

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Please enter valid ID and percentage!");

    }
}
// Load Discounts from MySQL
private void loadDiscounts() {

    model.setRowCount(0);

    discounts.clear();

    DiscountDAO discountDAO = new DiscountDAO();

    ArrayList<Discount> databaseDiscounts =
            discountDAO.getAllDiscounts();
    System.out.println("Discount Records Found: "
        + databaseDiscounts.size());

    for (Discount d : databaseDiscounts) {

        discounts.add(d);

        model.addRow(new Object[]{
            d.getDiscountId(),
            d.getDiscountName(),
            d.getDiscountPercentage() + "%"
        });
    }
}


// Update Discount
private void updateDiscount() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();

        double percentage = Double.parseDouble(
                percentageField.getText().trim()
        );

        if (name.isEmpty() || percentage <= 0 || percentage > 100) {

            JOptionPane.showMessageDialog(this,
                    "Enter valid discount details!");

            return;
        }

        Discount updatedDiscount = new Discount(
                id, name, percentage
        );

        DiscountDAO discountDAO = new DiscountDAO();

        boolean updated = discountDAO.updateDiscount(updatedDiscount);

        if (updated) {

            loadDiscounts();

            idField.setText("");
            nameField.setText("");
            percentageField.setText("");

            JOptionPane.showMessageDialog(this,
                    "Discount Updated Successfully!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Discount Update Failed!");
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter valid Discount ID and Percentage!");
    }
}
// Delete Discount
private void deleteDiscount() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this discount?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            DiscountDAO discountDAO = new DiscountDAO();

            boolean deleted = discountDAO.deleteDiscount(id);

            if (deleted) {

                loadDiscounts();

                idField.setText("");
                nameField.setText("");
                percentageField.setText("");

                JOptionPane.showMessageDialog(this,
                        "Discount Deleted Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Discount Delete Failed!");
            }
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Discount ID!");
    }
}
}
