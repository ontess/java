package org.example.service;

import org.example.model.Task;

import java.util.ArrayList;
import java.util.List;

public class AllTasksStrategy implements TaskFilterStrategy {
    @Override
    public List<Task> filter(List<Task> tasks) {
        return new ArrayList<>(tasks);
    }
}
