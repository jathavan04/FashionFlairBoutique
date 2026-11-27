/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JTable userTable;
    private DefaultTableModel model;

    public UserFrame() {

        setTitle("User Management");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel title = new JLabel(
            "USER MANAGEMENT",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));
        panel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        roleBox = new JComboBox<>(new String[]{
            "Boutique Manager",
            "Sales Assistant"
        });

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);

        formPanel.add(new JLabel("Password:"));
        formPanel.add(passwordField);

        formPanel.add(new JLabel("User Role:"));
        formPanel.add(roleBox);

        JButton addButton = new JButton("Add User");
        JButton updateButton = new JButton("Update User");
        JButton deleteButton = new JButton("Delete User");
        JButton clearButton = new JButton("Clear");

        formPanel.add(addButton);
        formPanel.add(updateButton);

        formPanel.add(deleteButton);
        formPanel.add(clearButton);

        String[] columns = {
            "User ID",
            "Username",
            "Role"
        };

        model = new DefaultTableModel(columns, 0);

        userTable = new JTable(model);

      JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

centerPanel.add(formPanel, BorderLayout.NORTH);
centerPanel.add(new JScrollPane(userTable), BorderLayout.CENTER);

panel.add(centerPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> addUser());
        updateButton.addActionListener(e -> updateUser());
        deleteButton.addActionListener(e -> deleteUser());
        clearButton.addActionListener(e -> clearFields());

        userTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = userTable.getSelectedRow();

                if (row >= 0) {

                    usernameField.setText(
                        model.getValueAt(row, 1).toString()
                    );

                    roleBox.setSelectedItem(
                        model.getValueAt(row, 2).toString()
                    );
                }
            }
        });

        loadUsers();

        add(panel);
    }

    private void loadUsers() {

        model.setRowCount(0);

        for (Object[] user : UserDAO.getAllUsers()) {
            model.addRow(user);
        }
    }

    private void addUser() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String role = roleBox.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please enter username and password!"
            );

            return;
        }

        if (UserDAO.addUser(username, password, role)) {

            JOptionPane.showMessageDialog(
                this, "User Added Successfully!"
            );

            clearFields();
            loadUsers();

        } else {

            JOptionPane.showMessageDialog(
                this, "Unable to Add User!"
            );
        }
    }

    private void updateUser() {

        int row = userTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                this, "Please select a user!"
            );

            return;
        }

        String password = new String(passwordField.getPassword());

        if (usernameField.getText().isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Enter username and new password!"
            );

            return;
        }

        int userId = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        String username = usernameField.getText();
        String role = roleBox.getSelectedItem().toString();

        if (UserDAO.updateUser(userId, username, password, role)) {

            JOptionPane.showMessageDialog(
                this, "User Updated Successfully!"
            );

            clearFields();
            loadUsers();

        } else {

            JOptionPane.showMessageDialog(
                this, "Unable to Update User!"
            );
        }
    }

    private void deleteUser() {

        int row = userTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                this, "Please select a user!"
            );

            return;
        }

        int userId = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this user?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (UserDAO.deleteUser(userId)) {

                JOptionPane.showMessageDialog(
                    this, "User Deleted Successfully!"
                );

                clearFields();
                loadUsers();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Unable to Delete User!"
                );
            }
        }
    }

    private void clearFields() {

        usernameField.setText("");
        passwordField.setText("");
        roleBox.setSelectedIndex(0);
        userTable.clearSelection();
    }
}
