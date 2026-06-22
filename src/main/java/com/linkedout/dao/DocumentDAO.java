package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Document;
import java.sql.*;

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
}
