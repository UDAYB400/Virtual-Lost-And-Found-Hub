package com.project.lostandfound;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Use SwingUtilities.invokeLater to ensure thread safety for the GUI
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create and show the login frame
                new LoginFrame();
            }
        });
    }
}