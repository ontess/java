package org.example;

import javafx.application.Application;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.controller.TaskController;
import org.example.repository.JsonTaskRepository;
import org.example.service.TaskService;
import org.example.view.MainView;

import java.nio.file.Path;

public class Main extends Application {
    private static final Logger logger = LogManager.getLogger(Main.class);

    @Override
    public void start(Stage stage) {
        try {
            JsonTaskRepository repository =
                    new JsonTaskRepository(Path.of("data", "tasks.json"));
            TaskService service = new TaskService(repository);
            TaskController controller = new TaskController(service);

            MainView mainView = new MainView(controller);
            mainView.show(stage);

            logger.info("Приложение To-Do List запущено");
        } catch (Exception e) {
            logger.error("Не удалось запустить приложение", e);
            javafx.scene.control.Alert alert =
                    new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Ошибка запуска");
            alert.setHeaderText("Приложение не удалось запустить");
            alert.setContentText("Проверьте файл данных и журнал приложения.");
            alert.showAndWait();
        }
    }

    @Override
    public void stop() {
        logger.info("Приложение завершает работу");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
