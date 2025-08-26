package com.taskmanager.repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import com.taskmanager.model.Task;
import com.taskmanager.util.JsonUtil;

public class TaskRepository {
  private static final String DATA_FILE = "data/tasks.json";
  private List<Task> tasks;
  private AtomicInteger idGenerator;

  public TaskRepository() {
    loadTasks();
    initializeIdGenerator();
  }

  private void loadTasks() {
    try {
      tasks = JsonUtil.readTasksFromFile(DATA_FILE);
    } catch (IOException e) {
      System.out.println("Could not load tasks file, starting fresh: " + e.getMessage());
      tasks = new ArrayList<>();
    }
  }

  private void initializeIdGenerator() {
    int maxId = tasks.stream()
        .mapToInt(Task::getId)
        .max()
        .orElse(0);
    idGenerator = new AtomicInteger(maxId);
  }

  public List<Task> findAll() {
    return new ArrayList<>(tasks);
  }

  public Optional<Task> findById(int id) {
    return tasks.stream()
        .filter(task -> task.getId() == id)
        .findFirst();
  }

  public Task save(Task task) {
    if (task.getId() == 0) {
      // New task
      task.setId(idGenerator.incrementAndGet());
      tasks.add(task);
    } else {
      // Update existing task
      tasks.removeIf(t -> t.getId() == task.getId());
      tasks.add(task);
    }
    saveToFile();
    return task;
  }

  public boolean delete(int id) {
    boolean removed = tasks.removeIf(task -> task.getId() == id);
    if (removed) {
      saveToFile();
    }
    return removed;
  }

  private void saveToFile() {
    try {
      JsonUtil.writeTasksToFile(tasks, DATA_FILE);
    } catch (IOException e) {
      System.err.println("Failed to save tasks: " + e.getMessage());
    }
  }
}
