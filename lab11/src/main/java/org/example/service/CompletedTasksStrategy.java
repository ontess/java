package org.example.service;

import org.example.model.Task;
import org.example.model.TaskStatus;

import java.util.List;

public class CompletedTasksStrategy implements TaskFilterStrategy {
    @Override
    public List<Task> filter(List<Task> tasks) {
        return tasks.stream()
                .filter(task -> task.getStatus() == TaskStatus.COMPLETED)
                .toList();
    }
}
