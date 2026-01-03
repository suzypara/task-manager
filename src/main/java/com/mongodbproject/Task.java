package com.mongodbproject;

import java.util.Date;

public class Task {
    private String title;
    private String description;
    private String dueDate;
    private String status; // "pending", "in-progress", "completed"
    private String priority; // "high", "medium", "low"
    private Date createdAt;
    
    public Task(String title, String description, String dueDate, String priority) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = "pending";
        this.createdAt = new Date();
    }
    
    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    
    public Date getCreatedAt() { return createdAt; }
}