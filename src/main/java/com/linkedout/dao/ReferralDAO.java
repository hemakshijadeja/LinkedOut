package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Referral;
import java.sql.*;

public class ReferralDAO{
    public void addReferral(Referral referral){
        String query = "INSERT INTO referrals (applicationId, contactId) VALUES (?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, referral.getApplicationId());
            pstmt.setInt(2, referral.getContactId());

            pstmt.executeUpdate();
            System.out.println("Referral added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add refrral.");
            e.printStackTrace();
        }
    }
}
