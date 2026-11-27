/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;

    public LoginFrame() {

        setTitle("Fashion Flair Boutique - Login");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 235, 240));

        JLabel title = new JLabel("FASHION FLAIR BOUTIQUE");
        title.setFont(new Font("Arial", Font.BOLD, 21));
        title.setBounds(65, 30, 330, 35);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(60, 110, 100, 30);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(170, 110, 200, 30);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(60, 160, 100, 30);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(170, 160, 200, 30);
        panel.add(passwordField);

        JLabel roleLabel = new JLabel("User Role:");
        roleLabel.setBounds(60, 210, 100, 30);
        panel.add(roleLabel);

        String[] roles = {
            "Sales Assistant",
            "Boutique Manager"
        };

        roleBox = new JComboBox<>(roles);
        roleBox.setBounds(170, 210, 200, 30);
        panel.add(roleBox);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(140, 275, 150, 35);
        loginButton.setBackground(new Color(120, 40, 80));
        loginButton.setForeground(Color.WHITE);
        panel.add(loginButton);

        loginButton.addActionListener(e -> login());

        add(panel);
    }

private void login() {

    String username = usernameField.getText();

    String password = new String(
        passwordField.getPassword()
    );

    String selectedRole = roleBox.getSelectedItem().toString();

    String databaseRole = UserDAO.login(username, password);

    if (databaseRole != null && databaseRole.equals(selectedRole)) {

        JOptionPane.showMessageDialog(
            this, "Login Successful!"
        );

        new BoutiqueDashboard(databaseRole).setVisible(true);

        this.dispose();

    } else {

        JOptionPane.showMessageDialog(
            this, "Invalid Username or Password!"
        );
    }
}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}