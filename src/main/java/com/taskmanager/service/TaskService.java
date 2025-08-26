package com.taskmanager.service;

import java.util.List;
import java.util.Optional;

import com.taskmanager.model.Priority;
import com.taskmanager.model.Task;
import com.taskmanager.repository.TaskRepository;

public class TaskService {
  private TaskRepository repository;

  public TaskService() {
    this.repository = new TaskRepository();
  }

  public Task createTask(String title, String description, Priority priority) {
    Task task = new Task(0, title, description, priority);
    return repository.save(task);
  }

  public List<Task> getAllTasks() {
    return repository.findAll();
  }

  public List<Task> getTasksByPriority(Priority priority) {
    return repository.findAll().stream()
        .filter(task -> task.getPriority() == priority)
        .toList();
  }

  public Task getTaskById(int id) throws TaskNotFoundException {
    Optional<Task> task = repository.findById(id);
    if (task.isPresent()) {
      return task.get();
    } else {
      throw new TaskNotFoundException(id);
    }
  }

  public Task updateTask(int id, String title, String description, Priority priority)
      throws TaskNotFoundException {
    Task task = getTaskById(id);
    task.setTitle(title);
    task.setDescription(description);
    task.setPriority(priority);
    return repository.save(task);
  }

  public Task completeTask(int id) throws TaskNotFoundException {
    Task task = getTaskById(id);
    task.setCompleted(true);
    return repository.save(task);
  }

  public boolean deleteTask(int id) throws TaskNotFoundException {
    if (repository.findById(id).isPresent()) {
      return repository.delete(id);
    } else {
      throw new TaskNotFoundException(id);
    }
  }
}
