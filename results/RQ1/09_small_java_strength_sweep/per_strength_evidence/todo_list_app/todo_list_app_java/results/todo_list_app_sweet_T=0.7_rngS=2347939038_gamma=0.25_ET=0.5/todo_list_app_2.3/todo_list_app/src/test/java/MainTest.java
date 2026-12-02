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

        // Verify creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated");

        // Verify edit
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-15", updatedTask.dueIso);
        assertEquals("updated,work", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);

        // Verify deletion
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testCompletionToggle() {
        // Create task
        int id = Main.API.create("Task C", 2, "2024-03-20", "Personal");

        // Verify initial completion state
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);

        // Set completed
        Main.API.setCompleted(id, true);

        // Verify completion state
        task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);

        // Set incomplete
        Main.API.setCompleted(id, false);

        // Verify completion state
        task = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task D", 1, "2024-01-01", "Work");
        Main.API.create("Task E", 5, "2024-01-02", "Work", "High");
        Main.API.create("Task F", 3, "2024-01-03", "Home");
        Main.API.create("Task G", 4, null, "Personal");

        // Filter by completed
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(3, tasks.size());

        // Filter by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-02", "2024-01-02", null);
        assertEquals(1, tasks.size());

        // Default sorting
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals("2024-01-02", tasks.get(1).dueIso);
        assertEquals("2024-01-03", tasks.get(2).dueIso);
        assertNull(tasks.get(3).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task H", 3, "2024-04-01", "Urgent");
        Main.API.create("Task I", 1, "2024-04-02", "Normal");
        Main.API.create("Task J", 2, null, "Low");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Verify summary format and content
        String expectedSummary = "1|Task H|3|2024-04-01|false|urgent\n" +
                               "2|Task I|1|2024-04-02|false|normal\n" +
                               "3|Task J|2||false|low";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, null);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format, must be ISO yyyy-MM-dd"));

        // Valid task creation
        int id = Main.API.create("Valid Task", 3, "2024-05-01", "Valid");
        assertNotNull(id);
    }
}