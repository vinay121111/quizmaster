package com.quiz.ui;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

public class AdminDashboard extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JScrollPane scrollPane;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        JPanel p = new JPanel();
        p.setLayout(null);

        JButton btnAddQ = new JButton("Add Question");
        btnAddQ.setBounds(30, 40, 160, 30);
        JButton btnViewAll = new JButton("View Questions");
        btnViewAll.setBounds(210, 40, 160, 30);
        JButton btnEdit = new JButton("Edit Selected");
        btnEdit.setBounds(390, 40, 140, 30);
        JButton btnDelete = new JButton("Delete Selected");
        btnDelete.setBounds(550, 40, 140, 30);
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(760, 10, 100, 25);

        p.add(btnAddQ);
        p.add(btnViewAll);
        p.add(btnEdit);
        p.add(btnDelete);
        p.add(btnLogout);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 100, 840, 430);
        p.add(scrollPane);

        add(p);

        // Add Question
        btnAddQ.addActionListener(e -> new AddQuestionFrame().setVisible(true));

        // View all questions
        btnViewAll.addActionListener(e -> showAllQuestions());

        // Edit selected
        btnEdit.addActionListener(e -> {
            if (table == null || table.getSelectedRow() == -1) {
                JOptionPane.showMessageDialog(this, "Please select a question first.");
                return;
            }
            int qid = Integer.parseInt(model.getValueAt(table.getSelectedRow(), 0).toString());
            Question q = QuestionDAO.getQuestionById(qid);
            if (q == null) {
                JOptionPane.showMessageDialog(this, "Failed to load the selected question.");
                return;
            }
            EditQuestionFrame ef = new EditQuestionFrame(q);
            ef.setVisible(true);
            ef.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    showAllQuestions(); // refresh after editing
                }
            });
        });

        // Delete selected
        btnDelete.addActionListener(e -> {
            if (table == null || table.getSelectedRow() == -1) {
                JOptionPane.showMessageDialog(this, "Please select a question first.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this question?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            int qid = Integer.parseInt(model.getValueAt(table.getSelectedRow(), 0).toString());
            boolean ok = QuestionDAO.deleteQuestion(qid);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Question deleted successfully.");
                showAllQuestions();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete question.");
            }
        });

        // Logout
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void showAllQuestions() {
        List<Question> questions = QuestionDAO.getAllQuestions();

        String[] columns = {"ID", "Level", "Question", "Option A", "Option B", "Option C", "Option D", "Answer", "Hint"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        for (Question q : questions) {
            Object[] row = {q.getQuestionId(), q.getLevel(), q.getQuestionText(),
                    q.getOptionA(), q.getOptionB(), q.getOptionC(), q.getOptionD(),
                    q.getCorrectOption(), q.getHint()};
            model.addRow(row);
        }

        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Double-click to edit
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int qid = Integer.parseInt(model.getValueAt(table.getSelectedRow(), 0).toString());
                    Question q = QuestionDAO.getQuestionById(qid);
                    if (q != null) {
                        EditQuestionFrame ef = new EditQuestionFrame(q);
                        ef.setVisible(true);
                        ef.addWindowListener(new WindowAdapter() {
                            @Override
                            public void windowClosed(WindowEvent e) {
                                showAllQuestions();
                            }
                        });
                    }
                }
            }
        });

        scrollPane.setViewportView(table);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}
