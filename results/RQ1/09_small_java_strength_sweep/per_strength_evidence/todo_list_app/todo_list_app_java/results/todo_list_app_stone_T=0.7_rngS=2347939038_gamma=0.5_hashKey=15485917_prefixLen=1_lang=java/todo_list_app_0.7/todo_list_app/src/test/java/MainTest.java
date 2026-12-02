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
        Main.API.create("Task F", 3, "2024-01-15", "Work", "Urgent");
        Main.API.create("Task G", 5, "2024-02-20", "Home");
        Main.API.create("Task H", 1, "2024-01-10", "Work", "Routine");

        // Filter by completed
        Main.API.setCompleted(1, true);
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);

        // Filter by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(3, tasks.size());

        // Sort tasks
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(3, tasks.get(0).id); // Task H, due 2024-01-10
        assertEquals(1, tasks.get(1).id); // Task F, due 2024-01-15
        assertEquals(2, tasks.get(2).id); // Task G, due 2024-02-20
    }

    @Test
    public void testSummarizer() {
        // Create tasks
        Main.API.create("Task I", 3, "2024-01-15", "Work", "Urgent");
        Main.API.create("Task J", 5, null, "Home");

        // Retrieve tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task I|3|2024-01-15|false|urgent,work\n" +
                                 "2|Task J|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }
}