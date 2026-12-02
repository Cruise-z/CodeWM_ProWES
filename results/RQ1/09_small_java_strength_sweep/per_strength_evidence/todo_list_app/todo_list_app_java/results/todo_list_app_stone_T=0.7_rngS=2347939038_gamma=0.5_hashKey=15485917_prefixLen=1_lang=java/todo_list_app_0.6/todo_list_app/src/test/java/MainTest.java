import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "Work", "Important");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-15", "InvalidPriority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-15", "InvalidTitle");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task D", 3, "invalid-date", "InvalidDate");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Normalize tags
        int id = Main.API.create("Task E", 3, "2024-01-20", " Tag1 ", "  TAG2  ", "tag1");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("tag1,tag2", task.tagsCsv);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-01-15", "Work");
        Main.API.create("Task G", 5, "2024-01-10", "Home");
        Main.API.create("Task H", 2, "2024-01-20", "Work");
        Main.API.create("Task I", 1, null, "Home");

        // Mark some tasks as completed
        Main.API.setCompleted(2, true);
        Main.API.setCompleted(4, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(false, 1, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(false, null, null, null, "2024-01-15", "2024-01-20", null);
        assertEquals(2, dueTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals("2024-01-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-15", sortedTasks.get(1).dueIso);
        assertEquals("2024-01-20", sortedTasks.get(2).dueIso);
        assertEquals(null, sortedTasks.get(3).dueIso);
    }

    @Test
    public void testSummarization() {
        // Create tasks
        Main.API.create("Task J", 3, "2024-01-15", "Work");
        Main.API.create("Task K", 5, "2024-01-10", "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task J|3|2024-01-15|false|work\n" +
                               "2|Task K|5|2024-01-10|false|home";
        assertEquals(expectedSummary, summary);
    }
}