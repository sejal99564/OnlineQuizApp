package utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import db.DBConnection;

public class QuestionService {

    public static void addQuestion(int quizId, Scanner sc) {
        try {
            System.out.print("Enter question text: ");
            String questionText = sc.nextLine();
            System.out.print("Option 1: ");
            String opt1 = sc.nextLine();
            System.out.print("Option 2: ");
            String opt2 = sc.nextLine();
            System.out.print("Option 3: ");
            String opt3 = sc.nextLine();
            System.out.print("Option 4: ");
            String opt4 = sc.nextLine();
            System.out.print("Correct option (1-4): ");
            int correct = sc.nextInt();
            sc.nextLine(); // consume newline

            String sql = "INSERT INTO questions(quiz_id, question_text, option1, option2, option3, option4, correct_option) VALUES(?,?,?,?,?,?,?)";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, quizId);
                ps.setString(2, questionText);
                ps.setString(3, opt1);
                ps.setString(4, opt2);
                ps.setString(5, opt3);
                ps.setString(6, opt4);
                ps.setInt(7, correct);

                ps.executeUpdate();
                System.out.println("Question added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding question: " + e.getMessage());
        }
    }

    public static void displayQuizzes() {
        String sql = "SELECT quiz_id, title FROM quizzes";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            System.out.println("Available Quizzes:");
            while (rs.next()) {
                System.out.println(rs.getInt("quiz_id") + ". " + rs.getString("title"));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching quizzes: " + e.getMessage());
        }
    }

    public static void attemptQuiz(int quizId, Scanner sc, int studentId) {
        String sql = "SELECT * FROM questions WHERE quiz_id=?";
        int score = 0;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quizId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getString("question_text"));
                System.out.println("1. " + rs.getString("option1"));
                System.out.println("2. " + rs.getString("option2"));
                System.out.println("3. " + rs.getString("option3"));
                System.out.println("4. " + rs.getString("option4"));
                System.out.print("Your answer: ");
                int ans = sc.nextInt();
                sc.nextLine();
                if (ans == rs.getInt("correct_option")) score++;
            }

            // save student attempt
            String insert = "INSERT INTO student_attempts(student_id, quiz_id, score) VALUES(?,?,?)";
            try (PreparedStatement ps2 = conn.prepareStatement(insert)) {
                ps2.setInt(1, studentId);
                ps2.setInt(2, quizId);
                ps2.setInt(3, score);
                ps2.executeUpdate();
            }

            System.out.println("Quiz completed! Your score: " + score);

        } catch (SQLException e) {
            System.out.println("Error attempting quiz: " + e.getMessage());
        }
    }
}
