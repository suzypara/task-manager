package com.mongodbproject;

import java.util.Scanner;

public class TaskManagerApp {
    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        System.out.println("====================================");
        System.out.println("   WELCOME TO TASK MANAGER");
        System.out.println("====================================\n");
        
        while (running) {
            showMenu();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    addTask(scanner, tm);
                    break;
                case 2:
                    tm.viewAllTasks();
                    break;
                case 3:
                    updateTaskStatus(scanner, tm);
                    break;
                case 4:
                    updateTaskPriority(scanner, tm);
                    break;
                case 5:
                    deleteTask(scanner, tm);
                    break;
                case 6:
                    viewByStatus(scanner, tm);
                    break;
                case 7:
                    viewByPriority(scanner, tm);
                    break;
                case 8:
                    searchTasks(scanner, tm);
                    break;
                case 9:
                    tm.viewTasksSortedByDueDate();
                    break;
                case 10:
                    tm.viewOverdueTasks();
                    break;
                case 0:
                    running = false;
                    tm.close();
                    System.out.println("\n✓ Thank you for using Task Manager! Goodbye!");
                    break;
                default:
                    System.out.println("✗ Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void showMenu() {
        System.out.println("\n====================================");
        System.out.println("           MAIN MENU");
        System.out.println("====================================");
        System.out.println("1.  Add a new task");
        System.out.println("2.  View all tasks");
        System.out.println("3.  Update task status");
        System.out.println("4.  Update task priority");
        System.out.println("5.  Delete a task");
        System.out.println("6.  View tasks by status");
        System.out.println("7.  View tasks by priority");
        System.out.println("8.  Search tasks by title");
        System.out.println("9.  View tasks sorted by due date");
        System.out.println("10. View overdue tasks");
        System.out.println("0.  Exit");
        System.out.println("====================================");
    }
    
    private static void addTask(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter task title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter due date (YYYY-MM-DD): ");
        String dueDate = scanner.nextLine();
        
        System.out.print("Enter priority (high/medium/low): ");
        String priority = scanner.nextLine();
        
        Task task = new Task(title, description, dueDate, priority);
        tm.addTask(task);
    }
    
    private static void updateTaskStatus(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter task title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter new status (pending/in-progress/completed): ");
        String status = scanner.nextLine();
        
        tm.updateTaskStatus(title, status);
    }
    
    private static void updateTaskPriority(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter task title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter new priority (high/medium/low): ");
        String priority = scanner.nextLine();
        
        tm.updateTaskPriority(title, priority);
    }
    
    private static void deleteTask(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter task title to delete: ");
        String title = scanner.nextLine();
        
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            tm.deleteTask(title);
        } else {
            System.out.println("✗ Delete cancelled.");
        }
    }
    
    private static void viewByStatus(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter status (pending/in-progress/completed): ");
        String status = scanner.nextLine();
        tm.viewTasksByStatus(status);
    }
    
    private static void viewByPriority(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter priority (high/medium/low): ");
        String priority = scanner.nextLine();
        tm.viewTasksByPriority(priority);
    }
    
    private static void searchTasks(Scanner scanner, TaskManager tm) {
        System.out.print("\nEnter search keyword: ");
        String keyword = scanner.nextLine();
        tm.searchTasksByTitle(keyword);
    }
}