package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Reminder;
import java.util.*;

import java.sql.*;

public class ReminderDAO{
    public void addReminder(Reminder reminder){
        String query = "INSERT INTO reminders (applicationId, followUpDate, message, status) VALUES (?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, reminder.getApplicationId());
            pstmt.setDate(2, reminder.getFollowUpDate());
            pstmt.setString(3, reminder.getMessage());
            pstmt.setString(4, reminder.getStatus().name());

            pstmt.executeUpdate();
            System.out.println("Reminder added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add reminder.");
            e.printStackTrace();
        }
    }

    public List<Reminder> getAllReminders(){
        List<Reminder> reminders = new ArrayList<>();
        String query = "SELECT * FROM reminders ORDER BY followUpDate ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)){

            while(rs.next()){
                Reminder reminder = new Reminder();
                reminder.setId(rs.getInt("id"));
                reminder.setApplicationId(rs.getInt("applicationId"));
                reminder.setFollowUpDate(rs.getDate("followUpDate"));
                reminder.setMessage(rs.getString("message"));

                reminder.setStatus(Reminder.Status.valueOf(rs.getString("status")));

                reminders.add(reminder);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch reminders.");
            e.printStackTrace();
        }
        return reminders;
    }

    public List<Reminder> getRemindersByApplicationId(int applicationId){
        List<Reminder> reminders = new ArrayList<>();
        String query = "SELECT * FROM reminders WHERE applicationId = ? ORDER BY followUpDate ASC";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, applicationId);

            try(ResultSet rs = pstmt.executeQuery()){
                while (rs.next()) {
                    Reminder reminder = new Reminder();
                    reminder.setId(rs.getInt("id"));
                    reminder.setApplicationId(rs.getInt("applicationId"));
                    reminder.setFollowUpDate(rs.getDate("followUpDate"));
                    reminder.setMessage(rs.getString("message"));
                    reminder.setStatus(Reminder.Status.valueOf(rs.getString("status")));

                    reminders.add(reminder);
                }
            }
        }
        catch(SQLException e){
            System.out.println("Failed to fetch reminders for application.");
            e.printStackTrace();
        }
        return reminders;
    }

    public Reminder getReminderById(int id){
        String query = "SELECT * FROM reminders WHERE id = ?";
        Reminder reminder = null;

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    reminder = new Reminder();
                    reminder.setId(rs.getInt("id"));
                    reminder.setApplicationId(rs.getInt("applicationId"));
                    reminder.setFollowUpDate(rs.getDate("followUpDate"));
                    reminder.setMessage(rs.getString("message"));
                    reminder.setStatus(Reminder.Status.valueOf(rs.getString("status")));
                }
            }
        }
        catch(SQLException e){
            System.out.println("Reminder not found.");
            e.printStackTrace();
        }
        return reminder;
    }

    public void updateReminder(Reminder reminder) {
        String query = "UPDATE reminders SET applicationId = ?, followUpDate = ?, message = ?, status = ? WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, reminder.getApplicationId());
            pstmt.setDate(2, reminder.getFollowUpDate());
            pstmt.setString(3, reminder.getMessage());

            pstmt.setString(4, reminder.getStatus().name());

            pstmt.setInt(5, reminder.getId());

            int rowsAffected = pstmt.executeUpdate();
            if(rowsAffected > 0){
                System.out.println("Reminder updated successfully!");
            }

        }
        catch(SQLException e){
            System.out.println("Failed to update reminder.");
            e.printStackTrace();
        }
    }

    public void deleteReminder(int id){
        String query = "DELETE FROM reminders WHERE id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Reminder deleted successfully!");
            } else {
                System.out.println("No reminder found with that ID.");
            }

        }
        catch(SQLException e){
            System.out.println("Failed to delete reminder.");
            e.printStackTrace();
        }
    }
}
