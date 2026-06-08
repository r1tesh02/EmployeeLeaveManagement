package com.ritesh.ui;

import com.ritesh.dao.LeaveDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ApprovalPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    public ApprovalPanel() {

        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("Application ID");
        model.addColumn("Employee ID");
        model.addColumn("Leave Type");
        model.addColumn("Start");
        model.addColumn("End");
        model.addColumn("Status");

        table = new JTable(model);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        JPanel btnPanel = new JPanel();

        JButton approveBtn =
                new JButton("Approve");

        JButton rejectBtn =
                new JButton("Reject");

        btnPanel.add(approveBtn);
        btnPanel.add(rejectBtn);

        add(btnPanel, BorderLayout.SOUTH);

        approveBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {
                        approveLeave();
                    }
                }
        );

        rejectBtn.addActionListener(
                new java.awt.event.ActionListener() {
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {
                        rejectLeave();
                    }
                }
        );

        loadLeaves();
    }

    private void loadLeaves() {

        model.setRowCount(0);

        LeaveDAO dao =
                new LeaveDAO();

        List<Object[]> list =
                dao.getPendingLeaves();

        for(Object[] row : list) {

            model.addRow(row);
        }
    }

    private void approveLeave() {

        int row =
                table.getSelectedRow();

        if(row == -1) return;

        int id =
                (Integer) model.getValueAt(row,0);

        LeaveDAO dao =
                new LeaveDAO();

        dao.approveLeave(id);

        loadLeaves();
    }

    private void rejectLeave() {

        int row =
                table.getSelectedRow();

        if(row == -1) return;

        int id =
                (Integer) model.getValueAt(row,0);

        String reason =
                JOptionPane.showInputDialog(
                        "Reason"
                );

        LeaveDAO dao =
                new LeaveDAO();

        dao.rejectLeave(
                id,
                reason
        );

        loadLeaves();
    }
}