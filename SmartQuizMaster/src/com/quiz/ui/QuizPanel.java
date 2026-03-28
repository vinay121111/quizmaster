package com.quiz.ui;

import com.quiz.dao.UserDAO;
import com.quiz.model.Question;
import com.quiz.model.User;

import javax.swing.*;
import java.util.List;

public class QuizPanel extends JFrame {
    private User user;
    private List<Question> questions;
    private int idx = 0;
    private int scoreThisLevel = 0;

    private JLabel lblQ;
    private JRadioButton a,b,c,d;
    private JButton btnHint, btnNext;
    private ButtonGroup bg;

    public QuizPanel(User user, List<Question> questions) {
        this.user = user;
        this.questions = questions;
        setTitle("Quiz - Level " + user.getCurrentLevel());
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        loadQuestion();
    }

    private void initUI() {
        JPanel p = new JPanel(); p.setLayout(null);

        lblQ = new JLabel(); lblQ.setBounds(20,20,540,60);
        a = new JRadioButton(); a.setBounds(20,100,540,25);
        b = new JRadioButton(); b.setBounds(20,135,540,25);
        c = new JRadioButton(); c.setBounds(20,170,540,25);
        d = new JRadioButton(); d.setBounds(20,205,540,25);

        bg = new ButtonGroup(); bg.add(a); bg.add(b); bg.add(c); bg.add(d);

        btnHint = new JButton("Hint"); btnHint.setBounds(20,250,100,30);
        btnNext = new JButton("Submit"); btnNext.setBounds(140,250,100,30);

        p.add(lblQ); p.add(a); p.add(b); p.add(c); p.add(d); p.add(btnHint); p.add(btnNext);
        add(p);

        // Hint button
        btnHint.addActionListener(e -> {
            Question q = questions.get(idx);
            if (q.getHint() != null && !q.getHint().isEmpty()) {
                JOptionPane.showMessageDialog(this, q.getHint());
                user.setHintsUsed(user.getHintsUsed() + 1);
            } else {
                JOptionPane.showMessageDialog(this, "No hint available for this question");
            }
        });

        // Submit/Next button
        btnNext.addActionListener(e -> {
            String selected = null;
            if (a.isSelected()) selected = "A";
            else if (b.isSelected()) selected = "B";
            else if (c.isSelected()) selected = "C";
            else if (d.isSelected()) selected = "D";

            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Select an option first");
                return;
            }

            Question q = questions.get(idx);
            if (selected.equalsIgnoreCase(q.getCorrectOption())) {
                scoreThisLevel += 10;
                JOptionPane.showMessageDialog(this, "Correct!");
            } else {
                JOptionPane.showMessageDialog(this, "Wrong! Correct: " + q.getCorrectOption());
            }

            idx++;
            bg.clearSelection();

            if (idx >= questions.size()) {
                user.setScore(user.getScore() + scoreThisLevel);
                user.setCurrentLevel(user.getCurrentLevel() + 1);
                UserDAO.updateProgress(user);

                JOptionPane.showMessageDialog(this, "Level completed! Score earned: " + scoreThisLevel);
                UserDashboard ud = new UserDashboard(user);
                ud.setVisible(true);
                dispose();
            } else {
                loadQuestion();
            }
        });
    }

    private void loadQuestion() {
        Question q = questions.get(idx);
        lblQ.setText("Q" + (idx+1) + ": " + q.getQuestionText());
        a.setText("A. " + q.getOptionA());
        b.setText("B. " + q.getOptionB());
        c.setText("C. " + q.getOptionC());
        d.setText("D. " + q.getOptionD());
    }
}
