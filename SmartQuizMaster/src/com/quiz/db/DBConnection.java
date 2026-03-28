package com.quiz.db;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // SQLite DB path
    private static final String DB_FILE = "data/smartquiz.db";
    private static final String DB_URL = "jdbc:sqlite:" + DB_FILE;

    static {
        try {
            // Ensure SQLite JDBC driver is loaded
            Class.forName("org.sqlite.JDBC");

            // Ensure 'data' folder exists
            File dbDir = new File("data");
            if (!dbDir.exists()) {
                dbDir.mkdirs();  // create 'data' folder
                System.out.println("'data' folder created for database");
            }

        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found. Add sqlite-jdbc jar to classpath.");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}
