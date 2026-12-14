package org.example.service;

import org.example.model.Task;
import org.example.model.TaskStatus;

import java.time.LocalDate;
import java.util.List;

public class OverdueTasksStrategy implements TaskFilterStrategy {
    private final LocalDate today;

    public OverdueTasksStrategy() {
        this(LocalDate.now());
    }

    public OverdueTasksStrategy(LocalDate today) {
        this.today = today;
    }

    @Override
    public List<Task> filter(List<Task> tasks) {
        return tasks.stream()
                .filter(task -> task.getStatus() != TaskStatus.COMPLETED)
                .filter(task -> task.getDueDate() != null)
                .filter(task -> task.getDueDate().isBefore(today))
                .toList();
    }
}
