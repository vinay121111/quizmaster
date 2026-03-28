package com.quiz.ui;

import com.quiz.dao.QuestionDAO;
import com.quiz.dao.UserDAO;
import com.quiz.model.Question;
import com.quiz.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class UserDashboard extends JFrame {

    private User user;
    private JLabel lblLevel, lblScore, lblHints;
    private JTextArea txtTopUsers;

    public UserDashboard(User u) {
        this.user = u;
        setTitle("User Dashboard - " + u.getUsername());
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(245, 245, 245));

        lblLevel = new JLabel("Current Level: " + user.getCurrentLevel());
        lblLevel.setBounds(30, 30, 200, 25);
        lblLevel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        lblScore = new JLabel("Score: " + user.getScore());
        lblScore.setBounds(30, 70, 200, 25);
        lblScore.setFont(new Font("Segoe UI", Font.BOLD, 16));

        lblHints = new JLabel("Hints used: " + user.getHintsUsed());
        lblHints.setBounds(30, 110, 200, 25);
        lblHints.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnStart = new JButton("Continue Quiz");
        btnStart.setBounds(30, 160, 150, 35);
        btnStart.setBackground(new Color(50, 205, 50));
        btnStart.setForeground(Color.black);
        btnStart.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnStart.setFocusPainted(false);

        JButton btnView = new JButton("View Progress");
        btnView.setBounds(200, 160, 150, 35);
        btnView.setBackground(new Color(30, 144, 255));
        btnView.setForeground(Color.WHITE);
        btnView.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnView.setFocusPainted(false);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(450, 20, 100, 30);
        btnLogout.setBackground(new Color(220, 20, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogout.setFocusPainted(false);

        // Top 5 users
        JLabel lblTop = new JLabel("Top 5 Users:");
        lblTop.setBounds(30, 220, 200, 25);
        lblTop.setFont(new Font("Segoe UI", Font.BOLD, 16));

        txtTopUsers = new JTextArea();
        txtTopUsers.setBounds(30, 250, 520, 180);
        txtTopUsers.setEditable(false);
        txtTopUsers.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtTopUsers.setBackground(new Color(230, 230, 230));

        populateTopUsers();

        // Hover effect
        addHoverEffect(btnStart, new Color(34, 139, 34));
        addHoverEffect(btnView, new Color(0, 104, 204));
        addHoverEffect(btnLogout, new Color(178, 34, 34));

        p.add(lblLevel);
        p.add(lblScore);
        p.add(lblHints);
        p.add(btnStart);
        p.add(btnView);
        p.add(btnLogout);
        p.add(lblTop);
        p.add(txtTopUsers);
        add(p);

        // Start quiz
        btnStart.addActionListener(e -> {
            List<Question> qs = QuestionDAO.getQuestionsByLevel(user.getCurrentLevel());
            if (qs.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No questions found for this level. Contact admin.");
                return;
            }
            ModernQuizPanel mq = new ModernQuizPanel(user, qs);
            mq.setVisible(true);
            dispose();
        });

        // View progress (placeholder)
        btnView.addActionListener(e -> JOptionPane.showMessageDialog(this, "Progress view coming soon."));

        // Logout
        btnLogout.addActionListener(e -> {
            UserDAO.updateProgress(user); // save progress
            LoginFrame lf = new LoginFrame();
            lf.setVisible(true);
            dispose();
        });
    }

    private void populateTopUsers() {
        List<User> top = UserDAO.getTopUsers(5);
        StringBuilder sb = new StringBuilder();
        int rank = 1;
        for (User u : top) {
            String line = rank + ". " + u.getUsername() + " - " + u.getScore();
            if (u.getUsername().equals(user.getUsername())) {
                line += " ← You";  // highlight current user
            }
            sb.append(line).append("\n");
            rank++;
        }
        txtTopUsers.setText(sb.toString());
    }

    private void addHoverEffect(JButton btn, Color hoverColor) {
        Color original = btn.getBackground();
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(original);
            }
        });
    }
}
