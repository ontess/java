package org.example.view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.example.controller.TaskController;
import org.example.exception.InvalidTaskException;
import org.example.model.*;
import org.example.service.*;

import java.io.IOException;
import java.time.LocalDate;

public class MainView {
    private final TaskController controller;
    private final TableView<Task> table = new TableView<>();
    private final ComboBox<String> filterBox = new ComboBox<>();
    private final TaskStatisticsService statisticsService = new TaskStatisticsService();

    public MainView(TaskController controller) {
        this.controller = controller;
    }

    public void show(Stage stage) {
        stage.setTitle("To-Do List");

        TableColumn<Task, String> titleColumn = new TableColumn<>("Название");
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        titleColumn.setPrefWidth(210);

        TableColumn<Task, String> typeColumn = new TableColumn<>("Тип");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("typeLabel"));
        typeColumn.setPrefWidth(90);

        TableColumn<Task, TaskPriority> priorityColumn = new TableColumn<>("Приоритет");
        priorityColumn.setCellValueFactory(new PropertyValueFactory<>("priority"));
        priorityColumn.setPrefWidth(100);

        TableColumn<Task, TaskStatus> statusColumn = new TableColumn<>("Статус");
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusColumn.setPrefWidth(120);

        TableColumn<Task, LocalDate> dateColumn = new TableColumn<>("Срок");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        dateColumn.setPrefWidth(110);

        table.getColumns().addAll(titleColumn, typeColumn, priorityColumn, statusColumn, dateColumn);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        filterBox.getItems().addAll("Все задачи", "Активные", "Выполненные", "Просроченные");
        filterBox.setValue("Все задачи");
        filterBox.setOnAction(event -> refresh());

        Button addButton = new Button("Добавить");
        Button editButton = new Button("Изменить");
        Button deleteButton = new Button("Удалить");
        Button completeButton = new Button("Выполнить");
        Button statisticsButton = new Button("Статистика");

        addButton.setOnAction(event -> addTask());
        editButton.setOnAction(event -> editTask());
        deleteButton.setOnAction(event -> deleteTask());
        completeButton.setOnAction(event -> completeTask());
        statisticsButton.setOnAction(event -> showStatistics());

        HBox controls = new HBox(8, addButton, editButton, deleteButton,
                completeButton, new Label("Фильтр:"), filterBox, statisticsButton);
        controls.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(controls);
        root.setCenter(table);
        BorderPane.setMargin(table, new Insets(0, 10, 10, 10));

        refresh();
        stage.setScene(new Scene(root, 760, 420));
        stage.show();
    }

    private void refresh() {
        TaskFilterStrategy strategy = switch (filterBox.getValue() == null ? "Все задачи" : filterBox.getValue()) {
            case "Активные" -> new ActiveTasksStrategy();
            case "Выполненные" -> new CompletedTasksStrategy();
            case "Просроченные" -> new OverdueTasksStrategy();
            default -> new AllTasksStrategy();
        };
        table.setItems(FXCollections.observableArrayList(controller.getTasks(strategy)));
    }

    private void addTask() {
        Task task = TaskDialog.show(null);
        if (task == null) return;
        runSafely(() -> controller.addTask(task));
    }

    private void editTask() {
        Task selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Сначала выберите задачу.");
            return;
        }
        Task edited = TaskDialog.show(selected);
        if (edited == null) return;
        runSafely(() -> controller.updateTask(edited));
    }

    private void deleteTask() {
        Task selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Сначала выберите задачу.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Удаление");
        confirm.setHeaderText("Удалить выбранную задачу?");
        confirm.setContentText(selected.getTitle());

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            runSafely(() -> controller.deleteTask(selected.getId()));
        }
    }

    private void completeTask() {
        Task selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Сначала выберите задачу.");
            return;
        }
        runSafely(() -> controller.completeTask(selected.getId()));
    }

    private void showStatistics() {
        StatisticsView.show(statisticsService.calculate(controller.getAllTasks()));
    }

    private void runSafely(CheckedAction action) {
        try {
            action.run();
            refresh();
        } catch (InvalidTaskException e) {
            showError(e.getMessage());
        } catch (IOException e) {
            showError("Не удалось сохранить данные. Проверьте файл задач.");
            org.apache.logging.log4j.LogManager.getLogger(MainView.class)
                    .error("Ошибка работы с файлом задач", e);
        } catch (Exception e) {
            showError("Произошла непредвиденная ошибка.");
            org.apache.logging.log4j.LogManager.getLogger(MainView.class)
                    .error("Непредвиденная ошибка интерфейса", e);
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText("Не удалось выполнить действие");
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FunctionalInterface
    private interface CheckedAction {
        void run() throws Exception;
    }
}
