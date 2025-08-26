package com.taskmanager.model;

import java.time.LocalDateTime;

public class Task {
  private int id;
  private String title;
  private String description;
  private Priority priority;
  private boolean completed;
  private LocalDateTime createdAt;
  private LocalDateTime completedAt;

  // Constructors, getters, setters
  public Task() {
    this.createdAt = LocalDateTime.now();
  }

  public Task(int id, String title, String description, Priority priority) {
    this();
    this.id = id;
    this.title = title;
    this.description = description;
    this.priority = priority;
  }

  // All getters and setters...
  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Priority getPriority() {
    return priority;
  }

  public void setPriority(Priority priority) {
    this.priority = priority;
  }

  public boolean isCompleted() {
    return completed;
  }

  public void setCompleted(boolean completed) {
    this.completed = completed;
    if (completed) {
      this.completedAt = LocalDateTime.now();
    }
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public LocalDateTime getCompletedAt() {
    return completedAt;
  }

  @Override
  public String toString() {
    return String.format("Task{id=%d, title='%s', priority=%s, completed=%s}",
        id, title, priority, completed);
  }
}
