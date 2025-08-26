package com.taskmanager.service;

public class TaskNotFoundException extends Exception {
  public TaskNotFoundException(String message) {
    super(message);
  }

  public TaskNotFoundException(int taskId) {
    super("Task with ID " + taskId + " not found");
  }
}
