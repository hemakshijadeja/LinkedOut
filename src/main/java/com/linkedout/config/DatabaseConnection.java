package com.linkedout.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/linkedout";
    private static final String USER = "root";
    private static final String PASSWORD = "hemy27";

    private static Connection connection = null;

    private DatabaseConnection(){}

    public static Connection getConnection(){
        if(connection == null){
            try{
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection successful!");
            } catch(SQLException e){
                System.out.println("Database connection failed!");
                e.printStackTrace();
            }
        }
        return connection;
    }
}
