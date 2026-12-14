package org.example.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.example.exception.InvalidTaskException;

import java.time.LocalDate;
import java.util.UUID;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "kind")
@JsonSubTypes({
        @JsonSubTypes.Type(value = PersonalTask.class, name = "PERSONAL"),
        @JsonSubTypes.Type(value = WorkTask.class, name = "WORK")
})
public abstract class Task implements Validatable {
    private String id;
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskStatus status;
    private LocalDate dueDate;

    protected Task() {
        this.id = UUID.randomUUID().toString();
        this.priority = TaskPriority.MEDIUM;
        this.status = TaskStatus.NEW;
    }

    protected Task(String title, String description, TaskPriority priority, LocalDate dueDate) {
        this();
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    @Override
    public void validate() throws InvalidTaskException {
        if (title == null || title.isBlank()) {
            throw new InvalidTaskException("Введите название задачи.");
        }
        if (title.length() > 100) {
            throw new InvalidTaskException("Название не должно быть длиннее 100 символов.");
        }
        if (description != null && description.length() > 500) {
            throw new InvalidTaskException("Описание не должно быть длиннее 500 символов.");
        }
        if (priority == null) {
            throw new InvalidTaskException("Выберите приоритет.");
        }
        if (status == null) {
            throw new InvalidTaskException("Не задан статус задачи.");
        }
    }

    public abstract TaskType getType();

    public abstract String getTypeLabel();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TaskPriority getPriority() { return priority; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }

    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
