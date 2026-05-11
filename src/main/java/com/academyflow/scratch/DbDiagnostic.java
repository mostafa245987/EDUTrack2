package com.academyflow.scratch;

import com.academyflow.database.DatabaseManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DbDiagnostic {
    public static void main(String[] args) {
        try {
            Connection conn = DatabaseManager.getInstance().getConnection();
            if (conn == null) {
                System.out.println("Connection is NULL");
                return;
            }
            System.out.println("Connected to database.");
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                System.out.println("User found: " + rs.getString("username") + " / " + rs.getString("password"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
