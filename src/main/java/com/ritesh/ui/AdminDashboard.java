package com.ritesh.ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    private JLabel welcomeLabel;

    public AdminDashboard() {

        setTitle("HRMS Admin Dashboard");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 10, 10));
        sidebar.setPreferredSize(new Dimension(250, 0));

        JButton dashboardBtn = new JButton("Dashboard");
        JButton employeeBtn = new JButton("Employees");
        JButton approvalBtn = new JButton("Leave Approval");
        JButton searchBtn = new JButton("Search");
        JButton statsBtn = new JButton("Statistics");
        JButton logoutBtn = new JButton("Logout");

        sidebar.add(dashboardBtn);
        sidebar.add(employeeBtn);
        sidebar.add(approvalBtn);
        sidebar.add(searchBtn);
        sidebar.add(statsBtn);
        sidebar.add(logoutBtn);

        // Main Content
        final JPanel contentPanel = new JPanel(new BorderLayout());

        welcomeLabel = new JLabel(
                "Welcome Admin",
                SwingConstants.CENTER
        );

        welcomeLabel.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        contentPanel.add(
                welcomeLabel,
                BorderLayout.CENTER
        );

        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Button Actions

        dashboardBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        contentPanel.removeAll();

                        welcomeLabel = new JLabel("Welcome Admin", SwingConstants.CENTER);
                        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));

                        contentPanel.add(welcomeLabel, BorderLayout.CENTER);

                        contentPanel.revalidate();
                        contentPanel.repaint();
                    }
                }
        );

        employeeBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {

                        contentPanel.removeAll();

                        contentPanel.add(
                                new EmployeePanel(),
                                BorderLayout.CENTER
                        );

                        contentPanel.revalidate();

                        contentPanel.repaint();
                    }
                }
        );

        approvalBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        contentPanel.removeAll();

                        contentPanel.add(
                                new ApprovalPanel(),
                                BorderLayout.CENTER
                        );

                        contentPanel.revalidate();

                        contentPanel.repaint();
                    }
                }
        );

        searchBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        contentPanel.removeAll();

                        contentPanel.add(
                                new SearchPanel(),
                                BorderLayout.CENTER
                        );

                        contentPanel.revalidate();

                        contentPanel.repaint();
                    }
                }
        );

        statsBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        contentPanel.removeAll();

                        contentPanel.add(
                                new StatisticsPanel(),
                                BorderLayout.CENTER
                        );

                        contentPanel.revalidate();

                        contentPanel.repaint();
                }
                }
        );

        logoutBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {

                        dispose();

                        new LoginFrame();
                    }
                }
        );

        setVisible(true);
    }
}