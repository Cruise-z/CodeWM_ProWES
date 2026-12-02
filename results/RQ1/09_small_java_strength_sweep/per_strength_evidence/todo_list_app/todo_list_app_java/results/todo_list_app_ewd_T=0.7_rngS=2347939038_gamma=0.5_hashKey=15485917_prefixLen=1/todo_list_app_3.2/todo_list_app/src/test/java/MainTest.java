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
        int id1 = api.create("Task 1", 3, "2023-01-01", "work");
        int id2 = api.create("Task 2", 4, "2023-02-02", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-01-01", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertEquals(4, task2.priority);
        assertEquals("2023-02-02", task2.dueIso);
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);

        api.edit(id1, "Updated Task 1", null, "2023-02-01", "work", "urgent");

        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask1 = tasks.get(0);

        assertEquals(1, updatedTask1.id);
        assertEquals("Updated Task 1", updatedTask1.title);
        assertEquals(3, updatedTask1.priority);
        assertEquals("2023-02-01", updatedTask1.dueIso);
        assertFalse(updatedTask1.completed);
        assertEquals("home,work,urgent", updatedTask1.tagsCsv);

        api.delete(id2);

        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView remainingTask = tasks.get(0);
        assertEquals(1, remainingTask.id);
    }

    @Test
    public void testValidationRules() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-01-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2023-01-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "invalid-date", "work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", null, "2023-01-01", null);
        });
        assertNull(exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task 3", 3, "2023-01-01", "work");
        api.create("Task 4", 4, "2023-02-02", "home");
        api.create("Task 5", 3, null, "work");
        api.create("Task 6", 2, "2023-02-02", "personal");

        List<Main.TaskView> tasks;

        tasks = api.list(false, 3, 4, "work", null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView task3 = tasks.get(0);
        assertEquals(1, task3.id);
        assertEquals("Task 3", task3.title);
        assertEquals(3, task3.priority);
        assertEquals("2023-01-01", task3.dueIso);
        assertFalse(task3.completed);
        assertEquals("work", task3.tagsCsv);

        tasks = api.list(true, 3, 4, "work", null, null, null);

        assertEquals(0, tasks.size());

        tasks = api.list(null, 3, 4, null, null, LocalDate.parse("2023-02-02"), null);

        assertEquals(1, tasks.size());
        Main.TaskView task4 = tasks.get(0);
        assertEquals(2, task4.id);
        assertEquals("Task 4", task4.title);
        assertEquals(4, task4.priority);
        assertEquals("2023-02-02", task4.dueIso);
        assertFalse(task4.completed);
        assertEquals("home", task4.tagsCsv);

        tasks = api.list(null, 3, 4, null, LocalDate.parse("2023-02-02"), LocalDate.parse("2023-02-02"), null);

        assertEquals(1, tasks.size());
        Main.TaskView task5 = tasks.get(0);
        assertEquals(2, task5.id);
        assertEquals("Task 4", task5.title);
        assertEquals(4, task5.priority);
        assertEquals("2023-02-02", task5.dueIso);
        assertFalse(task5.completed);
        assertEquals("home", task5.tagsCsv);

        tasks = api.list(null, 3, 4, null, LocalDate.parse("2023-02-02"), LocalDate.parse("2023-02-02"), "dueIso,priority,id");

        assertEquals(1, tasks.size());
        Main.TaskView task6 = tasks.get(0);
        assertEquals(2, task6.id);
        assertEquals("Task 4", task6.title);
        assertEquals(4, task6.priority);
        assertEquals("2023-02-02", task6.dueIso);
        assertFalse(task6.completed);
        assertEquals("home", task6.tagsCsv);
    }

    @Test
    public void testDeterministicSummary() {
        api.create("Task 3", 3, "2023-01-01", "work");
        api.create("Task 4", 4, "2023-02-02", "home");
        api.create("Task 5", 3, null, "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task 3|3|2023-01-01|false|work\n" +
                             "2|Task 4|4|2023-02-02|false|home\n" +
                             "3|Task 5|3||false|work";

        assertEquals(expectedSummary, summary);
    }
}