package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Application;
import java.sql.*;

public class ApplicationDAO {
    public void addApplication(Application application){
        String query = "INSERT INTO applications (roleId, dateApplied, source, currentStatus) VALUES (?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, application.getRoleId());
            pstmt.setDate(2, application.getDateApplied());
            pstmt.setString(3, application.getSource().name());
            pstmt.setString(4, application.getCurrentStatus().name());

            pstmt.executeUpdate();
            System.out.println("Application added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add application.");
            e.printStackTrace();
        }
    }
}
