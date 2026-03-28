package com.quiz.ui;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

import javax.swing.*;

public class EditQuestionFrame extends JFrame {

    private JTextField txtLevel, txtQ, txtA, txtB, txtC, txtD, txtCorrect, txtHint;
    private Question question;

    public EditQuestionFrame(Question q) {
        this.question = q;
        setTitle("Edit Question - ID: " + q.getQuestionId());
        setSize(700,520);
        setLocationRelativeTo(null);
        initUI();
        loadData();
    }

    private void initUI() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JLabel l1 = new JLabel("Level (0-40):"); l1.setBounds(20,20,120,25);
        txtLevel = new JTextField(); txtLevel.setBounds(150,20,80,25);

        JLabel lq = new JLabel("Question:"); lq.setBounds(20,60,120,25);
        txtQ = new JTextField(); txtQ.setBounds(150,60,500,25);

        JLabel la = new JLabel("Option A:"); la.setBounds(20,100,120,25);
        txtA = new JTextField(); txtA.setBounds(150,100,500,25);

        JLabel lb = new JLabel("Option B:"); lb.setBounds(20,140,120,25);
        txtB = new JTextField(); txtB.setBounds(150,140,500,25);

        JLabel lc = new JLabel("Option C:"); lc.setBounds(20,180,120,25);
        txtC = new JTextField(); txtC.setBounds(150,180,500,25);

        JLabel ld = new JLabel("Option D:"); ld.setBounds(20,220,120,25);
        txtD = new JTextField(); txtD.setBounds(150,220,500,25);

        JLabel lcor = new JLabel("Correct (A/B/C/D):"); lcor.setBounds(20,260,120,25);
        txtCorrect = new JTextField(); txtCorrect.setBounds(150,260,80,25);

        JLabel lhint = new JLabel("Hint:"); lhint.setBounds(20,300,120,25);
        txtHint = new JTextField(); txtHint.setBounds(150,300,500,25);

        JButton btn = new JButton("Update"); btn.setBounds(150,350,120,30);
        p.add(l1); p.add(txtLevel); p.add(lq); p.add(txtQ); p.add(la); p.add(txtA);
        p.add(lb); p.add(txtB); p.add(lc); p.add(txtC); p.add(ld); p.add(txtD);
        p.add(lcor); p.add(txtCorrect); p.add(lhint); p.add(txtHint);
        p.add(btn);

        add(p);

        btn.addActionListener(e -> {
            try {
                int lvl = Integer.parseInt(txtLevel.getText().trim());
                question.setLevel(lvl);
                question.setQuestionText(txtQ.getText().trim());
                question.setOptionA(txtA.getText().trim());
                question.setOptionB(txtB.getText().trim());
                question.setOptionC(txtC.getText().trim());
                question.setOptionD(txtD.getText().trim());
                question.setCorrectOption(txtCorrect.getText().trim().toUpperCase());
                question.setHint(txtHint.getText().trim());

                boolean ok = QuestionDAO.updateQuestion(question);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Question updated.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update question.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Level must be an integer");
            }
        });
    }

    private void loadData() {
        txtLevel.setText(String.valueOf(question.getLevel()));
        txtQ.setText(question.getQuestionText());
        txtA.setText(question.getOptionA());
        txtB.setText(question.getOptionB());
        txtC.setText(question.getOptionC());
        txtD.setText(question.getOptionD());
        txtCorrect.setText(question.getCorrectOption());
        txtHint.setText(question.getHint());
    }
}
