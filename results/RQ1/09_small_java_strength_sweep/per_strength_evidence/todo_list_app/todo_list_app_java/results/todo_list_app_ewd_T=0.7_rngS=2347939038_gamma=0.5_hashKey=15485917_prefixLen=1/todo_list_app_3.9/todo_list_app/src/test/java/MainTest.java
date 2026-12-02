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
        
        assertNotNull(task1);
        assertNotNull(task2);
        
        assertEquals(1, task1.id);
        assertEquals(2, task2.id);
        
        assertEquals("Task 1", task1.title);
        assertEquals("Task 2", task2.title);
        
        assertFalse(task1.completed);
        assertFalse(task2.completed);
        
        assertEquals(3, task1.priority);
        assertEquals(4, task2.priority);
        
        assertNotNull(task1.dueIso);
        assertNotNull(task2.dueIso);
        
        assertEquals(Collections.singleton("work"), task1.tagsCsv.split(","));
        assertEquals(Collections.singleton("home"), task2.tagsCsv.split(","));

        api.edit(task1.id, "Updated Task 1", null, "2023-09-05", "updated-tag");
        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask1 = tasks.get(0);
        assertNotNull(updatedTask1);
        assertEquals(1, updatedTask1.id);
        assertEquals("Updated Task 1", updatedTask1.title);
        assertNotNull(updatedTask1.dueIso);
        assertEquals(Collections.singleton("updated-tag"), task1.tagsCsv.split(","));

        api.delete(task1.id);
        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView remainingTask = tasks.get(0);
        assertNotNull(remainingTask);
        assertEquals(2, remainingTask.id);
    }

    @Test
    public void testValidationRules() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-01", "work");
        });
        assertEquals("Task title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 0, "2023-09-02", "home");
        });
        assertEquals("Task priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 6, "2023-09-02", "home");
        });
        assertEquals("Task priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "home");
        });
        assertEquals("Task due date must be in ISO format yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task 1", 3, "2023-09-05", "work");
        api.create("Task 2", 4, "2023-09-02", "home");
        api.create("Task 3", 4, "2023-09-02", "work");
        api.create("Task 4", 3, null, "home");

        List<Main.TaskView> tasksByCompleted = api.list(false, 3, 4, null, null, null, null);
        tasksByCompleted.forEach(task -> assertFalse(task.completed));  // All uncompleted tasks

        List<Main.TaskView> tasksByDueDate = api.list(false, 3, 4, null, "2023-09-05", null, null);
        tasksByDueDate.forEach(task -> assertTrue(LocalDate.parse(task.dueIso).isBeforeOrEqual(LocalDate.of(2023, 9, 5))));

        List<Main.TaskView> tasksByDueBounds = api.list(false, 3, 4, null, "2023-09-05", "2023-09-02", null);

        tasksByDueBounds.sort(Comparator.comparing(taskView -> taskView.dueIso == null ? LocalDate.MAX : LocalDate.parse(taskView.dueIso))
                .thenComparingInt(taskView -> -taskView.priority)
                .thenComparingInt(taskView -> taskView.id)
        );

        List<Main.TaskView> tasksByPriority = api.list(false, 3, 4, null, null, null, null);

        tasksByPriority.sort(Comparator.comparing(taskView -> taskView.dueIso == null ? LocalDate.MAX : LocalDate.parse(taskView.dueIso))
                .thenComparingInt(taskView -> -taskView.priority)
                .thenComparingInt(taskView -> taskView.id)
        );
        
        tasksByDueBounds.equals(tasksByPriority);  // Both should be sorted the same way by default sortSpec

        List<Main.TaskView> tasksByTag = api.list(false, 3, 4, "home", null, null, null);

        tasksByTag.forEach(taskView -> assertTrue(taskView.tagsCsv.toLowerCase().contains("home")));
    }

    @Test
    public void testDeterministicSummarization() {
        int id1 = api.create("Task 1", 3, "2023-09-05", "work");
        int id2 = api.create("Task 2", 4, "2023-09-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        assertNotNull(summary);
        
        List<String> expectedLines = new ArrayList<>();
        expectedLines.add("2|Task 2|4|2023-09-02|false|home");
        expectedLines.add("1|Task 1|3|2023-09-05|false|work");
        
        Collections.sort(expectedLines);

        List<String> actualLines = List.of(summary.split("\\n"));
        Collections.sort(actualLines);

        assertEquals(expectedLines, actualLines);

        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);

        expectedLines = List.of("2|Task 2|4|2023-09-02|false|home");
        summary = api.summarize(tasks);
        
        assertNotNull(summary);
        
        List<String> actualLinesAfterDelete = List.of(summary.split("\\n"));
        Collections.sort(actualLinesAfterDelete);

        assertEquals(expectedLines, actualLinesAfterDelete);
    }
}