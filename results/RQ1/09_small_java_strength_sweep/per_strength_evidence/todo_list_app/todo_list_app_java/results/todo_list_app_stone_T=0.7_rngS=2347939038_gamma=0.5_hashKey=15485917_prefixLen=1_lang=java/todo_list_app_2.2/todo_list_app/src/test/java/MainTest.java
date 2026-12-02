import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        int id2 = Main.API.create("Task 2", 5, null, "home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task 1", task1.title);
        assertFalse(task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2023-12-01", task1.dueIso);
        assertEquals("home,urgent,work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task 2", task2.title);
        assertFalse(task2.completed);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 3", 4, "2023-12-05", "personal");

        Main.API.edit(id, "Updated Task 3", 2, "2023-12-06", "important");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task 3", task.title);
        assertEquals(2, task.priority);
        assertEquals("2023-12-06", task.dueIso);
        assertEquals("important,personal", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 4", 3, "2023-12-07", "shopping");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 5", 3, "2023-12-08", "errands");
        Main.API.setCompleted(id, true);
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertTrue(task.completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        Main.API.create("Task 6", 3, "2023-12-09", "work");
        Main.API.create("Task 7", 5, "2023-12-09", "home");
        Main.API.create("Task 8", 1, "2023-12-09", "personal");
        Main.API.create("Task 9", 4, "2023-12-09", "shopping");
        Main.API.create("Task 10", 3, "2023-12-09", "work");

        Main.API.setCompleted(7, true);

        List<Main.TaskView> tasks = Main.API.list(
            false, // completed
            3, // minPriority
            4, // maxPriority
            "work", // tag
            "2023-12-09", // dueBeforeIso
            "2023-12-09", // dueAfterIso
            null // sortSpec
        );

        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);

        assertEquals(6, task.id);
        assertEquals("Task 6", task.title);
        assertFalse(task.completed);
        assertEquals(3, task.priority);
        assertEquals("2023-12-09", task.dueIso);
        assertEquals("work", task.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 11", 3, "2023-12-10", "work");
        Main.API.create("Task 12", 5, null, "home");
        Main.API.setCompleted(12, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        assertEquals(
            "11|Task 11|3|2023-12-10|false|work\n" +
            "12|Task 12|5|null|true|home",
            summary
        );
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-09", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 13", 0, "2023-12-09", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 13", 6, "2023-12-09", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 13", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }
}