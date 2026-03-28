package com.quiz.ui;

import com.quiz.dao.UserDAO;
import com.quiz.model.User;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("SmartQuizMaster - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JLabel lblUser = new JLabel("Username:"); lblUser.setBounds(50, 40, 80, 25);
        txtUsername = new JTextField(); txtUsername.setBounds(140, 40, 180, 25);

        JLabel lblPass = new JLabel("Password:"); lblPass.setBounds(50, 80, 80, 25);
        txtPassword = new JPasswordField(); txtPassword.setBounds(140, 80, 180, 25);

        JButton btnLogin = new JButton("Login"); btnLogin.setBounds(140, 120, 80, 30);
        JButton btnRegister = new JButton("Register"); btnRegister.setBounds(230, 120, 90, 30);

        p.add(lblUser); p.add(txtUsername); p.add(lblPass); p.add(txtPassword);
        p.add(btnLogin); p.add(btnRegister);
        add(p);

        // Login button action
        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter both fields");
                return;
            }

            // Admin login
            if (username.equals("admin") && password.equals("admin123")) {
                AdminDashboard ad = new AdminDashboard();
                ad.setVisible(true);
                dispose();
                return;
            }

            // User login
            User u = UserDAO.login(username, password);
            if (u != null) {
                UserDashboard ud = new UserDashboard(u);
                ud.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials");
            }
        });

        // Register button action
        btnRegister.addActionListener(e -> {
            RegisterFrame rf = new RegisterFrame();
            rf.setVisible(true);
            dispose();
        });
    }
}
