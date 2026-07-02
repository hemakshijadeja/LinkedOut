package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Role;
import java.sql.*;
import java.util.*;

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

    public List<Role> getAllRoles(){
        List<Role> roles = new ArrayList<>();
        String query = "SELECT * FROM roles ORDER BY jobTitle ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)){

            while (rs.next()) {
                Role role = new Role();
                role.setId(rs.getInt("id"));
                role.setCompanyId(rs.getInt("companyId"));
                role.setJobTitle(rs.getString("jobTitle"));

                // Converting Strings to Enums
                role.setRoleType(Role.RoleType.valueOf(rs.getString("roleType")));
                role.setWorkMode(Role.WorkMode.valueOf(rs.getString("workMode")));

                role.setCtcMin(rs.getInt("ctcMin"));
                role.setCtcMax(rs.getInt("ctcMax"));

                roles.add(role);
            }
        }
        catch(SQLException e){
            System.out.println("Failed to fetch roles.");
            e.printStackTrace();
        }
        return roles;
    }

    public List<Role> getRolesByCompanyId(int companyId){
        List<Role> roles = new ArrayList<>();
        String query = "SELECT * FROM roles WHERE companyId = ? ORDER BY jobTitle ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, companyId);

            try(ResultSet rs = pstmt.executeQuery()){
                while (rs.next()) {
                    Role role = new Role();
                    role.setId(rs.getInt("id"));
                    role.setCompanyId(rs.getInt("companyId"));
                    role.setJobTitle(rs.getString("jobTitle"));
                    role.setRoleType(Role.RoleType.valueOf(rs.getString("roleType")));
                    role.setWorkMode(Role.WorkMode.valueOf(rs.getString("workMode")));
                    role.setCtcMin(rs.getInt("ctcMin"));
                    role.setCtcMax(rs.getInt("ctcMax"));

                    roles.add(role);
                }
            }
        }
        catch (SQLException e){
            System.out.println("Failed to fetch roles for company.");
            e.printStackTrace();
        }
        return roles;
    }

    public Role getRoleById(int id){
        String query = "SELECT * FROM roles WHERE id = ?";
        Role role = null;

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    role = new Role();
                    role.setId(rs.getInt("id"));
                    role.setCompanyId(rs.getInt("companyId"));
                    role.setJobTitle(rs.getString("jobTitle"));
                    role.setRoleType(Role.RoleType.valueOf(rs.getString("roleType")));
                    role.setWorkMode(Role.WorkMode.valueOf(rs.getString("workMode")));
                    role.setCtcMin(rs.getInt("ctcMin"));
                    role.setCtcMax(rs.getInt("ctcMax"));
                }
            }
        }
        catch(SQLException e){
            System.out.println("Role not found.");
            e.printStackTrace();
        }
        return role;
    }

    public void updateRole(Role role){
        String query = "UPDATE roles SET companyId = ?, jobTitle = ?, roleType = ?, workMode = ?, ctcMin = ?, ctcMax = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, role.getCompanyId());
            pstmt.setString(2, role.getJobTitle());

            // Convert Enums to Strings for MySQL
            pstmt.setString(3, role.getRoleType().name());
            pstmt.setString(4, role.getWorkMode().name());

            pstmt.setInt(5, role.getCtcMin());
            pstmt.setInt(6, role.getCtcMax());
            pstmt.setInt(7, role.getId());

            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected > 0){
                System.out.println("Role updated successfully!");
            }

        }
        catch(SQLException e){
            System.out.println("Failed to update role.");
            e.printStackTrace();
        }
    }

    public void deleteRole(int id){
        String query = "DELETE FROM roles WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Role deleted successfully!");
            } else {
                System.out.println("No role found with that ID.");
            }

        }
        catch(SQLException e){
            System.out.println("Failed to delete role.");
            e.printStackTrace();
        }
    }
}
