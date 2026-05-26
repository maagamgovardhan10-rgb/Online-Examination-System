
package com.onlineexam.ui;

import javax.swing.*;
import com.exam.dao.ResultDAO;

public class ExamPage extends JFrame {

    JLabel questionLabel;
    JRadioButton option1, option2, option3, option4;
    ButtonGroup group;
    JButton nextBtn;

    int currentQuestion = 0;
    int score = 0;

    String[] questions = {
        "1. Which language is used for Android development?",
        "2. Which keyword is used to inherit a class in Java?",
        "3. Which database are we using in this project?",
        "4. Which method is the starting point of Java program?",
        "5. Which component is used for button in Swing?"
    };

    String[][] options = {
        {"Python", "Java", "HTML", "CSS"},
        {"extends", "implements", "import", "package"},
        {"MongoDB", "MySQL", "Oracle", "SQLite"},
        {"start()", "run()", "main()", "execute()"},
        {"JLabel", "JButton", "JFrame", "JTextField"}
    };

    int[] answers = {1, 0, 1, 2, 1};

    public ExamPage() {
        setTitle("Online Examination System - Exam Page");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        questionLabel = new JLabel();
        questionLabel.setBounds(60, 50, 550, 30);
        add(questionLabel);

        option1 = new JRadioButton();
        option1.setBounds(80, 100, 300, 30);
        add(option1);

        option2 = new JRadioButton();
        option2.setBounds(80, 140, 300, 30);
        add(option2);

        option3 = new JRadioButton();
        option3.setBounds(80, 180, 300, 30);
        add(option3);

        option4 = new JRadioButton();
        option4.setBounds(80, 220, 300, 30);
        add(option4);

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(250, 300, 120, 40);
        add(nextBtn);

        loadQuestion();

        nextBtn.addActionListener(e -> {
            checkAnswer();

            currentQuestion++;

            if (currentQuestion < questions.length) {
                loadQuestion();
            } else {
                JOptionPane.showMessageDialog(this, "Exam Finished! Your Score: " + score + "/" + questions.length);
                ResultDAO.saveResult("admin", score, questions.length);
                dispose();
                new Dashboard().setVisible(true);
            }
        });
    }

    void loadQuestion() {
        group.clearSelection();

        questionLabel.setText(questions[currentQuestion]);
        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
        option4.setText(options[currentQuestion][3]);

        if (currentQuestion == questions.length - 1) {
            nextBtn.setText("Submit");
        } else {
            nextBtn.setText("Next");
        }
    }

    void checkAnswer() {
        int selectedAnswer = -1;

        if (option1.isSelected()) selectedAnswer = 0;
        else if (option2.isSelected()) selectedAnswer = 1;
        else if (option3.isSelected()) selectedAnswer = 2;
        else if (option4.isSelected()) selectedAnswer = 3;

        if (selectedAnswer == answers[currentQuestion]) {
            score++;
        }
    }

    public static void main(String[] args) {
        new ExamPage().setVisible(true);
    }
}
