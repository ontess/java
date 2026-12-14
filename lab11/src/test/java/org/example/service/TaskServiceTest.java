package org.example.service;

import org.example.exception.InvalidTaskException;
import org.example.model.*;
import org.example.repository.TaskRepository;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.testng.Assert.*;

public class TaskServiceTest {
    private TaskRepository repository;
    private TaskService service;

    @BeforeMethod
    public void setUp() throws IOException {
        repository = mock(TaskRepository.class);
        when(repository.load()).thenReturn(new ArrayList<>());
        service = new TaskService(repository);
    }

    private PersonalTask validTask(String title) {
        return new PersonalTask(title, "Описание", TaskPriority.MEDIUM,
                LocalDate.now().plusDays(2), "Дом");
    }

    @Test
    public void addTaskSuccessfully() throws Exception {
        service.addTask(validTask("Купить продукты"));
        assertEquals(service.getAllTasks().size(), 1);
        verify(repository).save(anyList());
    }

    @Test
    public void addTaskWithBlankTitleThrowsException() {
        PersonalTask task = validTask(" ");
        assertThrows(InvalidTaskException.class, () -> service.addTask(task));
        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    public void addTaskWithLongTitleThrowsException() {
        PersonalTask task = validTask("a".repeat(101));
        assertThrows(InvalidTaskException.class, () -> service.addTask(task));
    }

    @Test
    public void deleteTaskSuccessfully() throws Exception {
        PersonalTask task = validTask("Удалить");
        service.addTask(task);
        service.deleteTask(task.getId());
        assertTrue(service.getAllTasks().isEmpty());
    }

    @Test
    public void deleteUnknownTaskThrowsException() {
        assertThrows(InvalidTaskException.class, () -> service.deleteTask("unknown"));
    }

    @Test
    public void completeTaskChangesStatus() throws Exception {
        PersonalTask task = validTask("Выполнить");
        service.addTask(task);
        service.completeTask(task.getId());
        assertEquals(service.findById(task.getId()).getStatus(), TaskStatus.COMPLETED);
    }

    @Test
    public void updateTaskChangesTitle() throws Exception {
        PersonalTask task = validTask("Старое название");
        service.addTask(task);
        task.setTitle("Новое название");
        service.updateTask(task);
        assertEquals(service.findById(task.getId()).getTitle(), "Новое название");
    }

    @Test
    public void activeStrategyReturnsOnlyActiveTasks() throws Exception {
        PersonalTask active = validTask("Активная");
        PersonalTask completed = validTask("Готовая");
        service.addTask(active);
        service.addTask(completed);
        service.completeTask(completed.getId());

        assertEquals(service.getTasks(new ActiveTasksStrategy()).size(), 1);
    }

    @Test
    public void completedStrategyReturnsOnlyCompletedTasks() throws Exception {
        PersonalTask task = validTask("Готовая");
        service.addTask(task);
        service.completeTask(task.getId());

        assertEquals(service.getTasks(new CompletedTasksStrategy()).size(), 1);
    }

    @Test
    public void overdueStrategyFindsPastDueTasks() throws Exception {
        PersonalTask task = new PersonalTask("Просрочена", "", TaskPriority.HIGH,
                LocalDate.now().minusDays(1), "Дом");
        service.addTask(task);

        assertEquals(service.getTasks(new OverdueTasksStrategy()).size(), 1);
    }

    @DataProvider(name = "validTitles")
    public Object[][] validTitles() {
        return new Object[][] {
                {"Позвонить"},
                {"Подготовить отчёт"},
                {"Сдать лабораторную"}
        };
    }

    @Test(dataProvider = "validTitles")
    public void acceptsValidTitles(String title) throws Exception {
        service.addTask(validTask(title));
        assertEquals(service.getAllTasks().get(0).getTitle(), title);
    }

    @Test
    public void repositorySaveFailureIsPropagated() throws Exception {
        doThrow(new IOException("disk error")).when(repository).save(anyList());
        assertThrows(IOException.class, () -> service.addTask(validTask("Тест")));
    }

    @Test
    public void workTaskRequiresProjectName() {
        WorkTask task = new WorkTask("Работа", "", TaskPriority.LOW,
                LocalDate.now(), " ");
        assertThrows(InvalidTaskException.class, task::validate);
    }
}
