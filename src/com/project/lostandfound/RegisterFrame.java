package com.project.lostandfound;

import javax.swing.*;

public class RegisterFrame extends JFrame {

    // Declare GUI Components
    private JLabel userLabel, passwordLabel, emailLabel;
    private JTextField userTextField, emailTextField;
    private JPasswordField passwordField;
    private JButton registerButton, backToLoginButton;

    public RegisterFrame() {
        // Frame setup
        setTitle("Register - Virtual Lost & Found Hub");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(null); // We'll manually place components

        // Initialize components
        userLabel = new JLabel("Username:");
        emailLabel = new JLabel("Email:");
        passwordLabel = new JLabel("Password:");
        userTextField = new JTextField();
        emailTextField = new JTextField();
        passwordField = new JPasswordField();
        registerButton = new JButton("Register");
        backToLoginButton = new JButton("Back to Login");

        // Set positions and sizes
        userLabel.setBounds(50, 50, 80, 25);
        userTextField.setBounds(140, 50, 165, 25);
        emailLabel.setBounds(50, 90, 80, 25);
        emailTextField.setBounds(140, 90, 165, 25);
        passwordLabel.setBounds(50, 130, 80, 25);
        passwordField.setBounds(140, 130, 165, 25);
        registerButton.setBounds(50, 180, 120, 30);
        backToLoginButton.setBounds(185, 180, 120, 30);

        // Add components to the frame
        add(userLabel);
        add(userTextField);
        add(emailLabel);
        add(emailTextField);
        add(passwordLabel);
        add(passwordField);
        add(registerButton);
        add(backToLoginButton);

        // --- Action Listeners ---

        // Add ActionListener for the back to login button
        backToLoginButton.addActionListener(e -> {
            this.dispose();
            new LoginFrame();
        });

        // Add ActionListener for the register button
        registerButton.addActionListener(e -> {
            // 1. Get the data from the text fields
            String username = userTextField.getText();
            String email = emailTextField.getText();
            // JPasswordField returns a char array, so we convert it to a String
            String password = new String(passwordField.getPassword());

            // 2. Basic validation
            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Stop the method if validation fails
            }

            // 3. Create a User object and a UserDAO instance
            User user = new User(username, password, email);
            UserDAO userDAO = new UserDAO();

            // 4. Call the addUser method from our DAO
            boolean success = userDAO.addUser(user);

            // 5. Show feedback to the user
            if (success) {
                JOptionPane.showMessageDialog(this, "Registration successful! Please log in.", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose(); // Close the register window
                new LoginFrame(); // Open the login window again
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Username or email might already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Make the frame visible
        setVisible(true);
    }
}