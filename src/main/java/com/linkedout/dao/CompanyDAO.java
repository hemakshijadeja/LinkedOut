package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Company;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CompanyDAO {
    public void addCompany(Company company){
        String query = "INSERT INTO companies (name, industry, location, website,notes) values (?,?,?,?,?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setString(1, company.getName());
            pstmt.setString(2, company.getIndustry());
            pstmt.setString(3, company.getLocation());
            pstmt.setString(4, company.getWebsite());
            pstmt.setString(5, company.getNotes());

            pstmt.executeUpdate();
            System.out.println("Company added successfully!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }
}
