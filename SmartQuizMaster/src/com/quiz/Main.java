package com.quiz;

import com.quiz.db.DBInit;
import com.quiz.ui.LoginFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Initialize database
        DBInit.init();

        // Open login frame
        SwingUtilities.invokeLater(() -> {
            LoginFrame lf = new LoginFrame();
            lf.setVisible(true);
        });
    }
}
