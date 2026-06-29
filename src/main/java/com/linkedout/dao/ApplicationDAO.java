package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Application;
import com.sun.scenario.effect.impl.prism.PrReflectionPeer;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    public List<Application> getAllApplications(){
        List<Application> applications = new ArrayList<>();
        String query = "SELECT * FROM applications ORDER BY lastUpdated DESC";

        try(Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)){

            while(rs.next()){
                Application app = new Application();
                app.setId(rs.getInt("id"));
                app.setRoleId(rs.getInt("roleId"));
                app.setDateApplied(rs.getDate("dateApplied"));

                app.setSource(Application.Source.valueOf(rs.getString("source")));
                app.setCurrentStatus(Application.CurrentStatus.valueOf(rs.getString("currentStatus")));

                app.setLastUpdated(rs.getTimestamp("lastUpdated"));

            }
        }
        catch(SQLException e){
            System.out.println("Failed to get all applications.");
            e.printStackTrace();
        }

        return applications;
    }

    public Application getApplicationById(int id){
        String query = "SELECT * FROM applications WHERE id = ?";
        Application app = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    app = new Application();
                    app.setId(rs.getInt("id"));
                    app.setRoleId(rs.getInt("roleId"));
                    app.setDateApplied(rs.getDate("dateApplied"));
                    app.setSource(Application.Source.valueOf(rs.getString("source")));
                    app.setCurrentStatus((Application.CurrentStatus.valueOf(rs.getString("currentStatus"))));
                    app.setLastUpdated(rs.getTimestamp("lastUpdated"));
                }
            }
        }
        catch(SQLException e){
            System.out.println("Application not found.");
            e.printStackTrace();
        }
        return app;
    }

    public void deleteApplication(int id){
        String query = "DELETE FROM applications where id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected > 0) System.out.println("Application deleted successfully.");
            else System.out.println("No application found with that id.");
        }
        catch(SQLException e){
            System.out.println("Failed to delete application.");
            e.printStackTrace();
        }
    }
}
