package com.ritesh.ui;

import com.ritesh.dao.EmployeeDAO;
import com.ritesh.dao.LeaveDAO;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;

import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;

public class StatisticsPanel extends JPanel {

    public StatisticsPanel() {

        setLayout(new BorderLayout());

        EmployeeDAO employeeDAO =
                new EmployeeDAO();

        LeaveDAO leaveDAO =
                new LeaveDAO();

        int totalEmployees =
                employeeDAO.getTotalEmployees();

        int approved =
                leaveDAO.getApprovedLeaves();

        int rejected =
                leaveDAO.getRejectedLeaves();

        int pending =
                leaveDAO.getPendingLeaveCount();

        // Top Cards

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                15,
                                15
                        )
                );

        cards.add(
                createCard(
                        "Employees",
                        String.valueOf(
                                totalEmployees
                        )
                )
        );

        cards.add(
                createCard(
                        "Approved",
                        String.valueOf(
                                approved
                        )
                )
        );

        cards.add(
                createCard(
                        "Rejected",
                        String.valueOf(
                                rejected
                        )
                )
        );

        cards.add(
                createCard(
                        "Pending",
                        String.valueOf(
                                pending
                        )
                )
        );

        add(
                cards,
                BorderLayout.NORTH
        );

        // Pie Chart

        DefaultPieDataset dataset =
                new DefaultPieDataset();

        dataset.setValue(
                "Approved",
                approved
        );

        dataset.setValue(
                "Rejected",
                rejected
        );

        dataset.setValue(
                "Pending",
                pending
        );

        JFreeChart chart =
                ChartFactory.createPieChart(

                        "Leave Statistics",

                        dataset,

                        true,

                        true,

                        false
                );

        ChartPanel chartPanel =
                new ChartPanel(chart);

        add(
                chartPanel,
                BorderLayout.CENTER
        );
    }

    private JPanel createCard(
            String title,
            String value
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBorder(
                BorderFactory
                        .createTitledBorder(
                                title
                        )
        );

        JLabel label =
                new JLabel(
                        value,
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        panel.add(
                label,
                BorderLayout.CENTER
        );

        return panel;
    }
}