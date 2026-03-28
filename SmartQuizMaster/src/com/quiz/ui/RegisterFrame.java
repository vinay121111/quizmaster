package com.quiz.ui;

import com.quiz.dao.UserDAO;
import com.quiz.model.User;

import javax.swing.*;

public class RegisterFrame extends JFrame {
    private JTextField txtUser, txtEmail;
    private JPasswordField txtPass;

    public RegisterFrame() {
        setTitle("Register - SmartQuizMaster");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel(); p.setLayout(null);

        JLabel l1 = new JLabel("Username:"); l1.setBounds(40,40,80,25);
        txtUser = new JTextField(); txtUser.setBounds(140,40,200,25);

        JLabel l2 = new JLabel("Password:"); l2.setBounds(40,80,80,25);
        txtPass = new JPasswordField(); txtPass.setBounds(140,80,200,25);

        JLabel l3 = new JLabel("Email:"); l3.setBounds(40,120,80,25);
        txtEmail = new JTextField(); txtEmail.setBounds(140,120,200,25);

        JButton btn = new JButton("Register"); btn.setBounds(140,170,100,30);
        JButton back = new JButton("Back"); back.setBounds(250,170,90,30);

        p.add(l1); p.add(txtUser); p.add(l2); p.add(txtPass); p.add(l3); p.add(txtEmail);
        p.add(btn); p.add(back);
        add(p);

        // Register action
        btn.addActionListener(e -> {
            String username = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword());
            String email = txtEmail.getText().trim();

            if (username.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username and password required");
                return;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(pass);
            user.setEmail(email);

            boolean ok = UserDAO.register(user);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Registered! Please login.");
                LoginFrame lf = new LoginFrame(); lf.setVisible(true); dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed (maybe username taken)");
            }
        });

        // Back to login
        back.addActionListener(e -> {
            LoginFrame lf = new LoginFrame(); lf.setVisible(true); dispose();
        });
    }
}
