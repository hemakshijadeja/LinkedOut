package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Document;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DocumentDAO{
    public void addDocument(Document document){
        String query = "INSERT INTO documents (applicationId, resumeVersion, coverLetter) VALUES (?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, document.getApplicationId());
            pstmt.setString(2, document.getResumeVersion());
            pstmt.setString(3, document.getCoverLetter());

            pstmt.executeUpdate();
            System.out.println("Document added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add document.");
            e.printStackTrace();
        }
    }

    public List<Document> getDocumentsByApplicationId(int applicationId) {
        List<Document> documents = new ArrayList<>();
        String query = "SELECT * FROM documents WHERE applicationId = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, applicationId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Document doc = new Document();
                    doc.setId(rs.getInt("id"));
                    doc.setApplicationId(rs.getInt("applicationId"));
                    doc.setResumeVersion(rs.getString("resumeVersion"));
                    doc.setCoverLetter(rs.getString("coverLetter"));

                    documents.add(doc);
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch documents for this application.");
            e.printStackTrace();
        }
        return documents;
    }

    public Document getDocumentById(int id) {
        String query = "SELECT * FROM documents WHERE id = ?";
        Document document = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    document = new Document();
                    document.setId(rs.getInt("id"));
                    document.setApplicationId(rs.getInt("applicationId"));
                    document.setResumeVersion(rs.getString("resumeVersion"));
                    document.setCoverLetter(rs.getString("coverLetter"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Document not found.");
            e.printStackTrace();
        }
        return document;
    }

    public void updateDocument(Document document) {
        String query = "UPDATE documents SET applicationId = ?, resumeVersion = ?, coverLetter = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, document.getApplicationId());
            pstmt.setString(2, document.getResumeVersion());
            pstmt.setString(3, document.getCoverLetter());
            pstmt.setInt(4, document.getId()); // The WHERE clause

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Document updated successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to update document.");
            e.printStackTrace();
        }
    }

    public void deleteDocument(int id) {
        String query = "DELETE FROM documents WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Document deleted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Failed to delete document.");
            e.printStackTrace();
        }
    }
}
