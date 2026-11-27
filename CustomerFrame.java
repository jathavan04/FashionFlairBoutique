/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CustomerFrame extends JFrame {

    private static ArrayList<Customer> customers = new ArrayList<>();

    private JTextField idField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;

    private JTable customerTable;
    private DefaultTableModel tableModel;

    public CustomerFrame() {

        setTitle("Fashion Flair Boutique - Customer Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "CUSTOMER MANAGEMENT",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(120, 40, 80));

        mainPanel.add(title, BorderLayout.NORTH);

        // Customer input fields
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();

        inputPanel.add(new JLabel("Customer ID:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Customer Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Phone Number:"));
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);

        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(addressField);

        // Customer table
        String[] columns = {
            "ID", "Name", "Phone", "Email", "Address"
        };

        tableModel = new DefaultTableModel(columns, 0);

        customerTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(customerTable);

        // Buttons
        JButton addButton = new JButton("ADD CUSTOMER");
        JButton viewButton = new JButton("VIEW CUSTOMERS");
        JButton searchButton = new JButton("SEARCH");
        JButton updateButton = new JButton("UPDATE");
        JButton deleteButton = new JButton("DELETE");
        JButton clearButton = new JButton("CLEAR");

        JPanel buttonPanel = new JPanel();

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

        add(mainPanel);

        addButton.addActionListener(e -> addCustomer());
        viewButton.addActionListener(e -> viewCustomers());
        searchButton.addActionListener(e -> searchCustomer());
        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());
        clearButton.addActionListener(e -> clearFields());

        customerTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && customerTable.getSelectedRow() != -1) {

                int row = customerTable.getSelectedRow();

                idField.setText(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                phoneField.setText(tableModel.getValueAt(row, 2).toString());
                emailField.setText(tableModel.getValueAt(row, 3).toString());
                addressField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        viewCustomers();
    }

    // Add Customer
private void addCustomer() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty() || phone.isEmpty()
                || email.isEmpty() || address.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all customer details!");

            return;
        }

        for (Customer c : customers) {

            if (c.getCustomerId() == id) {

                JOptionPane.showMessageDialog(this,
                        "Customer ID already exists!");

                return;
            }
        }

        Customer customer = new Customer(
                id, name, phone, email, address
        );

        // Save Customer to MySQL Database
        CustomerDAO customerDAO = new CustomerDAO();

        boolean saved = customerDAO.addCustomer(customer);

        if (saved) {

            customers.add(customer);

            viewCustomers();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Customer Added Successfully to Database!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Customer could not be saved to Database!");

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Customer ID!");

    }
}

  // View Customers from MySQL Database
private void viewCustomers() {

    tableModel.setRowCount(0);

    customers.clear();

    CustomerDAO customerDAO = new CustomerDAO();

    ArrayList<Customer> databaseCustomers =
            customerDAO.getAllCustomers();

    for (Customer c : databaseCustomers) {

        customers.add(c);

        tableModel.addRow(new Object[]{
            c.getCustomerId(),
            c.getCustomerName(),
            c.getPhone(),
            c.getEmail(),
            c.getAddress()
        });
    }
}

    // Search Customer
    private void searchCustomer() {

        String search = JOptionPane.showInputDialog(
                this, "Enter Customer Name:"
        );

        if (search == null || search.trim().isEmpty()) {
            return;
        }

        tableModel.setRowCount(0);

        for (Customer c : customers) {

            if (c.getCustomerName().toLowerCase()
                    .contains(search.trim().toLowerCase())) {

                tableModel.addRow(new Object[]{
                    c.getCustomerId(),
                    c.getCustomerName(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getAddress()
                });
            }
        }
    }

    // Update Customer
private void updateCustomer() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty() || phone.isEmpty()
                || email.isEmpty() || address.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Fill all fields before updating!");

            return;
        }

        Customer selectedCustomer = null;

        for (Customer c : customers) {

            if (c.getCustomerId() == id) {
                selectedCustomer = c;
                break;
            }
        }

        if (selectedCustomer == null) {

            JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");

            return;
        }

        Customer updatedCustomer = new Customer(
                id, name, phone, email, address
        );

        CustomerDAO customerDAO = new CustomerDAO();

        boolean updated = customerDAO.updateCustomer(updatedCustomer);

        if (updated) {

            selectedCustomer.setCustomerName(name);
            selectedCustomer.setPhone(phone);
            selectedCustomer.setEmail(email);
            selectedCustomer.setAddress(address);

            viewCustomers();
            clearFields();

            JOptionPane.showMessageDialog(this,
                    "Customer Updated Successfully!");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Customer Update Failed!");

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Customer ID!");
    }
}

  // Delete Customer
private void deleteCustomer() {

    try {

        int id = Integer.parseInt(idField.getText().trim());

        Customer selectedCustomer = null;

        for (Customer c : customers) {

            if (c.getCustomerId() == id) {
                selectedCustomer = c;
                break;
            }
        }

        if (selectedCustomer == null) {

            JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            CustomerDAO customerDAO = new CustomerDAO();

            boolean deleted = customerDAO.deleteCustomer(id);

            if (deleted) {

                customers.remove(selectedCustomer);

                viewCustomers();
                clearFields();

                JOptionPane.showMessageDialog(this,
                        "Customer Deleted Successfully!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Customer could not be deleted! "
                        + "This customer may have existing sales records.");

            }
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Enter a valid Customer ID!");
    }
}

    // Clear Fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");

        customerTable.clearSelection();
    }
public static ArrayList<Customer> getCustomers() {
    return customers;
}}
