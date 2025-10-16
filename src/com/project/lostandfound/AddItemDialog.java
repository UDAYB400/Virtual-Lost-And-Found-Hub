package com.project.lostandfound;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class AddItemDialog extends JDialog {

    private JTextField nameField, locationField, dateField;
    private JTextArea descriptionArea;
    private JButton submitButton, cancelButton;
    private ItemDAO itemDAO;
    private User currentUser;
    private String itemCategory;

    public AddItemDialog(Frame owner, String category, User user) {
        super(owner, "Report " + category + " Item", true); // true for modal
        this.currentUser = user;
        this.itemCategory = category;
        this.itemDAO = new ItemDAO();

        setSize(450, 400);
        setLocationRelativeTo(owner);
        setLayout(null);

        // Initialize components
        JLabel nameLabel = new JLabel("Item Name:");
        nameField = new JTextField();
        JLabel descLabel = new JLabel("Description:");
        descriptionArea = new JTextArea();
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        JLabel locLabel = new JLabel("Location:");
        locationField = new JTextField();
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateField = new JTextField();
        submitButton = new JButton("Submit");
        cancelButton = new JButton("Cancel");

        // Set positions and sizes
        nameLabel.setBounds(30, 30, 120, 25);
        nameField.setBounds(160, 30, 240, 25);
        descLabel.setBounds(30, 70, 120, 25);
        descScrollPane.setBounds(160, 70, 240, 100);
        locLabel.setBounds(30, 185, 120, 25);
        locationField.setBounds(160, 185, 240, 25);
        dateLabel.setBounds(30, 225, 120, 25);
        dateField.setBounds(160, 225, 240, 25);
        submitButton.setBounds(160, 280, 100, 30);
        cancelButton.setBounds(270, 280, 100, 30);

        // Add components
        add(nameLabel);
        add(nameField);
        add(descLabel);
        add(descScrollPane);
        add(locLabel);
        add(locationField);
        add(dateLabel);
        add(dateField);
        add(submitButton);
        add(cancelButton);

        // --- Action Listeners ---
        cancelButton.addActionListener(e -> dispose()); // Just close the dialog

        submitButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                String description = descriptionArea.getText();
                String location = locationField.getText();
                String dateStr = dateField.getText();

                if (name.isEmpty() || location.isEmpty() || dateStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Date date = Date.valueOf(dateStr); // Converts "YYYY-MM-DD" string to sql.Date

                Item item = new Item(currentUser.getId(), name, description, itemCategory, location, date);
                boolean success = itemDAO.addItem(item);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Item reported successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose(); // Close the dialog on success
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to report item.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}