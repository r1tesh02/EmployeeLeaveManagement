package com.ritesh.ui;

import com.ritesh.dao.EmployeeDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchPanel extends JPanel {

    private JTextField searchField;

    private JTable table;

    private DefaultTableModel model;

    public SearchPanel() {

        setLayout(new BorderLayout());

        JPanel top =
                new JPanel();

        searchField =
                new JTextField(20);

        JButton btn =
                new JButton("Search");

        top.add(searchField);
        top.add(btn);

        add(top,
                BorderLayout.NORTH);

        model =
                new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Department");
        model.addColumn("Designation");

        table =
                new JTable(model);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        btn.addActionListener(
                new java.awt.event.ActionListener() {
                    public void actionPerformed(
                            java.awt.event.ActionEvent e
                    ) {

                        search();
                    }
                }
        );
    }

    private void search() {

        model.setRowCount(0);

        EmployeeDAO dao =
                new EmployeeDAO();

        List<Object[]> list =
                dao.searchEmployee(
                        searchField.getText()
                );

        for(Object[] row : list) {

            model.addRow(row);
        }
    }
}