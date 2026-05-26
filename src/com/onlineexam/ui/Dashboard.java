package com.onlineexam.ui;

import javax.swing.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Online Examination System - Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Welcome to Online Examination System");
        title.setBounds(100, 40, 350, 30);
        add(title);

        JButton startExamBtn = new JButton("Start Exam");
        startExamBtn.setBounds(170, 120, 150, 40);
        add(startExamBtn);

        JButton resultBtn = new JButton("View Result");
        resultBtn.setBounds(170, 180, 150, 40);
        add(resultBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(170, 240, 150, 40);
        add(logoutBtn);

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginPage().setVisible(true);
        });
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginPage().setVisible(true);
        });

        startExamBtn.addActionListener(e -> {

            dispose();

            new ExamPage().setVisible(true);

        });
        resultBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Result page will open next");
        });

        }
    

    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}
