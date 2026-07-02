package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Referral;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    public List<Referral> getAllReferrals() {
        List<Referral> referrals = new ArrayList<>();
        String query = "SELECT * FROM referrals";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Referral referral = new Referral();
                referral.setId(rs.getInt("id"));
                referral.setApplicationId(rs.getInt("applicationId"));
                referral.setContactId(rs.getInt("contactId"));

                referrals.add(referral);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch all referrals.");
            e.printStackTrace();
        }
        return referrals;
    }

    public List<Referral> getReferralsByApplicationId(int applicationId) {
        List<Referral> referrals = new ArrayList<>();
        String query = "SELECT * FROM referrals WHERE applicationId = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, applicationId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Referral referral = new Referral();
                    referral.setId(rs.getInt("id"));
                    referral.setApplicationId(rs.getInt("applicationId"));
                    referral.setContactId(rs.getInt("contactId"));

                    referrals.add(referral);
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch referrals for this application.");
            e.printStackTrace();
        }
        return referrals;
    }

    public List<Referral> getReferralsByContactId(int contactId) {
        List<Referral> referrals = new ArrayList<>();
        String query = "SELECT * FROM referrals WHERE contactId = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, contactId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Referral referral = new Referral();
                    referral.setId(rs.getInt("id"));
                    referral.setApplicationId(rs.getInt("applicationId"));
                    referral.setContactId(rs.getInt("contactId"));

                    referrals.add(referral);
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch referrals by this contact.");
            e.printStackTrace();
        }
        return referrals;
    }

    public Referral getReferralById(int id) {
        String query = "SELECT * FROM referrals WHERE id = ?";
        Referral referral = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    referral = new Referral();
                    referral.setId(rs.getInt("id"));
                    referral.setApplicationId(rs.getInt("applicationId"));
                    referral.setContactId(rs.getInt("contactId"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Referral not found.");
            e.printStackTrace();
        }
        return referral;
    }

    public void updateReferral(Referral referral) {
        String query = "UPDATE referrals SET applicationId = ?, contactId = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, referral.getApplicationId());
            pstmt.setInt(2, referral.getContactId());
            pstmt.setInt(3, referral.getId()); // The WHERE clause

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Referral updated successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to update referral.");
            e.printStackTrace();
        }
    }

    public void deleteReferral(int id) {
        String query = "DELETE FROM referrals WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Referral deleted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to delete referral.");
            e.printStackTrace();
        }
    }
}
