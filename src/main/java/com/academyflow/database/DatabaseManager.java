package com.academyflow.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

/**
 * Singleton Database Manager for SQLite Connection
 */
public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:academy_flow.db";
    private static DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() {
        try {
            System.out.println("DatabaseManager: Connecting to " + URL);
            connection = DriverManager.getConnection(URL);
            System.out.println("DatabaseManager: Connection established.");
            initializeDatabase();
        } catch (SQLException e) {
            System.err.println("Database Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    private void initializeDatabase() {
        try (Statement stmt = connection.createStatement()) {
            
            // Read schema.sql from resources
            var inputStream = getClass().getResourceAsStream("/database/schema.sql");
            if (inputStream != null) {
                String schema = new BufferedReader(new InputStreamReader(inputStream))
                        .lines().collect(Collectors.joining("\n"));
                
                // SQLite JDBC might not support multiple statements in one executeUpdate
                // splitting by ; is a simple way
                for (String sql : schema.split(";")) {
                    if (!sql.trim().isEmpty()) {
                        stmt.execute(sql);
                    }
                }
                
                // Migration: Add group_id to payments if it doesn't exist
                try {
                    stmt.execute("ALTER TABLE payments ADD COLUMN group_id INTEGER REFERENCES groups_table(id) ON DELETE SET NULL;");
                } catch (Exception ignored) {
                    // Column might already exist
                }
                
                System.out.println("Database initialized successfully.");
            }
        } catch (Exception e) {
            System.err.println("Schema Initialization Error: " + e.getMessage());
        }
    }
}
