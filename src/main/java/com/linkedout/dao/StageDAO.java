package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Stage;
import java.sql.*;
import java.util.*;

public class StageDAO{
    public void addStage(Stage stage){
        String query = "INSERT INTO stages (applicationId, type, scheduledDate, outcome, feedbackNotes) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, stage.getApplicationId());
            pstmt.setString(2, stage.getType().name());
            pstmt.setDate(3, stage.getScheduledDate());
            pstmt.setString(4, stage.getOutcome().name());
            pstmt.setString(5, stage.getFeedbackNotes());

            pstmt.executeUpdate();
            System.out.println("Stage added sucessfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add stage.");
            e.printStackTrace();
        }
    }

    public List<Stage> getAllStages() {
        List<Stage> stages = new ArrayList<>();
        String query = "SELECT * FROM stages ORDER BY scheduledDate ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)){

            while(rs.next()){
                Stage stage = new Stage();
                stage.setId(rs.getInt("id"));
                stage.setApplicationId(rs.getInt("applicationId"));

                // Convert Strings to Enums
                stage.setType(Stage.Type.valueOf(rs.getString("type")));
                stage.setOutcome(Stage.Outcome.valueOf(rs.getString("outcome")));

                stage.setScheduledDate(rs.getDate("scheduledDate"));
                stage.setFeedbackNotes(rs.getString("feedbackNotes"));

                stages.add(stage);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch all stages.");
            e.printStackTrace();
        }
        return stages;
    }

    public List<Stage> getStagesByApplicationId(int applicationId){
        List<Stage> stages = new ArrayList<>();
        String query = "SELECT * FROM stages WHERE applicationId = ? ORDER BY scheduledDate ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, applicationId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Stage stage = new Stage();
                    stage.setId(rs.getInt("id"));
                    stage.setApplicationId(rs.getInt("applicationId"));
                    stage.setType(Stage.Type.valueOf(rs.getString("type")));
                    stage.setOutcome(Stage.Outcome.valueOf(rs.getString("outcome")));
                    stage.setScheduledDate(rs.getDate("scheduledDate"));
                    stage.setFeedbackNotes(rs.getString("feedbackNotes"));

                    stages.add(stage);
                }
            }
        }
        catch (SQLException e){
            System.out.println("Failed to fetch stages for application.");
            e.printStackTrace();
        }
        return stages;
    }

    public Stage getStageById(int id){
        String query = "SELECT * FROM stages WHERE id = ?";
        Stage stage = null;

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    stage = new Stage();
                    stage.setId(rs.getInt("id"));
                    stage.setApplicationId(rs.getInt("applicationId"));
                    stage.setType(Stage.Type.valueOf(rs.getString("type")));
                    stage.setOutcome(Stage.Outcome.valueOf(rs.getString("outcome")));
                    stage.setScheduledDate(rs.getDate("scheduledDate"));
                    stage.setFeedbackNotes(rs.getString("feedbackNotes"));
                }
            }
        }
        catch(SQLException e){
            System.out.println("Stage not found.");
            e.printStackTrace();
        }
        return stage;
    }

    public void updateStage(Stage stage){
        String query = "UPDATE stages SET applicationId = ?, type = ?, scheduledDate = ?, outcome = ?, feedbackNotes = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, stage.getApplicationId());
            pstmt.setString(2, stage.getType().name());
            pstmt.setDate(3, stage.getScheduledDate());
            pstmt.setString(4, stage.getOutcome().name());
            pstmt.setString(5, stage.getFeedbackNotes());
            pstmt.setInt(6, stage.getId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Stage updated successfully!");
            }
        }
        catch(SQLException e){
            System.out.println("Failed to update stage.");
            e.printStackTrace();
        }
    }

    public void deleteStage(int id){
        String query = "DELETE FROM stages WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Stage deleted successfully!");
            } else {
                System.out.println("No stage found with that ID.");
            }

        }
        catch(SQLException e){
            System.out.println("Failed to delete stage.");
            e.printStackTrace();
        }
    }
}
