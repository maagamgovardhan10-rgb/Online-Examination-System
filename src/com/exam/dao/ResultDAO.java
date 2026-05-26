package com.exam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.exam.util.DBConnection;

public class ResultDAO {

    public static void saveResult(String username, int score, int totalQuestions) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO results(username, score, total_questions) VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setInt(2, score);
            pst.setInt(3, totalQuestions);

            pst.executeUpdate();

            System.out.println("Result Saved Successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}