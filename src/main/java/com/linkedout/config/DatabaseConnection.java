package com.linkedout.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection{
    private static final HikariDataSource dataSource; /*data source = pool manager*/

    static{ /*will run ONCE at start of application*/
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl("jdbc:mysql://localhost:3306/linkedout");
        config.setUsername("root");
        config.setPassword("akumit12");

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(30000); /*wait 30s if pool's full*/

        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        dataSource = new HikariDataSource(config);
        System.out.println("HikariCP Connection Pool Initialized!");
    }
    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException{
        return dataSource.getConnection();
    }
}