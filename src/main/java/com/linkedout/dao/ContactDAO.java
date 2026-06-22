package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Contact;
import java.sql.*;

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
}
