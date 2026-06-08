package com.ritesh.dao;

import com.ritesh.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class EmployeeDAO {

    public void addEmployee(
            String firstName,
            String lastName,
            String department,
            String designation,
            String username,
            String password) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            conn.setAutoCommit(false);

            String empSql =
                    "INSERT INTO Employees(first_name,last_name,department,designation,leave_balance) VALUES(?,?,?,?,20)";

            PreparedStatement empPs =
                    conn.prepareStatement(
                            empSql,
                            Statement.RETURN_GENERATED_KEYS
                    );

            empPs.setString(1, firstName);
            empPs.setString(2, lastName);
            empPs.setString(3, department);
            empPs.setString(4, designation);

            empPs.executeUpdate();

            ResultSet rs =
                    empPs.getGeneratedKeys();

            int employeeId = 0;

            if(rs.next()) {

                employeeId =
                        rs.getInt(1);
            }

            String userSql =
                    "INSERT INTO Users(employee_id,username,password,role) VALUES(?,?,?,'Employee')";

            PreparedStatement userPs =
                    conn.prepareStatement(userSql);

            userPs.setInt(1, employeeId);
            userPs.setString(2, username);
            userPs.setString(3, password);

            userPs.executeUpdate();

            conn.commit();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteEmployee(int employeeId) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(
                            "DELETE FROM Employees WHERE employee_id=?"
                    );

            ps.setInt(1, employeeId);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public List<Object[]> getAllEmployees() {

        List<Object[]> employees =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM Employees"
                    );

            while(rs.next()) {

                employees.add(
                        new Object[]{
                                rs.getInt("employee_id"),
                                rs.getString("first_name"),
                                rs.getString("last_name"),
                                rs.getString("department"),
                                rs.getString("designation"),
                                rs.getInt("leave_balance")
                        }
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return employees;
    }
    public List<Object[]> searchEmployee(
            String keyword
    ) {

        List<Object[]> list =
                new ArrayList<Object[]>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM Employees " +
                            "WHERE first_name LIKE ? " +
                            "OR last_name LIKE ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1,"%"+keyword+"%");
            ps.setString(2,"%"+keyword+"%");

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(
                        new Object[]{

                                rs.getInt("employee_id"),

                                rs.getString("first_name"),

                                rs.getString("last_name"),

                                rs.getString("department"),

                                rs.getString("designation")
                        }
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
    public int getTotalEmployees() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM Employees";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                return rs.getInt(1);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return 0;
    }
}
