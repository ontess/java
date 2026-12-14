package org.example.model;

import org.example.exception.InvalidTaskException;

import java.time.LocalDate;

public class WorkTask extends Task {
    private String projectName;

    public WorkTask() {
        super();
    }

    public WorkTask(String title, String description, TaskPriority priority,
                    LocalDate dueDate, String projectName) {
        super(title, description, priority, dueDate);
        this.projectName = projectName;
    }

    @Override
    public void validate() throws InvalidTaskException {
        super.validate();
        if (projectName == null || projectName.isBlank()) {
            throw new InvalidTaskException("Для рабочей задачи укажите проект.");
        }
    }

    @Override
    public TaskType getType() {
        return TaskType.WORK;
    }

    @Override
    public String getTypeLabel() {
        return "Рабочая";
    }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
}
