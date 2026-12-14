package org.example.view;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import org.example.model.*;

import java.time.LocalDate;

public class TaskDialog {
    public static Task show(Task existing) {
        Dialog<Task> dialog = new Dialog<>();
        dialog.setTitle(existing == null ? "Новая задача" : "Редактирование задачи");
        dialog.getDialogPane().getButtonTypes().addAll(
                new ButtonType("Сохранить", ButtonBar.ButtonData.OK_DONE),
                ButtonType.CANCEL
        );

        TextField titleField = new TextField();
        TextArea descriptionField = new TextArea();
        descriptionField.setPrefRowCount(3);

        ComboBox<TaskType> typeBox = new ComboBox<>();
        typeBox.getItems().setAll(TaskType.values());
        typeBox.setValue(existing == null ? TaskType.PERSONAL : existing.getType());

        ComboBox<TaskPriority> priorityBox = new ComboBox<>();
        priorityBox.getItems().setAll(TaskPriority.values());
        priorityBox.setValue(existing == null ? TaskPriority.MEDIUM : existing.getPriority());

        DatePicker dueDatePicker = new DatePicker();

        TextField extraField = new TextField();
        Label extraLabel = new Label("Категория:");

        if (existing != null) {
            titleField.setText(existing.getTitle());
            descriptionField.setText(existing.getDescription());
            dueDatePicker.setValue(existing.getDueDate());
            if (existing instanceof WorkTask workTask) {
                extraField.setText(workTask.getProjectName());
                extraLabel.setText("Проект:");
            } else if (existing instanceof PersonalTask personalTask) {
                extraField.setText(personalTask.getCategory());
            }
        }

        typeBox.setOnAction(event -> extraLabel.setText(
                typeBox.getValue() == TaskType.WORK ? "Проект:" : "Категория:"
        ));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));

        grid.addRow(0, new Label("Название:"), titleField);
        grid.addRow(1, new Label("Описание:"), descriptionField);
        grid.addRow(2, new Label("Тип:"), typeBox);
        grid.addRow(3, new Label("Приоритет:"), priorityBox);
        grid.addRow(4, new Label("Срок:"), dueDatePicker);
        grid.addRow(5, extraLabel, extraField);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button.getButtonData() != ButtonBar.ButtonData.OK_DONE) {
                return null;
            }

            Task task;
            if (typeBox.getValue() == TaskType.WORK) {
                task = new WorkTask(titleField.getText(),
                        descriptionField.getText(),
                        priorityBox.getValue(),
                        dueDatePicker.getValue(),
                        extraField.getText());
            } else {
                task = new PersonalTask(titleField.getText(),
                        descriptionField.getText(),
                        priorityBox.getValue(),
                        dueDatePicker.getValue(),
                        extraField.getText());
            }

            if (existing != null) {
                task.setId(existing.getId());
                task.setStatus(existing.getStatus());
            }
            return task;
        });

        return dialog.showAndWait().orElse(null);
    }
}
