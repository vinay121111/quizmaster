package com.quiz.dao;

import com.quiz.db.DBConnection;
import com.quiz.model.User;
import com.quiz.util.Security;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Register a new user
    public static boolean register(User user) {
        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, Security.sha256(user.getPassword()));
            ps.setString(3, user.getEmail());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Login user
    public static User login(String username, String password) {
        String sql = "SELECT user_id, username, email, current_level, score, hints_used " +
                "FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, Security.sha256(password));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setCurrentLevel(rs.getInt("current_level"));
                u.setScore(rs.getInt("score"));
                u.setHintsUsed(rs.getInt("hints_used"));
                return u;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update user progress
    public static boolean updateProgress(User user) {
        String sql = "UPDATE users SET current_level = ?, score = ?, hints_used = ? WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, user.getCurrentLevel());
            ps.setInt(2, user.getScore());
            ps.setInt(3, user.getHintsUsed());
            ps.setInt(4, user.getUserId());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get top N users by score
    public static List<User> getTopUsers(int limit) {
        List<User> list = new ArrayList<>();
        String sql = "SELECT username, score FROM users ORDER BY score DESC LIMIT ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setUsername(rs.getString("username"));
                u.setScore(rs.getInt("score"));
                list.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
