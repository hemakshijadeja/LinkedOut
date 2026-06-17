package com.linkedout;

import com.linkedout.config.DatabaseConnection;
import java.sql.Connection;

public class Main {
    public static void main(String[] args){
        System.out.println("Starting LinkedOut Tracker...");
        Connection conn = DatabaseConnection.getConnection();
    }
}
