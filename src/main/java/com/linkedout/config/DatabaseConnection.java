package com.linkedout.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final HikariDataSource datasource;
    static{
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/linkedout");
        config.setUsername("root");
        config.setPassword("hemy27");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(30000);
        config.addDataSourceProperty("cachePrepStmts","true");
        config.addDataSourceProperty("prepStmtCacheSize","250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit","2048");
        datasource = new HikariDataSource(config);
        System.out.println("HikariCP Connection Pool Initialized!");
    }
    private DatabaseConnection(){}

    public static Connection getConnection() throws SQLException{
        return datasource.getConnection();
    }
}