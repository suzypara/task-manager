package com.mongodbproject;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TaskManager {
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> tasksCollection;
    
    public TaskManager() {
        // Connect to MongoDB
        mongoClient = MongoClients.create("mongodb://localhost:27017");
        database = mongoClient.getDatabase("taskmanagerdb");
        tasksCollection = database.getCollection("tasks");
    }
    
    // Add a task
    public void addTask(Task task) {
        Document doc = new Document("title", task.getTitle())
                .append("description", task.getDescription())
                .append("dueDate", task.getDueDate())
                .append("status", task.getStatus())
                .append("priority", task.getPriority())
                .append("createdAt", task.getCreatedAt());
        tasksCollection.insertOne(doc);
        System.out.println("✓ Task added: " + task.getTitle());
    }
    
    // View all tasks
    public void viewAllTasks() {
        System.out.println("\n=== ALL TASKS ===");
        int count = 0;
        for (Document doc : tasksCollection.find()) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No tasks found.");
        }
    }
    
    // Update task status
    public void updateTaskStatus(String title, String newStatus) {
        long count = tasksCollection.updateOne(
            Filters.eq("title", title),
            new Document("$set", new Document("status", newStatus))
        ).getModifiedCount();
        
        if (count > 0) {
            System.out.println("✓ Task updated: " + title + " → " + newStatus);
        } else {
            System.out.println("✗ Task not found: " + title);
        }
    }
    
    // Update task priority
    public void updateTaskPriority(String title, String newPriority) {
        long count = tasksCollection.updateOne(
            Filters.eq("title", title),
            new Document("$set", new Document("priority", newPriority))
        ).getModifiedCount();
        
        if (count > 0) {
            System.out.println("✓ Task priority updated: " + title + " → " + newPriority);
        } else {
            System.out.println("✗ Task not found: " + title);
        }
    }
    
    // Delete a task
    public void deleteTask(String title) {
        long count = tasksCollection.deleteOne(Filters.eq("title", title)).getDeletedCount();
        if (count > 0) {
            System.out.println("✓ Task deleted: " + title);
        } else {
            System.out.println("✗ Task not found: " + title);
        }
    }
    
    // View tasks by status
    public void viewTasksByStatus(String status) {
        System.out.println("\n=== TASKS WITH STATUS: " + status + " ===");
        int count = 0;
        for (Document doc : tasksCollection.find(Filters.eq("status", status))) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No tasks with status: " + status);
        }
    }
    
    // View tasks by priority
    public void viewTasksByPriority(String priority) {
        System.out.println("\n=== TASKS WITH PRIORITY: " + priority + " ===");
        int count = 0;
        for (Document doc : tasksCollection.find(Filters.eq("priority", priority))) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No tasks with priority: " + priority);
        }
    }
    
    // Search tasks by title (partial match)
    public void searchTasksByTitle(String keyword) {
        System.out.println("\n=== SEARCH RESULTS FOR: " + keyword + " ===");
        int count = 0;
        for (Document doc : tasksCollection.find(Filters.regex("title", keyword, "i"))) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No tasks found matching: " + keyword);
        }
    }
    
    // View tasks sorted by due date
    public void viewTasksSortedByDueDate() {
        System.out.println("\n=== TASKS SORTED BY DUE DATE ===");
        int count = 0;
        for (Document doc : tasksCollection.find().sort(Sorts.ascending("dueDate"))) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No tasks found.");
        }
    }
    
    // View overdue tasks
    public void viewOverdueTasks() {
        System.out.println("\n=== OVERDUE TASKS ===");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String today = sdf.format(new Date());
        int count = 0;
        
        for (Document doc : tasksCollection.find(Filters.and(
            Filters.lt("dueDate", today),
            Filters.ne("status", "completed")
        ))) {
            printTask(doc);
            count++;
        }
        if (count == 0) {
            System.out.println("No overdue tasks! 🎉");
        }
    }
    
    // Helper method to print a task nicely
    private void printTask(Document doc) {
        System.out.println("------");
        System.out.println("Title: " + doc.getString("title"));
        System.out.println("Description: " + doc.getString("description"));
        System.out.println("Due Date: " + doc.getString("dueDate"));
        System.out.println("Status: " + doc.getString("status"));
        System.out.println("Priority: " + doc.getString("priority"));
        System.out.println("Created: " + doc.getDate("createdAt"));
    }
    
    // Close connection
    public void close() {
        mongoClient.close();
    }
}