package org.example.model;

import java.time.LocalDate;

public class PersonalTask extends Task {
    private String category;

    public PersonalTask() {
        super();
    }

    public PersonalTask(String title, String description, TaskPriority priority,
                        LocalDate dueDate, String category) {
        super(title, description, priority, dueDate);
        this.category = category;
    }

    @Override
    public TaskType getType() {
        return TaskType.PERSONAL;
    }

    @Override
    public String getTypeLabel() {
        return "Личная";
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
