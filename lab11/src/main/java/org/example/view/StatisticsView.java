package org.example.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.service.TaskStatisticsService;

public class StatisticsView {
    public static void show(TaskStatisticsService.Statistics statistics) {
        Stage stage = new Stage();
        stage.setTitle("Статистика задач");
        stage.initModality(Modality.APPLICATION_MODAL);

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
                new Label("Всего задач: " + statistics.total()),
                new Label("Активных: " + statistics.active()),
                new Label("Выполненных: " + statistics.completed()),
                new Label("Просроченных: " + statistics.overdue())
        );

        stage.setScene(new Scene(root, 260, 190));
        stage.showAndWait();
    }
}
