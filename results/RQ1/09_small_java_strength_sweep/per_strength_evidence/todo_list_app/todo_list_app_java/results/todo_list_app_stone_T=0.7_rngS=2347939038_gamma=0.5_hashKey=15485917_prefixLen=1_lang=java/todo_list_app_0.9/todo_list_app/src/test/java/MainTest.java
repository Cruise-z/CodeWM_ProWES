import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        api.edit(taskId, "Updated Task B", 4, "2024-02-01", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task B", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-01", task.dueIso);
        assertEquals("home,personal", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-03-01", "School");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 3, "2024-04-01", "Project");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task E", 3, "2024-01-15", "Work");
        api.create("Task F", 4, "2024-01-15", "Home");
        api.create("Task G", 3, "2024-02-01", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(
                null, // completed
                3,    // minPriority
                4,    // maxPriority
                "work",// tag
                "2024-01-31", // dueBeforeIso
                "2024-01-01", // dueAfterIso
                null  // sortSpec
        );

        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task E", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals("work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task H", 3, "2024-01-15", "Work");
        api.create("Task I", 4, "2024-02-01", "Home");
        api.create("Task J", 3, "2024-02-15", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task H|3|2024-01-15|false|work\n" +
                     "2|Task I|4|2024-02-01|false|home\n" +
                     "3|Task J|3|2024-02-15|false|personal,work", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task K", 0, "2024-01-15", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 6, "2024-01-15", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }
}