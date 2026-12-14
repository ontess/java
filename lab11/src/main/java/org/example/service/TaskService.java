package org.example.service;

import org.example.exception.InvalidTaskException;
import org.example.model.Task;
import org.example.model.TaskStatus;
import org.example.repository.TaskRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TaskService {
    private static final Logger logger = LogManager.getLogger(TaskService.class);

    private final TaskRepository repository;
    private final List<Task> tasks;

    public TaskService(TaskRepository repository) throws IOException {
        this.repository = Objects.requireNonNull(repository);
        List<Task> loaded = repository.load();
        this.tasks = loaded == null ? new ArrayList<>() : new ArrayList<>(loaded);
        logger.info("Загружено задач: {}", tasks.size());
    }

    public void addTask(Task task) throws InvalidTaskException, IOException {
        Objects.requireNonNull(task, "Задача не может быть null");
        task.validate();
        tasks.add(task);
        save();
        logger.info("Добавлена задача: {}", task.getTitle());
    }

    public void updateTask(Task updatedTask) throws InvalidTaskException, IOException {
        Objects.requireNonNull(updatedTask, "Задача не может быть null");
        updatedTask.validate();

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(updatedTask.getId())) {
                tasks.set(i, updatedTask);
                save();
                logger.info("Изменена задача: {}", updatedTask.getTitle());
                return;
            }
        }
        throw new InvalidTaskException("Задача для изменения не найдена.");
    }

    public void deleteTask(String id) throws InvalidTaskException, IOException {
        boolean removed = tasks.removeIf(task -> task.getId().equals(id));
        if (!removed) {
            throw new InvalidTaskException("Задача для удаления не найдена.");
        }
        save();
        logger.info("Удалена задача с ID {}", id);
    }

    public void completeTask(String id) throws InvalidTaskException, IOException {
        Task task = findById(id);
        task.setStatus(TaskStatus.COMPLETED);
        save();
        logger.info("Задача выполнена: {}", task.getTitle());
    }

    public Task findById(String id) throws InvalidTaskException {
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new InvalidTaskException("Задача не найдена."));
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public List<Task> getTasks(TaskFilterStrategy strategy) {
        return strategy.filter(getAllTasks());
    }

    private void save() throws IOException {
        repository.save(tasks);
    }
}
