package org.example.controller;

import org.example.exception.InvalidTaskException;
import org.example.model.Task;
import org.example.service.TaskFilterStrategy;
import org.example.service.TaskService;

import java.io.IOException;
import java.util.List;

public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    public List<Task> getTasks(TaskFilterStrategy strategy) {
        return taskService.getTasks(strategy);
    }

    public void addTask(Task task) throws InvalidTaskException, IOException {
        taskService.addTask(task);
    }

    public void updateTask(Task task) throws InvalidTaskException, IOException {
        taskService.updateTask(task);
    }

    public void deleteTask(String id) throws InvalidTaskException, IOException {
        taskService.deleteTask(id);
    }

    public void completeTask(String id) throws InvalidTaskException, IOException {
        taskService.completeTask(id);
    }

    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }
}
