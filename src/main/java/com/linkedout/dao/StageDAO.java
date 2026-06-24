package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Company;
import com.linkedout.model.Stage;
import java.sql.*;

public class StageDAO {
    public void addStage(Stage stage){
        String query = "INSERT INTO stages (applicationId, type, scheduledDate, outcome, feedbackNotes) values (?,?,?,?,?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, stage.getApplicationId());
            pstmt.setString(2, stage.getType().name());
            pstmt.setDate(3, stage.getScheduledDate());
            pstmt.setString(4, stage.getOutcome().name());
            pstmt.setString(5, stage.getFeedbackNotes());

            pstmt.executeUpdate();
            System.out.println("Stage added successfully!");
        } catch(SQLException e){
            System.out.println("Failed to add stage.");
            e.printStackTrace();
        }
    }
}
