package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Offer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    public List<Offer> getAllOffers() {
        List<Offer> offers = new ArrayList<>();
        String query = "SELECT * FROM offers ORDER BY deadlineToAccept ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Offer offer = new Offer();
                offer.setId(rs.getInt("id"));
                offer.setApplicationId(rs.getInt("applicationId"));
                offer.setCtc(rs.getInt("ctc"));
                offer.setJoiningDate(rs.getDate("joiningDate"));
                offer.setDeadlineToAccept(rs.getDate("deadlineToAccept"));
                offer.setNotes(rs.getString("notes"));

                offers.add(offer);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch all offers.");
            e.printStackTrace();
        }
        return offers;
    }

    public List<Offer> getOffersByApplicationId(int applicationId) {
        List<Offer> offers = new ArrayList<>();
        String query = "SELECT * FROM offers WHERE applicationId = ? ORDER BY deadlineToAccept ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, applicationId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Offer offer = new Offer();
                    offer.setId(rs.getInt("id"));
                    offer.setApplicationId(rs.getInt("applicationId"));
                    offer.setCtc(rs.getInt("ctc"));
                    offer.setJoiningDate(rs.getDate("joiningDate"));
                    offer.setDeadlineToAccept(rs.getDate("deadlineToAccept"));
                    offer.setNotes(rs.getString("notes"));

                    offers.add(offer);
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch offers for this application.");
            e.printStackTrace();
        }
        return offers;
    }

    public Offer getOfferById(int id) {
        String query = "SELECT * FROM offers WHERE id = ?";
        Offer offer = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    offer = new Offer();
                    offer.setId(rs.getInt("id"));
                    offer.setApplicationId(rs.getInt("applicationId"));
                    offer.setCtc(rs.getInt("ctc"));
                    offer.setJoiningDate(rs.getDate("joiningDate"));
                    offer.setDeadlineToAccept(rs.getDate("deadlineToAccept"));
                    offer.setNotes(rs.getString("notes"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Offer not found.");
            e.printStackTrace();
        }
        return offer;
    }

    public void updateOffer(Offer offer) {
        String query = "UPDATE offers SET applicationId = ?, ctc = ?, joiningDate = ?, deadlineToAccept = ?, notes = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, offer.getApplicationId());
            pstmt.setInt(2, offer.getCtc());
            pstmt.setDate(3, offer.getJoiningDate());
            pstmt.setDate(4, offer.getDeadlineToAccept());
            pstmt.setString(5, offer.getNotes());
            pstmt.setInt(6, offer.getId()); // The WHERE clause

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Offer updated successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to update offer.");
            e.printStackTrace();
        }
    }

    public void deleteOffer(int id) {
        String query = "DELETE FROM offers WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Offer deleted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to delete offer.");
            e.printStackTrace();
        }
    }
}
