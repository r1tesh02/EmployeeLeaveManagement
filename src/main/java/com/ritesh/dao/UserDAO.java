package com.ritesh.dao;

import com.ritesh.DBConnection;
import com.ritesh.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User login(String username,
                      String password,
                      String role) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM Users WHERE username=? AND password=? AND role=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                User user = new User();

                user.setUserId(
                        rs.getInt("user_id")
                );

                user.setEmployeeId(
                        rs.getObject("employee_id") == null ?
                                null :
                                rs.getInt("employee_id")
                );

                user.setUsername(
                        rs.getString("username")
                );

                user.setPassword(
                        rs.getString("password")
                );

                user.setRole(
                        rs.getString("role")
                );

                return user;
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}