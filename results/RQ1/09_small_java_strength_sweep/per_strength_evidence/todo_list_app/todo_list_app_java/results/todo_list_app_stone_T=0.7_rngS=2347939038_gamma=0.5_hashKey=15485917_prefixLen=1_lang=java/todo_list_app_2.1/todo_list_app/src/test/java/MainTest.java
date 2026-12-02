import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        assertNotNull(id);
        assertEquals(1, id);

        id = Main.API.create("Task 2", 5, null, "home");
        assertNotNull(id);
        assertEquals(2, id);
    }

    @Test
    public void testCreateInvalidTask() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 3", 6, "2023-12-01", "work");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Null or blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 3, "2023-12-01", "work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 4", 3, "invalid-date", "work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.edit(id, "Updated Task 1", 4, "2023-12-02", "personal");
        Main.TaskView task = Main.API.list(false, null, null, null, null, null, null).get(0);
        assertEquals("updated task 1", task.title);
        assertEquals(4, task.priority);
        assertEquals("2023-12-02", task.dueIso);
        assertEquals("personal", task.tagsCsv);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(999, "Non-existing task", 3, "2023-12-01", "work");
        });
        assertTrue(exception.getMessage().contains("Task with ID 999 not found"));
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.delete(999);
        });
        assertTrue(exception.getMessage().contains("Task with ID 999 not found"));
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.setCompleted(id, true);
        Main.TaskView task = Main.API.list(true, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);

        Main.API.setCompleted(id, false);
        task = Main.API.list(false, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);
    }

    @Test
    public void testListAndFilterTasks() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.create("Task 3", 4, "2023-12-02", "work");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        Main.API.setCompleted(2, true);
        tasks = Main.API.list(true, null, null, "home", null, null, null);
        assertEquals(1, tasks.size());

        tasks = Main.API.list(null, 3, 4, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSortTasks() {
        Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.create("Task 3", 4, "2023-12-02", "work");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("2|task 2|5|null|false|home", Main.API.summarize(tasks));

        tasks = Main.API.list(null, null, null, null, null, null, "custom");
        assertEquals(3, tasks.size());
        assertEquals("2|task 2|5|null|false|home", tasks.get(0).toString()); // id asc
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.create("Task 2", 5, null, "home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("2|task 2|5|null|false|home\n1|task 1|3|2023-12-01|false|work", summary);
    }
}