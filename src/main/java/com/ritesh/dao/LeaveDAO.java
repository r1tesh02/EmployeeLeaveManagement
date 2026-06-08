package com.ritesh.dao;

import com.ritesh.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    public void applyLeave(
            int employeeId,
            String leaveType,
            String startDate,
            String endDate,
            String reason) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO Leave_Applications(employee_id,leave_type,start_date,end_date,reason) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, employeeId);
            ps.setString(2, leaveType);
            ps.setString(3, startDate);
            ps.setString(4, endDate);
            ps.setString(5, reason);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public void approveLeave(int applicationId) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(
                            "UPDATE Leave_Applications SET status='Approved' WHERE application_id=?"
                    );

            ps.setInt(1, applicationId);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public void rejectLeave(
            int applicationId,
            String rejectionReason) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(
                            "UPDATE Leave_Applications SET status='Rejected', rejection_reason=? WHERE application_id=?"
                    );

            ps.setString(1, rejectionReason);
            ps.setInt(2, applicationId);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public List<Object[]> getPendingLeaves() {

        List<Object[]> leaves =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM Leave_Applications WHERE status='Pending'"
                    );

            while(rs.next()) {

                leaves.add(
                        new Object[]{
                                rs.getInt("application_id"),
                                rs.getInt("employee_id"),
                                rs.getString("leave_type"),
                                rs.getString("start_date"),
                                rs.getString("end_date"),
                                rs.getString("status")
                        }
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return leaves;
    }
    public List<Object[]> getEmployeeLeaves(
            int employeeId
    ) {

        List<Object[]> list =
                new ArrayList<Object[]>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM Leave_Applications " +
                            "WHERE employee_id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(
                    1,
                    employeeId
            );

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(
                        new Object[]{

                                rs.getInt(
                                        "application_id"
                                ),

                                rs.getString(
                                        "leave_type"
                                ),

                                rs.getDate(
                                        "start_date"
                                ),

                                rs.getDate(
                                        "end_date"
                                ),

                                rs.getString(
                                        "status"
                                )
                        }
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public int getApprovedLeaves() {

        return getCount("Approved");
    }

    public int getRejectedLeaves() {

        return getCount("Rejected");
    }

    public int getPendingLeaveCount() {

        return getCount("Pending");
    }

    private int getCount(String status) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) " +
                            "FROM Leave_Applications " +
                            "WHERE status=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    status
            );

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