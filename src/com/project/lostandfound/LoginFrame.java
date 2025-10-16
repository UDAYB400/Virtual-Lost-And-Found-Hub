package com.project.lostandfound;

import javax.swing.*;

public class LoginFrame extends JFrame {

    // Declare GUI Components
    private JLabel userLabel, passwordLabel;
    private JTextField userTextField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton; // Button to switch to registration view

    public LoginFrame() {
        // Frame setup
        setTitle("Login - Virtual Lost & Found Hub");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(null); // We'll manually place components

        // Initialize components
        userLabel = new JLabel("Username:");
        passwordLabel = new JLabel("Password:");
        userTextField = new JTextField();
        passwordField = new JPasswordField();
        loginButton = new JButton("Login");
        registerButton = new JButton("Register");

        // Set positions and sizes of components (x, y, width, height)
        userLabel.setBounds(50, 50, 80, 25);
        passwordLabel.setBounds(50, 90, 80, 25);
        userTextField.setBounds(140, 50, 165, 25);
        passwordField.setBounds(140, 90, 165, 25);
        loginButton.setBounds(50, 140, 120, 30);
        registerButton.setBounds(185, 140, 120, 30);

        // Add components to the frame
        add(userLabel);
        add(passwordLabel);
        add(userTextField);
        add(passwordField);
        add(loginButton);
        add(registerButton);

        // --- Action Listeners ---

        // ActionListener for the register button
        registerButton.addActionListener(e -> {
            this.dispose(); 
            new RegisterFrame();
        });

        // ActionListener for the login button
        loginButton.addActionListener(e -> {
            // 1. Get the username and password from the fields
            String username = userTextField.getText();
            String password = new String(passwordField.getPassword());

            // 2. Basic validation
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Use the UserDAO to authenticate the user
            UserDAO userDAO = new UserDAO();
            User user = userDAO.getUserByUsernameAndPassword(username, password);

            // 4. Check if the login was successful
            if (user != null) {
                // Login successful
                JOptionPane.showMessageDialog(this, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose(); // Close the login window

                //Open the main application dashboard
                new MainDashboardFrame(user); // We will create this frame in the next step
                
            } else {
                // Login failed
                JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Make the frame visible
        setVisible(true);
    }
}