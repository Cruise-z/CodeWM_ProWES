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
        api = main.api();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);

        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2023-12-01", "Workshop");

        api.edit(id, "Updated Task C", 4, "2023-12-15", "Workshop", "Updated");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView updatedTask = tasks.get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertFalse(updatedTask.completed);
        assertEquals(4, updatedTask.priority);
        assertEquals("2023-12-15", updatedTask.dueIso);
        assertEquals("updated,workshop", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id1 = api.create("Task X", 3, "2023-12-05", "School");
        int id2 = api.create("Task Y", 1, "2023-12-06", "Personal");

        api.delete(id1);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView remainingTask = tasks.get(0);

        assertEquals(2, remainingTask.id);
        assertEquals("Task Y", remainingTask.title);
        assertFalse(remainingTask.completed);
        assertEquals(1, remainingTask.priority);
        assertEquals("2023-12-06", remainingTask.dueIso);
        assertEquals("personal", remainingTask.tagsCsv);
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task Z", 5, "2023-12-07", "Travel");
        assertFalse(api.list(true, null, null, null, null, null, null).isEmpty());

        api.setCompleted(id, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertFalse(api.list(false, null, null, null, null, null, null).isEmpty());
        assertFalse(completedTasks.isEmpty());
        Main.TaskView completedTask = completedTasks.get(0);

        assertEquals(1, completedTask.id);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        int id1 = api.create("Task 1", 3, "2023-12-05", "Workshop");
        int id2 = api.create("Task 2", 4, "2023-12-05", "Workshop");
        int id3 = api.create("Task 3", 1, "2023-12-06", "Personal");

        List<Main.TaskView> filteredTasks = api.list(
                false,
                3,
                4,
                "workshop",
                null,
                null,
                null
        );

        assertEquals(2, filteredTasks.size());

        Main.TaskView task1 = filteredTasks.get(0);
        Main.TaskView task2 = filteredTasks.get(1);

        assertEquals(1, task1.id);
        assertEquals(1, task2.id);
        assertEquals(4, task2.priority);
        assertEquals(3, task1.priority);

        List<Main.TaskView> sortedTasks = api.list(
                false,
                null,
                null,
                null,
                null,
                null,
                null
        );

        Main.TaskView earliestDueFirstTask = sortedTasks.get(0);

        assertEquals(1, earliestDueFirstTask.id);
        assertEquals(3, earliestDueFirstTask.priority);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 4", 3, "2023-12-05", "Workshop");
        int id2 = api.create("Task 5", 4, "2023-12-05", "Workshop");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task 4|3|2023-12-05|false|workshop%n2|Task 5|4|2023-12-05|false|workshop");

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception ex;

        ex = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-05", "Workshop"));
        assertEquals("Title cannot be null or blank", ex.getMessage());

        ex = assertThrows(IllegalArgumentException.class, () -> api.create("Task 6", 0, "2023-12-05", "Workshop"));
        assertEquals("Priority must be between 1 and 5", ex.getMessage());

        ex = assertThrows(IllegalArgumentException.class, () -> api.create("Task 6", 6, "2023-12-05", "Workshop"));
        assertEquals("Priority must be between 1 and 5", ex.getMessage());

        ex = assertThrows(IllegalArgumentException.class, () -> api.create("Task 6", 3, "invalid-date", "Workshop"));
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", ex.getMessage());
    }
}