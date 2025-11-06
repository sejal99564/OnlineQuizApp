package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import models.User;

public class Quizservice {

    public static int createQuiz(User user, String title) {
        String sql = "INSERT INTO quizzes(title, teacher_id) VALUES(?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, title);
            ps.setInt(2, user.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int quizId = rs.getInt(1);
                    System.out.println("Quiz '" + title + "' created by " + user.getFullName());
                    return quizId;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error creating quiz: " + e.getMessage());
        }
        return -1;
    }
}
