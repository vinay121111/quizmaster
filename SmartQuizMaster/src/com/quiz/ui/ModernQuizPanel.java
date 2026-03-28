package com.quiz.ui;

import com.quiz.dao.QuestionDAO;
import com.quiz.dao.UserDAO;
import com.quiz.model.Question;
import com.quiz.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class ModernQuizPanel extends JFrame {

    private User user;
    private List<Question> questions;
    private int idx = 0;
    private int scoreThisLevel = 0;

    private JLabel lblQuestion;
    private JButton[] options;
    private JButton btnHint, btnNext;
    private JProgressBar progressBar;

    public ModernQuizPanel(User user, List<Question> questions) {
        this.user = user;
        this.questions = questions;

        setTitle("Java Quiz Master - Level " + user.getCurrentLevel());
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        initUI();
        loadQuestion();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Top Panel - Title
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 144, 255));
        JLabel title = new JLabel("Java Quiz Master");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel - Question + Options
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(6, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        lblQuestion = new JLabel();
        lblQuestion.setFont(new Font("Arial", Font.PLAIN, 20));
        centerPanel.add(lblQuestion);

        options = new JButton[4];
        for (int i = 0; i < 4; i++) {
            options[i] = new JButton();
            options[i].setFocusPainted(false);
            options[i].setBackground(new Color(230, 230, 250));
            options[i].setFont(new Font("Arial", Font.PLAIN, 18));

            int finalI = i;
            options[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    options[finalI].setBackground(new Color(173, 216, 230));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    options[finalI].setBackground(new Color(230, 230, 250));
                }
            });

            options[i].addActionListener((ActionEvent e) -> {
                checkAnswer(options[finalI]);
            });

            centerPanel.add(options[i]);
        }

        add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel - Hint, Next, Progress
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        btnHint = new JButton("Hint");
        btnHint.setFont(new Font("Arial", Font.BOLD, 16));
        btnHint.setBackground(new Color(255, 165, 0));
        btnHint.setForeground(Color.WHITE);
        btnHint.addActionListener(e -> showHint());
        bottomPanel.add(btnHint);

        btnNext = new JButton("Next");
        btnNext.setFont(new Font("Arial", Font.BOLD, 16));
        btnNext.setBackground(new Color(50, 205, 50));
        btnNext.setForeground(Color.WHITE);
        btnNext.setEnabled(false);
        btnNext.addActionListener(e -> nextQuestion());
        bottomPanel.add(btnNext);

        progressBar = new JProgressBar(0, questions.size());
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        bottomPanel.add(progressBar);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadQuestion() {
        Question q = questions.get(idx);
        lblQuestion.setText("<html>Q" + (idx + 1) + ": " + q.getQuestionText() + "</html>");
        options[0].setText("A. " + q.getOptionA());
        options[1].setText("B. " + q.getOptionB());
        options[2].setText("C. " + q.getOptionC());
        options[3].setText("D. " + q.getOptionD());
        btnNext.setEnabled(false);
    }

    private void checkAnswer(JButton selected) {
        Question q = questions.get(idx);
        String selectedOpt = selected.getText().substring(0, 1); // "A"/"B"/"C"/"D"
        if (selectedOpt.equalsIgnoreCase(q.getCorrectOption())) {
            selected.setBackground(new Color(50, 205, 50)); // green
            scoreThisLevel += 10;
        } else {
            selected.setBackground(Color.RED);
            // highlight correct
            for (JButton btn : options) {
                if (btn.getText().startsWith(q.getCorrectOption())) {
                    btn.setBackground(new Color(50, 205, 50));
                }
            }
        }
        btnNext.setEnabled(true);
        user.setHintsUsed(user.getHintsUsed()); // optional save hint usage
    }

    private void showHint() {
        Question q = questions.get(idx);
        if (q.getHint() != null && !q.getHint().isEmpty()) {
            JOptionPane.showMessageDialog(this, q.getHint());
            user.setHintsUsed(user.getHintsUsed() + 1);
        } else {
            JOptionPane.showMessageDialog(this, "No hint available for this question");
        }
    }

    private void nextQuestion() {
        idx++;
        progressBar.setValue(idx);
        if (idx >= questions.size()) {
            user.setScore(user.getScore() + scoreThisLevel);
            user.setCurrentLevel(user.getCurrentLevel() + 1);
            UserDAO.updateProgress(user);
            JOptionPane.showMessageDialog(this, "Level Completed! Score earned: " + scoreThisLevel);
            UserDashboard ud = new UserDashboard(user);
            ud.setVisible(true);
            dispose();
        } else {
            loadQuestion();
        }
    }
}
