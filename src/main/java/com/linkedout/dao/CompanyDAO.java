package com.linkedout.dao;

import com.linkedout.config.DatabaseConnection;
import com.linkedout.model.Company;

import java.sql.*;
import java.util.*;

public class CompanyDAO {
    public void addCompany(Company company){
        String query =  "INSERT INTO companies (name, industry, location, website, notes) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setString(1, company.getName());
            pstmt.setString(2, company.getIndustry());
            pstmt.setString(3, company.getLocation());
            pstmt.setString(4, company.getWebsite());
            pstmt.setString(5, company.getNotes());

            pstmt.executeUpdate();
            System.out.println("Company added successfully!");
        }
        catch(SQLException e){
            System.out.println("Failed to add company.");
            e.printStackTrace();
        }
    }

    public List<Company> getAllCompanies(){
            String query = "SELECT * FROM companies ORDER BY name asc";
            List<Company> companies = new ArrayList<>();

            try(Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)){
                while (rs.next()) {
                    Company company = new Company();

                    company.setId(rs.getInt("id"));
                    company.setName(rs.getString("name"));
                    company.setIndustry(rs.getString("industry"));
                    company.setLocation(rs.getString("location"));
                    company.setWebsite(rs.getString("website"));
                    company.setNotes(rs.getString("notes"));
                    company.setCreatedAt(rs.getTimestamp("createdAt"));

                    companies.add(company);
                }
            }
            catch(SQLException e){
                System.out.println("Failed to list all companies.");
                e.printStackTrace();
            }
            return companies;
    }

    public Company getCompanyById(int id){
        String query = "SELECT * FROM companies WHERE id = ?";
        Company company = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)){
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    company = new Company(); // 3. Only instantiate if a row actually exists
                    company.setId(rs.getInt("id"));
                    company.setName(rs.getString("name"));
                    company.setIndustry(rs.getString("industry"));
                    company.setLocation(rs.getString("location"));
                    company.setWebsite(rs.getString("website"));
                    company.setNotes(rs.getString("notes"));
                    company.setCreatedAt(rs.getTimestamp("createdAt"));
                }
            }
        }
        catch(SQLException e){
            System.out.println("Database error while fetching company.");
            e.printStackTrace();
        }

        return company;
    }
}