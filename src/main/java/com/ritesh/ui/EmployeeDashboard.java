package com.ritesh.ui;

import com.ritesh.dao.LeaveDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeDashboard extends JFrame {

    private int employeeId;

    private JComboBox leaveTypeBox;

    private JTextField startDateField;

    private JTextField endDateField;

    private JTextArea reasonArea;

    private JTable table;

    private DefaultTableModel model;

    public EmployeeDashboard(int employeeId) {

        this.employeeId = employeeId;

        setTitle("Employee Dashboard");

        setSize(1200, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Top Panel

        JPanel topPanel = new JPanel();

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome Employee : "
                                + employeeId
                );

        JButton logoutBtn =
                new JButton("Logout");

        topPanel.add(welcomeLabel);

        topPanel.add(logoutBtn);

        add(topPanel, BorderLayout.NORTH);

        // Leave Form

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                5,
                                2,
                                10,
                                10
                        )
                );

        leaveTypeBox =
                new JComboBox(
                        new String[]{

                                "Sick Leave",

                                "Casual Leave",

                                "Earned Leave"
                        }
                );

        startDateField =
                new JTextField();

        endDateField =
                new JTextField();

        reasonArea =
                new JTextArea();

        JButton applyBtn =
                new JButton(
                        "Apply Leave"
                );

        formPanel.add(
                new JLabel(
                        "Leave Type"
                )
        );

        formPanel.add(
                leaveTypeBox
        );

        formPanel.add(
                new JLabel(
                        "Start Date (YYYY-MM-DD)"
                )
        );

        formPanel.add(
                startDateField
        );

        formPanel.add(
                new JLabel(
                        "End Date (YYYY-MM-DD)"
                )
        );

        formPanel.add(
                endDateField
        );

        formPanel.add(
                new JLabel(
                        "Reason"
                )
        );

        formPanel.add(
                reasonArea
        );

        formPanel.add(
                new JLabel()
        );

        formPanel.add(
                applyBtn
        );

        add(formPanel, BorderLayout.WEST);

        // Table

        model =
                new DefaultTableModel();

        model.addColumn("Application ID");
        model.addColumn("Leave Type");
        model.addColumn("Start Date");
        model.addColumn("End Date");
        model.addColumn("Status");

        table =
                new JTable(model);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        JPanel bottomPanel =
                new JPanel();

        JButton refreshBtn =
                new JButton("Refresh");

        bottomPanel.add(refreshBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        applyBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        applyLeave();
                    }
                }
        );

        refreshBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        loadHistory();
                    }
                }
        );

        logoutBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        dispose();

                        new LoginFrame();
                    }
                }
        );

        loadHistory();

        setVisible(true);
    }

    private void applyLeave() {

        try {

            LeaveDAO dao =
                    new LeaveDAO();

            dao.applyLeave(

                    employeeId,

                    leaveTypeBox
                            .getSelectedItem()
                            .toString(),

                    startDateField
                            .getText(),

                    endDateField
                            .getText(),

                    reasonArea
                            .getText()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Leave Applied Successfully"
            );

            loadHistory();

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void loadHistory() {

        model.setRowCount(0);

        LeaveDAO dao =
                new LeaveDAO();

        List<Object[]> leaves =
                dao.getEmployeeLeaves(
                        employeeId
                );

        for(Object[] row : leaves) {

            model.addRow(row);
        }
    }
}