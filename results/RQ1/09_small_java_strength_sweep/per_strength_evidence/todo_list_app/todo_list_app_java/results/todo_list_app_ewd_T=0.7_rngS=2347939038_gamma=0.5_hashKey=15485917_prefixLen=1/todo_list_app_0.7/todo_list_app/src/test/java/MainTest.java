import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");

        // Verify task update
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == taskId1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);

        // Verify task deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == taskId2));
    }

    @Test
    public void testValidation() {
        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15", "Invalid Priority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Invalid Title");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Invalid Date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Validate tag normalization
        int taskId = api.create("Task E", 2, "2024-01-20", "  Work  ", "  home  ", "  WORK  ");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("home,work", task.tagsCsv);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks for testing
        api.create("Task F", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task G", 5, null, "Home");
        api.create("Task H", 2, "2024-01-05", "Work", "Personal");
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-11", null);
        assertEquals(1, dueBoundTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // Task H (earlier due date)
        assertEquals(1, sortedTasks.get(1).id); // Task F (later due date but higher priority)
        assertEquals(2, sortedTasks.get(2).id); // Task G (no due date, lower priority)
    }

    @Test
    public void testSummarization() {
        // Create tasks for summarization
        api.create("Task I", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task J", 5, null, "Home");
        api.setCompleted(2, true);

        // Get tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task I|3|2024-01-10|false|urgent,work\n2|Task J|5||true|home", summary);
    }
}