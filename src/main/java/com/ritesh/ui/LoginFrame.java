package com.ritesh.ui;

import com.ritesh.dao.UserDAO;
import com.ritesh.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JRadioButton adminRadio;
    private JRadioButton employeeRadio;

    public LoginFrame() {

        setTitle("Employee Leave Management System");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8,1,10,10));
        panel.setBorder(new EmptyBorder(20,40,20,40));

        JLabel title =
                new JLabel(
                        "Employee Leave Management",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        usernameField = new JTextField();

        passwordField = new JPasswordField();

        adminRadio = new JRadioButton("Admin");
        employeeRadio = new JRadioButton("Employee");

        ButtonGroup group =
                new ButtonGroup();

        group.add(adminRadio);
        group.add(employeeRadio);

        employeeRadio.setSelected(true);

        JButton loginBtn =
                new JButton("Login");

        panel.add(title);

        panel.add(new JLabel("Username"));
        panel.add(usernameField);

        panel.add(new JLabel("Password"));
        panel.add(passwordField);

        panel.add(adminRadio);
        panel.add(employeeRadio);

        panel.add(loginBtn);

        add(panel);

        loginBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        login();
                    }
                }
        );

        setVisible(true);
    }

    private void login() {

        String username =
                usernameField.getText();

        String password =
                String.valueOf(
                        passwordField.getPassword()
                );

        String role =
                adminRadio.isSelected()
                        ? "Admin"
                        : "Employee";

        UserDAO dao =
                new UserDAO();

        User user =
                dao.login(
                        username,
                        password,
                        role
                );

        if(user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Login"
            );

            return;
        }

        dispose();

        if(role.equals("Admin")) {

            new AdminDashboard();

        } else {

            new EmployeeDashboard(
                    user.getEmployeeId()
            );
        }
    }
}