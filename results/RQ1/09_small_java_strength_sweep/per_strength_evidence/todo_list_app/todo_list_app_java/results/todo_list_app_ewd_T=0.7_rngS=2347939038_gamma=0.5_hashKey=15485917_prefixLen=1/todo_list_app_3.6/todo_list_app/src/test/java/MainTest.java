import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        this.api = main.new API();
        this.api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        int id1 = api.create("Task 1", 3, "2023-09-01", "work");
        int id2 = api.create("Task 2", 4, "2023-09-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-09-01", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertEquals(4, task2.priority);
        assertEquals("2023-09-02", task2.dueIso);
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);

        api.edit(id1, "Updated Task 1", null, null);

        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask1 = tasks.get(0);

        assertEquals(1, updatedTask1.id);
        assertEquals("Updated Task 1", updatedTask1.title);
        assertEquals(3, updatedTask1.priority);
        assertEquals("2023-09-01", updatedTask1.dueIso);
        assertFalse(updatedTask1.completed);
        assertEquals("work", updatedTask1.tagsCsv);

        api.delete(id1);

        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);

        assertEquals(2, remainingTask.id);
        assertEquals("Task 2", remainingTask.title);
        assertEquals(4, remainingTask.priority);
        assertEquals("2023-09-02", remainingTask.dueIso);
        assertFalse(remainingTask.completed);
        assertEquals("home", remainingTask.tagsCsv);
    }

    @Test
    public void testValidationRules() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("", 3, "2023-09-01", "work")
        );
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task 3", 6, "2023-09-01", "work")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> api.create("Task 3", 3, "invalid-date", "work")
        );
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task 1", 3, "2023-09-05", "work");
        api.create("Task 2", 4, "2023-09-02", "home");
        api.create("Task 3", 4, "2023-09-02", "work");
        api.create("Task 4", 4, null, "home");
        api.create("Task 5", 3, "2023-09-02", "");

        List<Main.TaskView> tasksByCompleted = api.list(false, 3, 4, "", null, null, null);

        assertEquals(3, tasksByCompleted.size());

        List<Main.TaskView> tasksByTagWork = api.list(null, 3, 4, "work", null, null, null);

        assertEquals(2, tasksByTagWork.size());

        List<Main.TaskView> tasksByPriority = api.list(null, 3, 3, "", null, null, null);

        assertEquals(1, tasksByPriority.size());

        List<Main.TaskView> tasksByDueBounds = api.list(
            null, 3, 4, "", "2023-09-03", "2023-09-02", null
        );

        assertEquals(1, tasksByDueBounds.size());

        List<Main.TaskView> tasksSorted = api.list(
            null, 3, 4, "", null, null, ""
        );

        List<LocalDate> expectedDueDates = List.of(
            LocalDate.of(2023, 9, 2),
            LocalDate.of(2023, 9, 2),
            LocalDate.of(2023, 9, 5),
            null
        );

        List<LocalDate> actualDueDates = tasksSorted.stream()
                                                   .map(taskView -> {
                                                       return taskView.dueIso == null ? null :
                                                               LocalDate.parse(taskView.dueIso);
                                                   })
                                                   .collect(Collectors.toList());

        List<Integer> expectedIds = List.of(2, 3, 1, 4);
        List<Integer> actualIds = tasksSorted.stream()
                                           .map(taskView -> taskView.id)
                                           .collect(Collectors.toList());

        List<Integer> expectedPriorities = List.of(4, 4, 3, 4);
        List<Integer> actualPriorities = tasksSorted.stream()
                                                   .map(taskView -> taskView.priority)
                                                   .collect(Collectors.toList());

        assertEquals(expectedDueDates, actualDueDates);
        assertEquals(expectedIds, actualIds);
        assertEquals(expectedPriorities, actualPriorities);
    }

    @Test
    public void testDeterministicSummarizer() {
        api.create("Task 1", 3, "2023-09-05", "work");
        api.create("Task 2", 4, "2023-09-02", "home");
        api.create("Task 3", 4, "2023-09-02", "work");

        List<Main.TaskView> tasks = api.list(null, 3, 4, "", null, null, "");

        String summary = api.summarize(tasks);
        
        List<String> expectedLines = List.of(
            "2|Task 2|4|2023-09-02|false|home",
            "3|Task 3|4|2023-09-02|false|work",
            "1|Task 1|3|2023-09-05|false|work"
        );
        
        List<String> actualLines = List.of(summary.split("\n"));
        Collections.sort(actualLines, Comparator.comparingInt(s -> s.split("\\|")[0]));

        assertEquals(expectedLines, actualLines);
    }
}