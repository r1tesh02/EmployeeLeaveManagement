package com.ritesh.ui;

import com.ritesh.dao.EmployeeDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeePanel extends JPanel {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField departmentField;
    private JTextField designationField;
    private JTextField usernameField;
    private JTextField passwordField;

    private JTable table;

    private DefaultTableModel model;

    public EmployeePanel() {

        setLayout(new BorderLayout());

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                7,
                                2,
                                10,
                                10
                        )
                );

        firstNameField =
                new JTextField();

        lastNameField =
                new JTextField();

        departmentField =
                new JTextField();

        designationField =
                new JTextField();

        usernameField =
                new JTextField();

        passwordField =
                new JTextField();

        JButton addBtn =
                new JButton(
                        "Add Employee"
                );

        formPanel.add(
                new JLabel(
                        "First Name"
                )
        );

        formPanel.add(
                firstNameField
        );

        formPanel.add(
                new JLabel(
                        "Last Name"
                )
        );

        formPanel.add(
                lastNameField
        );

        formPanel.add(
                new JLabel(
                        "Department"
                )
        );

        formPanel.add(
                departmentField
        );

        formPanel.add(
                new JLabel(
                        "Designation"
                )
        );

        formPanel.add(
                designationField
        );

        formPanel.add(
                new JLabel(
                        "Username"
                )
        );

        formPanel.add(
                usernameField
        );

        formPanel.add(
                new JLabel(
                        "Password"
                )
        );

        formPanel.add(
                passwordField
        );

        formPanel.add(
                new JLabel()
        );

        formPanel.add(
                addBtn
        );

        add(
                formPanel,
                BorderLayout.NORTH
        );

        model =
                new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Department");
        model.addColumn("Designation");
        model.addColumn("Leave Balance");

        table =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(
                scrollPane,
                BorderLayout.CENTER
        );

        JPanel buttonPanel =
                new JPanel();

        JButton refreshBtn =
                new JButton(
                        "Refresh"
                );

        JButton deleteBtn =
                new JButton(
                        "Delete Selected"
                );

        buttonPanel.add(refreshBtn);

        buttonPanel.add(deleteBtn);

        add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        addBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        addEmployee();
                    }
                }
        );

        refreshBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        loadEmployees();
                    }
                }
        );

        deleteBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        deleteEmployee();
                    }
                }
        );

        loadEmployees();
    }

    private void addEmployee() {

        EmployeeDAO dao =
                new EmployeeDAO();

        dao.addEmployee(

                firstNameField.getText(),

                lastNameField.getText(),

                departmentField.getText(),

                designationField.getText(),

                usernameField.getText(),

                passwordField.getText()
        );

        JOptionPane.showMessageDialog(
                this,
                "Employee Added Successfully"
        );

        loadEmployees();
    }

    private void loadEmployees() {

        model.setRowCount(0);

        EmployeeDAO dao =
                new EmployeeDAO();

        List<Object[]> employees =
                dao.getAllEmployees();

        for(Object[] row : employees) {

            model.addRow(row);
        }
    }

    private void deleteEmployee() {

        int row =
                table.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select Employee"
            );

            return;
        }

        int employeeId =
                (Integer)
                        model.getValueAt(
                                row,
                                0
                        );

        EmployeeDAO dao =
                new EmployeeDAO();

        dao.deleteEmployee(
                employeeId
        );

        loadEmployees();
    }
}