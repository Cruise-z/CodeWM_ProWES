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
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("home", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilteringTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Work");

        List<Main.TaskView> tasks = api.list(false, 2, 3, "work", null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);

        tasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, tasks.size());
        task = tasks.get(0);
        assertEquals(2, task.id);

        tasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, null, "2024-01-10", null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, "2024-01-10", "2024-01-11", null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, "2024-01-09", "2024-01-11", null);
        assertEquals(3, tasks.size());

        tasks = api.list(false, null, null, null, "2024-01-12", "2024-01-09", null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSortingTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-10", "Home");
        api.create("Task C", 3, null, "Work");
        api.create("Task D", 2, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify order: (null, 2), (null, 2), (2024-01-10, 2), (2024-01-10, 3)
        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);
        Main.TaskView task3 = tasks.get(2);
        Main.TaskView task4 = tasks.get(3);

        assertNull(task1.dueIso);
        assertEquals(2, task1.priority);

        assertNull(task2.dueIso);
        assertEquals(2, task2.priority);

        assertEquals("2024-01-10", task3.dueIso);
        assertEquals(2, task3.priority);

        assertEquals("2024-01-10", task4.dueIso);
        assertEquals(3, task4.priority);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Task B|2|2024-01-11|false|home";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format: invalid-date"));

        // Valid case
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
    }
}