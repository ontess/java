package org.example.service;

import org.example.model.Task;

import java.util.List;

public interface TaskFilterStrategy {
    List<Task> filter(List<Task> tasks);
}
