package org.example.service;

import org.example.model.Task;
import org.example.model.TaskStatus;

import java.time.LocalDate;
import java.util.List;

public class TaskStatisticsService {
    public Statistics calculate(List<Task> tasks) {
        int total = tasks.size();
        int completed = (int) tasks.stream()
                .filter(task -> task.getStatus() == TaskStatus.COMPLETED).count();
        int overdue = (int) tasks.stream()
                .filter(task -> task.getStatus() != TaskStatus.COMPLETED)
                .filter(task -> task.getDueDate() != null)
                .filter(task -> task.getDueDate().isBefore(LocalDate.now())).count();

        return new Statistics(total, total - completed, completed, overdue);
    }

    public record Statistics(int total, int active, int completed, int overdue) {}
}
