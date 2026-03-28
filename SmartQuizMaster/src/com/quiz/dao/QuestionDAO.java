package com.quiz.dao;

import com.quiz.db.DBConnection;
import com.quiz.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    // Get all questions for a given level
    public static List<Question> getQuestionsByLevel(int level) {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE level = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, level);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Question q = new Question();
                q.setQuestionId(rs.getInt("question_id"));
                q.setLevel(rs.getInt("level"));
                q.setQuestionText(rs.getString("question_text"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrectOption(rs.getString("correct_option"));
                q.setHint(rs.getString("hint"));
                list.add(q);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Get all questions from database
    public static List<Question> getAllQuestions() {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Question q = new Question();
                q.setQuestionId(rs.getInt("question_id"));
                q.setLevel(rs.getInt("level"));
                q.setQuestionText(rs.getString("question_text"));
                q.setOptionA(rs.getString("option_a"));
                q.setOptionB(rs.getString("option_b"));
                q.setOptionC(rs.getString("option_c"));
                q.setOptionD(rs.getString("option_d"));
                q.setCorrectOption(rs.getString("correct_option"));
                q.setHint(rs.getString("hint"));
                list.add(q);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Add a new question
    public static boolean addQuestion(Question q) {
        String sql = "INSERT INTO questions (level, question_text, option_a, option_b, option_c, option_d, correct_option, hint) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, q.getLevel());
            ps.setString(2, q.getQuestionText());
            ps.setString(3, q.getOptionA());
            ps.setString(4, q.getOptionB());
            ps.setString(5, q.getOptionC());
            ps.setString(6, q.getOptionD());
            ps.setString(7, q.getCorrectOption());
            ps.setString(8, q.getHint());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

// Get question by ID
public static Question getQuestionById(int id) {
    String sql = "SELECT * FROM questions WHERE question_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Question q = new Question();
            q.setQuestionId(rs.getInt("question_id"));
            q.setLevel(rs.getInt("level"));
            q.setQuestionText(rs.getString("question_text"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            q.setCorrectOption(rs.getString("correct_option"));
            q.setHint(rs.getString("hint"));
            return q;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}

// Update existing question
public static boolean updateQuestion(Question q) {
    String sql = "UPDATE questions SET level = ?, question_text = ?, option_a = ?, option_b = ?, option_c = ?, option_d = ?, correct_option = ?, hint = ? WHERE question_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, q.getLevel());
        ps.setString(2, q.getQuestionText());
        ps.setString(3, q.getOptionA());
        ps.setString(4, q.getOptionB());
        ps.setString(5, q.getOptionC());
        ps.setString(6, q.getOptionD());
        ps.setString(7, q.getCorrectOption());
        ps.setString(8, q.getHint());
        ps.setInt(9, q.getQuestionId());
        int updated = ps.executeUpdate();
        return updated > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

// Delete question by id
public static boolean deleteQuestion(int id) {
    String sql = "DELETE FROM questions WHERE question_id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        int deleted = ps.executeUpdate();
        return deleted > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}
