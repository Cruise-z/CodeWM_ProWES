import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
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
        assertFalse(task.completed);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        api.edit(taskId, "Updated Task B", 4, "2024-02-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task B", task.title);
        assertFalse(task.completed);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertEquals("home,personal", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-01-10", "Work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task E", 3, "2024-01-10", "Work");
        api.create("Task F", 5, "2024-02-15", "Home");
        api.create("Task G", 2, "2024-01-10", "Work");
        api.create("Task H", 1, null, "Home");

        // Filter by completed = false, tag = "home", priority range [1, 3], due before "2024-02-01"
        List<Main.TaskView> tasks = api.list(false, 1, 3, "home", "2024-02-01", null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task H", task.title);
        assertEquals(1, task.priority);
        assertNull(task.dueIso);
        assertEquals("home", task.tagsCsv);

        // Default sorting: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> allTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, allTasks.size());

        Main.TaskView firstTask = allTasks.get(0);
        assertEquals("Task G", firstTask.title); // Same dueDate as Task E, but higher priority

        Main.TaskView secondTask = allTasks.get(1);
        assertEquals("Task E", secondTask.title); // Same dueDate as Task G, but lower priority

        Main.TaskView thirdTask = allTasks.get(2);
        assertEquals("Task F", thirdTask.title); // Later dueDate than Task E and Task G

        Main.TaskView fourthTask = allTasks.get(3);
        assertEquals("Task H", fourthTask.title); // No dueDate (nulls last)
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 3, "2024-01-10", "Work");
        api.create("Task J", 5, null, "Home");
        api.create("Task K", 2, "2024-01-10", "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task I|3|2024-01-10|open|work\n" +
                     "3|Task K|2|2024-01-10|open|work\n" +
                     "2|Task J|5|null|open|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 3, "2024-01-10", "");
        });
        assertEquals("Tag cannot be null or blank", exception.getMessage());
    }
}