package com.project.lostandfound;

import java.sql.Date;

public class Item {
    private int id;
    private int userId;
    private String itemName;
    private String description;
    private String category; // "Lost" or "Found"
    private String location;
    private Date itemDate;
    private String status; // "Open" or "Claimed"

    public Item(int userId, String itemName, String description, String category, String location, Date itemDate) {
        this.userId = userId;
        this.itemName = itemName;
        this.description = description;
        this.category = category;
        this.location = location;
        this.itemDate = itemDate;
        this.status = "Open"; // Default status
    }

    // Getters and Setters for all fields
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Date getItemDate() { return itemDate; }
    public void setItemDate(Date itemDate) { this.itemDate = itemDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}