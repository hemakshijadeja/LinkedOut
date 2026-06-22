package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Role;
import java.sql.*;

public class RoleDAO {
    public void addRole(Role role){
        String query = "INSERT INTO roles (companyId, jobTitle, roleType, workMode, ctcMin, ctcMax) values (?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, role.getCompanyId());
            pstmt.setString(2, role.getJobTitle());
            pstmt.setString(3, role.getRoleType().name());
            pstmt.setString(4, role.getWorkMode().name());
            pstmt.setInt(5, role.getCtcMin());
            pstmt.setInt(6, role.getCtcMax());

            pstmt.executeUpdate();
            System.out.println("Role added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add role.");
            e.printStackTrace();
        }
    }
}
