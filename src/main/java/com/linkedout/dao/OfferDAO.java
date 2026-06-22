package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Offer;
import java.sql.*;

public class OfferDAO{
    public void addOffer(Offer offer){
        String query = "INSERT INTO offers (applicationId, ctc, joiningDate, deadlineToAccept, notes) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, offer.getApplicationId());
            pstmt.setInt(2, offer.getCtc());
            pstmt.setDate(3, offer.getJoiningDate());
            pstmt.setDate(4, offer.getDeadlineToAccept());
            pstmt.setString(5, offer.getNotes());

            pstmt.executeUpdate();
            System.out.println("Offer added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add offer.");
            e.printStackTrace();
        }
    }
}
