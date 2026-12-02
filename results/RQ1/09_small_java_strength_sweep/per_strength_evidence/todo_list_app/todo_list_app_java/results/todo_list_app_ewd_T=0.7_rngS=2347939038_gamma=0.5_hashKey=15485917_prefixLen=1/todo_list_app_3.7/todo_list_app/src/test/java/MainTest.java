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

        Main.TaskView task1 = findTaskViewById(tasks, id1);
        assertNotNull(task1);
        assertEquals("Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals(LocalDate.parse("2023-09-01"), LocalDate.parse(task1.dueIso));
        assertFalse(task1.completed);
        assertEquals("work", task1.tagsCsv);

        Main.TaskView task2 = findTaskViewById(tasks, id2);
        assertNotNull(task2);
        assertEquals("Task 2", task2.title);
        assertEquals(4, task2.priority);
        assertEquals(LocalDate.parse("2023-09-02"), LocalDate.parse(task2.dueIso));
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);

        api.edit(id1, "Updated Task 1", 5, "2023-09-05", "updated-tag", "another-tag");
        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask1 = findTaskViewById(tasks, id1);
        assertNotNull(updatedTask1);
        assertEquals("Updated Task 1", updatedTask1.title);
        assertEquals(5, updatedTask1.priority);
        assertEquals(LocalDate.parse("2023-09-05"), LocalDate.parse(updatedTask1.dueIso));
        assertFalse(updatedTask1.completed);
        assertEquals("another-tag,updated-tag", updatedTask1.tagsCsv);

        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);

        assertNull(findTaskViewById(tasks, id2));
    }

    @Test
    public void testValidationRules() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-09-01", "work");
        });
        assertTrue(ex.getMessage().contains("Title cannot be null or blank"));

        ex = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2023-09-01", "work");
        });
        assertTrue(ex.getMessage().contains("Priority must be between 1 and 5"));

        ex = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "invalid-date", "work");
        });
        assertTrue(ex.getMessage().contains("Date format must be yyyy-MM-dd"));

        ex = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "", "work");
        });
        assertNull(ex);
    }

    @Test
    public void testFilteringAndSorting() {
        int id1 = api.create("Task 3", 3, "2023-09-05", "work");
        int id2 = api.create("Task 4", 4, "2023-09-02", "home");
        int id3 = api.create("Task 5", 4, "2023-09-02", "work");

        api.setCompleted(id2, true);

        List<Main.TaskView> tasks;

        tasks = api.list(false, 3, 4, null, null, null, null);
        assertEquals(2, tasks.size());
        Main.TaskView first = tasks.get(0);
        Main.TaskView second = tasks.get(1);
        assertNotNull(first);
        assertNotNull(second);
        assertTrue(first.id == id1 || first.id == id3);
        assertTrue(second.id == id1 || second.id == id3);
        assertFalse(first.completed);
        assertFalse(second.completed);

        tasks = api.list(true, 4, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView singleTask = tasks.get(0);
        assertNotNull(singleTask);
        assertEquals(id2, singleTask.id);
        assertTrue(singleTask.completed);

        tasks = api.list(false, 3, 4, "work", null, null, null);
        assertEquals(1, tasks.size());
        singleTask = tasks.get(0);
        assertNotNull(singleTask);
        assertEquals(id1, singleTask.id);
        assertFalse(singleTask.completed);

        tasks = api.list(false, 3, 4, "home", null, null, null);
        assertEquals(0, tasks.size());

        tasks = api.list(false, 3, 4, null, "2023-09-02", null, null);
        assertEquals(1, tasks.size());
        singleTask = tasks.get(0);
        assertNotNull(singleTask);
        assertEquals(id3, singleTask.id);
        assertFalse(singleTask.completed);

        tasks = api.list(false, 3, 4, null, null, "2023-09-02", null);
        assertEquals(1, tasks.size());
        singleTask = tasks.get(0);
        assertNotNull(singleTask);
        assertEquals(id3, singleTask.id);
        assertFalse(singleTask.completed);
    }

    @Test
    public void testDeterministicSummary() {
        int id1 = api.create("Task 6", 3, "2023-09-05", "work");
        int id2 = api.create("Task 7", 4, "2023-09-02", "home");
        api.create("Task 8", 4, "2023-09-02", "work");
        api.create("Task 9", 4, null, "work");

        List<Main.TaskView> tasks = api.list(null, 3, 4, "work", null, null, null);

        Collections.sort(tasks, Comparator.comparingInt(t -> t.id));

        Main.TaskView firstTask = tasks.get(0);
        Main.TaskView secondTask = tasks.get(1);
        Main.TaskView thirdTask = tasks.get(2);

        assertNotNull(firstTask);
        assertNotNull(secondTask);
        assertNotNull(thirdTask);

        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task 6|3|2023-09-05|false|work\n" +
                                     "%d|Task 8|4|null|false|work\n" +
                                     "%d|Task 9|4|null|false|work",
                                 firstTask.id,
                                 secondTask.id,
                                 thirdTask.id),
                     summary);
    }

    private Main.TaskView findTaskViewById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.id == id) {
                return task;
            }
        }
        return null;
    }
}