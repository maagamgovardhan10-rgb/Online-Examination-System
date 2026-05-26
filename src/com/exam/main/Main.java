package com.exam.main;

import java.util.List;
import java.util.Scanner;

import com.exam.dao.QuestionDAO;

import com.exam.model.Question;
import com.exam.dao.ResultDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String studentName = sc.nextLine();

        QuestionDAO dao = new QuestionDAO();

        List<Question> questions = dao.getAllQuestions();

        int score = 0;

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");

        for (Question q : questions) {

            System.out.println();
            System.out.println(q.getId() + ". " + q.getQuestion());

            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());

            System.out.print("Enter your option number: ");

            int choice = sc.nextInt();
            sc.nextLine();

            String selectedAnswer = "";

            

            if (choice == 1) {
                selectedAnswer = q.getOption1();
            } else if (choice == 2) {
                selectedAnswer = q.getOption2();
            } else if (choice == 3) {
                selectedAnswer = q.getOption3();
            } else if (choice == 4) {
                selectedAnswer = q.getOption4();
            } else {
                selectedAnswer = "Wrong Option";
            }

            if (selectedAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        System.out.println();
        System.out.println("===== EXAM COMPLETED =====");
        System.out.println("Your Score: " + score);
        ResultDAO resultDAO = new ResultDAO();

        resultDAO.saveResult(studentName, score, questions.size());

        resultDAO.showLeaderboard();
        
        

       // sc.close();
        }
    }
}