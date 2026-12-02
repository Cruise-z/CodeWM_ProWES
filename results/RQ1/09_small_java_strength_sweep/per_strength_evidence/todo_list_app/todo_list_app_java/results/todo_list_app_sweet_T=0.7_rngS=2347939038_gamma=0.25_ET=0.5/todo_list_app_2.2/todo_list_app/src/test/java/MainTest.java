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
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Updated Task A") && task.priority == 4));

        // Delete task
        Main.API.delete(id2);

        // Verify deletion
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 0, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format, must be ISO yyyy-MM-dd"));

        // Test tag normalization
        int id = Main.API.create("Normalize Tags", 3, "2024-01-10", "  Work  ", "Urgent", " work ");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).tagsCsv.equals("urgent,work"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-01-09", "Home");
        Main.API.create("Task C", 2, null, "Work");

        // Filter by completed
        Main.API.setCompleted(2, true);
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasks.size());

        // Filter by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-10", "2024-01-09", null);
        assertEquals(2, tasks.size());

        // Default sorting
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertNull(tasks.get(2).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-01-09", "Home");
        Main.API.create("Task C", 2, null, "Work");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Verify summary
        String expectedSummary = "2|Task B|5|2024-01-09|false|home\n" +
                               "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "3|Task C|2||false|work";
        assertEquals(expectedSummary, summary);
    }
}