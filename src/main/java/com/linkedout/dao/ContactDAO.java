package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Contact;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAO{
    public void addContact(Contact contact){
        String query = "INSERT INTO contacts (companyId, name, designation, howYouKnow, linkedinUrl) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, contact.getCompanyId());
            pstmt.setString(2, contact.getName());
            pstmt.setString(3, contact.getDesignation());
            pstmt.setString(4, contact.getHowYouKnow());
            pstmt.setString(5, contact.getLinkedinUrl());

            pstmt.executeUpdate();
            System.out.println("Contact added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add contact.");
            e.printStackTrace();
        }
    }

    public List<Contact> getAllContacts(){
        String query = "SELECT * FROM contacts ORDER BY name ASC";
        List<Contact> contacts = new ArrayList();

        try(Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)){
            while(rs.next()) {
                Contact contact = new Contact();
                contact.setId(rs.getInt("id"));
                contact.setCompanyId(rs.getInt("companyId"));
                contact.setName(rs.getString("name"));
                contact.setDesignation(rs.getString("designation"));
                contact.setHowYouKnow(rs.getString("howYouKnow"));
                contact.setLinkedinUrl(rs.getString("linkedinUrl"));

                contacts.add(contact);
            }
        }
        catch(SQLException e){
            System.out.println("Failed to fetch contacts.");
            e.printStackTrace();
        }

        return contacts;
    }

    public List<Contact> getContactsByCompanyId(int companyId) {
        List<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM contacts WHERE companyId = ? ORDER BY name ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, companyId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Contact contact = new Contact();
                    contact.setId(rs.getInt("id"));
                    contact.setCompanyId(rs.getInt("companyId"));
                    contact.setName(rs.getString("name"));
                    contact.setDesignation(rs.getString("designation"));
                    contact.setHowYouKnow(rs.getString("howYouKnow"));
                    contact.setLinkedinUrl(rs.getString("linkedinUrl"));

                    contacts.add(contact);
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch contacts for company.");
            e.printStackTrace();
        }
        return contacts;
    }

    public Contact getContactById(int id) {
        String query = "SELECT * FROM contacts WHERE id = ?";
        Contact contact = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    contact = new Contact();
                    contact.setId(rs.getInt("id"));
                    contact.setCompanyId(rs.getInt("companyId"));
                    contact.setName(rs.getString("name"));
                    contact.setDesignation(rs.getString("designation"));
                    contact.setHowYouKnow(rs.getString("howYouKnow"));
                    contact.setLinkedinUrl(rs.getString("linkedinUrl"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Contact not found.");
            e.printStackTrace();
        }
        return contact;
    }

    public void updateContact(Contact contact) {
        String query = "UPDATE contacts SET companyId = ?, name = ?, designation = ?, howYouKnow = ?, linkedinUrl = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, contact.getCompanyId());
            pstmt.setString(2, contact.getName());
            pstmt.setString(3, contact.getDesignation());
            pstmt.setString(4, contact.getHowYouKnow());
            pstmt.setString(5, contact.getLinkedinUrl());
            pstmt.setInt(6, contact.getId()); // Don't forget the ID for the WHERE clause!

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Contact updated successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to update contact.");
            e.printStackTrace();
        }
    }
    public void deleteContact(int id) {
        String query = "DELETE FROM contacts WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Contact deleted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to delete contact.");
            e.printStackTrace();
        }
    }

}
