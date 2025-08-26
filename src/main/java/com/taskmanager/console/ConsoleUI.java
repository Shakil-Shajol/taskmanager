package com.taskmanager.console;

import java.util.List;
import java.util.Scanner;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import com.taskmanager.service.TaskNotFoundException;
import com.taskmanager.service.TaskService;

public class ConsoleUI {
  private TaskService taskService;
  private Scanner scanner;

  public ConsoleUI() {
    this.taskService = new TaskService();
    this.scanner = new Scanner(System.in);
  }

  public void start() {
    System.out.println("=== Task Management System ===");

    while (true) {
      showMenu();
      int choice = getIntInput("Enter your choice: ");

      switch (choice) {
        case 1 -> listAllTasks();
        case 2 -> createTask();
        case 3 -> viewTask();
        case 4 -> updateTask();
        case 5 -> completeTask();
        case 6 -> deleteTask();
        case 7 -> listTasksByPriority();
        case 0 -> {
          System.out.println("Goodbye!");
          return;
        }
        default -> System.out.println("Invalid choice!");
      }
    }
  }

  private void showMenu() {
    System.out.println("\n--- MENU ---");
    System.out.println("1. List all tasks");
    System.out.println("2. Create new task");
    System.out.println("3. View task details");
    System.out.println("4. Update task");
    System.out.println("5. Complete task");
    System.out.println("6. Delete task");
    System.out.println("7. List tasks by priority");
    System.out.println("0. Exit");
  }

  private void listAllTasks() {
    List<Task> tasks = taskService.getAllTasks();
    if (tasks.isEmpty()) {
      System.out.println("No tasks found.");
      return;
    }

    System.out.println("\n--- ALL TASKS ---");
    tasks.forEach(System.out::println);
  }

  private void createTask() {
    try {
      System.out.println("\n--- CREATE NEW TASK ---");
      String title = getStringInput("Enter title: ");
      String description = getStringInput("Enter description: ");
      Priority priority = getPriorityInput();

      Task task = taskService.createTask(title, description, priority);
      System.out.println("Task created successfully: " + task);
    } catch (Exception e) {
      System.out.println("Error creating task: " + e.getMessage());
    }
  }

  private void viewTask() {
    try {
      int id = getIntInput("Enter task ID: ");
      Task task = taskService.getTaskById(id);
      System.out.println("\n--- TASK DETAILS ---");
      System.out.println(task);
    } catch (TaskNotFoundException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }

  // Implement other methods similarly...
  private void updateTask() {
    try {
      int id = getIntInput("Enter task ID to update: ");
      taskService.getTaskById(id); // Check if exists

      String title = getStringInput("Enter new title: ");
      String description = getStringInput("Enter new description: ");
      Priority priority = getPriorityInput();

      Task task = taskService.updateTask(id, title, description, priority);
      System.out.println("Task updated successfully: " + task);
    } catch (TaskNotFoundException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }

  private void completeTask() {
    try {
      int id = getIntInput("Enter task ID to complete: ");
      Task task = taskService.completeTask(id);
      System.out.println("Task completed: " + task);
    } catch (TaskNotFoundException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }

  private void deleteTask() {
    try {
      int id = getIntInput("Enter task ID to delete: ");
      boolean deleted = taskService.deleteTask(id);
      if (deleted) {
        System.out.println("Task deleted successfully.");
      }
    } catch (TaskNotFoundException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }

  private void listTasksByPriority() {
    Priority priority = getPriorityInput();
    List<Task> tasks = taskService.getTasksByPriority(priority);

    System.out.println("\n--- TASKS WITH PRIORITY: " + priority + " ---");
    if (tasks.isEmpty()) {
      System.out.println("No tasks found with this priority.");
    } else {
      tasks.forEach(System.out::println);
    }
  }

  // Helper methods
  private String getStringInput(String prompt) {
    System.out.print(prompt);
    return scanner.nextLine().trim();
  }

  private int getIntInput(String prompt) {
    while (true) {
      try {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
      } catch (NumberFormatException e) {
        System.out.println("Please enter a valid number.");
      }
    }
  }

  private Priority getPriorityInput() {
    while (true) {
      System.out.println("Enter priority (LOW/MEDIUM/HIGH/CRITICAL): ");
      String input = scanner.nextLine().trim().toUpperCase();
      try {
        return Priority.valueOf(input);
      } catch (IllegalArgumentException e) {
        System.out.println("Invalid priority. Please try again.");
      }
    }
  }
}
