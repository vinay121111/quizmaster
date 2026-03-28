package com.quiz.ui;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

import javax.swing.*;

public class AddQuestionFrame extends JFrame {

    private JTextField txtLevel, txtQ, txtA, txtB, txtC, txtD, txtCorrect, txtHint;

    public AddQuestionFrame() {
        setTitle("Add Question");
        setSize(600,500);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel(); p.setLayout(null);

        JLabel l1 = new JLabel("Level (0-40):"); l1.setBounds(20,20,120,25);
        txtLevel = new JTextField(); txtLevel.setBounds(150,20,80,25);

        JLabel lq = new JLabel("Question:"); lq.setBounds(20,60,120,25);
        txtQ = new JTextField(); txtQ.setBounds(150,60,380,25);

        JLabel la = new JLabel("Option A:"); la.setBounds(20,100,120,25);
        txtA = new JTextField(); txtA.setBounds(150,100,380,25);

        JLabel lb = new JLabel("Option B:"); lb.setBounds(20,140,120,25);
        txtB = new JTextField(); txtB.setBounds(150,140,380,25);

        JLabel lc = new JLabel("Option C:"); lc.setBounds(20,180,120,25);
        txtC = new JTextField(); txtC.setBounds(150,180,380,25);

        JLabel ld = new JLabel("Option D:"); ld.setBounds(20,220,120,25);
        txtD = new JTextField(); txtD.setBounds(150,220,380,25);

        JLabel lcor = new JLabel("Correct (A/B/C/D):"); lcor.setBounds(20,260,120,25);
        txtCorrect = new JTextField(); txtCorrect.setBounds(150,260,80,25);

        JLabel lhint = new JLabel("Hint:"); lhint.setBounds(20,300,120,25);
        txtHint = new JTextField(); txtHint.setBounds(150,300,380,25);

        JButton btn = new JButton("Add"); btn.setBounds(150,350,100,30);

        p.add(l1); p.add(txtLevel); p.add(lq); p.add(txtQ); p.add(la); p.add(txtA);
        p.add(lb); p.add(txtB); p.add(lc); p.add(txtC); p.add(ld); p.add(txtD);
        p.add(lcor); p.add(txtCorrect); p.add(lhint); p.add(txtHint);
        p.add(btn);

        add(p);

        // Add question action
        btn.addActionListener(e -> {
            try {
                int lvl = Integer.parseInt(txtLevel.getText().trim());
                Question q = new Question();
                q.setLevel(lvl);
                q.setQuestionText(txtQ.getText().trim());
                q.setOptionA(txtA.getText().trim());
                q.setOptionB(txtB.getText().trim());
                q.setOptionC(txtC.getText().trim());
                q.setOptionD(txtD.getText().trim());
                q.setCorrectOption(txtCorrect.getText().trim().toUpperCase());
                q.setHint(txtHint.getText().trim());

                boolean ok = QuestionDAO.addQuestion(q);
                if (ok) JOptionPane.showMessageDialog(this, "Question added");
                else JOptionPane.showMessageDialog(this, "Failed to add question");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Level must be an integer");
            }
        });
    }
}
