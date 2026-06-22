package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Reminder;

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
}
