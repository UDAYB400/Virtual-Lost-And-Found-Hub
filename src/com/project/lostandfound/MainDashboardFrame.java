package com.project.lostandfound;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainDashboardFrame extends JFrame {

    private User currentUser;
    private ItemDAO itemDAO;

    private JTable itemsTable;
    private DefaultTableModel tableModel;

    public MainDashboardFrame(User user) {
        this.currentUser = user;
        this.itemDAO = new ItemDAO();

        // Frame setup
        setTitle("Virtual Lost & Found Hub - Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Welcome Message
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(welcomeLabel, BorderLayout.NORTH);

        // Table of Items
        String[] columnNames = {"ID", "Item Name", "Category", "Date", "Location"};
        tableModel = new DefaultTableModel(columnNames, 0);
        itemsTable = new JTable(tableModel);
        
        loadTableData();

        JScrollPane scrollPane = new JScrollPane(itemsTable);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        JButton reportLostButton = new JButton("Report a Lost Item");
        JButton reportFoundButton = new JButton("Report a Found Item");
        JButton markAsClaimedButton = new JButton("Mark as Claimed");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(reportLostButton);
        buttonPanel.add(reportFoundButton);
        buttonPanel.add(markAsClaimedButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);
        
        // --- Action Listeners for Buttons ---
        
        reportLostButton.addActionListener(e -> {
            AddItemDialog dialog = new AddItemDialog(this, "Lost", currentUser);
            dialog.setVisible(true);
            loadTableData();
        });
        
        reportFoundButton.addActionListener(e -> {
            AddItemDialog dialog = new AddItemDialog(this, "Found", currentUser);
            dialog.setVisible(true);
            loadTableData();
        });

        markAsClaimedButton.addActionListener(e -> {
            int selectedRow = itemsTable.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select an item from the table first.", "No Item Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int itemId = (int) tableModel.getValueAt(selectedRow, 0);

            boolean success = itemDAO.updateItemStatus(itemId, "Claimed");

            if (success) {
                JOptionPane.showMessageDialog(this, "Item marked as claimed!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update item status.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
        
        setVisible(true);
    }

    private void loadTableData() {
        // Clear existing data
        tableModel.setRowCount(0);

        List<Item> items = itemDAO.getAllItems();
        for (Item item : items) {
            Object[] row = new Object[]{
                item.getId(),
                item.getItemName(),
                item.getCategory(),
                item.getItemDate(),
                item.getLocation()
            };
            tableModel.addRow(row);
        }
    }
}