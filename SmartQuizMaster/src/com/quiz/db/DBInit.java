package com.quiz.db;

import java.sql.Connection;
import java.sql.Statement;

public class DBInit {
    public static void init() {
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "user_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "email TEXT," +
                    "current_level INTEGER DEFAULT 0," +
                    "score INTEGER DEFAULT 0," +
                    "hints_used INTEGER DEFAULT 0" +
                    ")");

            st.execute("CREATE TABLE IF NOT EXISTS admin (" +
                    "admin_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL" +
                    ")");

            st.execute("CREATE TABLE IF NOT EXISTS questions (" +
                    "question_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "level INTEGER NOT NULL," +
                    "question_text TEXT NOT NULL," +
                    "option_a TEXT," +
                    "option_b TEXT," +
                    "option_c TEXT," +
                    "option_d TEXT," +
                    "correct_option TEXT," +
                    "hint TEXT" +
                    ")");

            st.execute("INSERT OR IGNORE INTO admin (username, password) VALUES ('admin', '" +
                    com.quiz.util.Security.sha256("admin123") + "')");

            System.out.println("Database initialized (data/smartquiz.db)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
