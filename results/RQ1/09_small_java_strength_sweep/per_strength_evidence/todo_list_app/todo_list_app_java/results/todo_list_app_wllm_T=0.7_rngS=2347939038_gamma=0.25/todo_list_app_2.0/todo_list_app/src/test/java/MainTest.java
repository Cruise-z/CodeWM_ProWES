import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(id1, 1);
        assertEquals(id2, 2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 2);
        assertEquals(tasks.get(0).id, 1);
        assertEquals(tasks.get(0).title, "Updated Task A");
        assertEquals(tasks.get(0).priority, 4);
        assertEquals(tasks.get(0).dueIso, "2024-02-15");
        assertEquals(tasks.get(0).tagsCsv, "updated,work");

        // Delete task
        api.delete(id2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 1);
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 4, "2024-02-15", "Home");

        // Set completion
        api.setCompleted(id1, true);

        // Verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(tasks.size(), 1);
        assertEquals(tasks.get(0).id, id1);

        // Unset completion
        api.setCompleted(id1, false);

        // Verify unsetting completion
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(tasks.size(), 2);
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Updated");

        // Filter by completed
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(tasks.size(), 3);

        // Filter by tag
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(tasks.size(), 2);

        // Filter by priority range
        tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(tasks.size(), 2);

        // Filter by due bounds
        tasks = api.list(null, null, null, null, "2024-02-15", "2024-01-09", null);
        assertEquals(tasks.size(), 2);

        // Default sort order (due asc, nulls last, then priority desc, then id asc)
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.get(0).id, 1);
        assertEquals(tasks.get(1).id, 3);
        assertEquals(tasks.get(2).id, 2);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Updated");

        // Summarize tasks
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                "2|Task B|5||false|home\n" +
                                "3|Task C|4|2024-02-15|false|updated,work";
        assertEquals(summary, expectedSummary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, null);
        });
        assertEquals(exception.getMessage(), "Priority must be between 1 and 5");

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null);
        });
        assertEquals(exception.getMessage(), "Title cannot be blank");

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(tasks.size(), 0);

        api.create("Normalize Tags Task", 4, "2024-03-20", "  Work  ", "  URGENT  ");
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(tasks.size(), 1);
    }
}