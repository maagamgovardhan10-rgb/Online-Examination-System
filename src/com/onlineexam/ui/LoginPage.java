package com.onlineexam.ui;

import javax.swing.*;

public class LoginPage extends JFrame {

    public LoginPage() {

        setTitle("Login Page");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 50, 100, 30);
        add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 50, 150, 30);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 30);
        add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 100, 150, 30);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 160, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if(username.equals("admin") && password.equals("1234")) {

                JOptionPane.showMessageDialog(this, "Login Successful");

                dispose();

                new Dashboard().setVisible(true);

            } else {

                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        });
    }

    public static void main(String[] args) {

        new LoginPage().setVisible(true);
    }
}
