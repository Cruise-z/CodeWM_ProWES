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
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work", "Updated Urgent");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Updated Task A|4|2024-02-15|false|updated work,updated urgent", api.summarize(tasks));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Updated Task A|4|2024-02-15|false|updated work,updated urgent", api.summarize(tasks));
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set completion
        api.setCompleted(id1, true);
        api.setCompleted(id2, true);

        // Verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|true|work\n2|Task B|5||true|home", api.summarize(tasks));
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-01-15", "Work", "Important");
        api.create("Task D", 2, "2024-01-20", "Home");

        // Filter and sort
        List<Main.TaskView> tasks = api.list(null, 3, 5, "work", "2024-01-31", "2024-01-01", null);
        assertEquals("1|Task A|3|2024-01-10|false|work\n3|Task C|4|2024-01-15|false|important,work", api.summarize(tasks));
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage());

        // Valid task
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(id);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5||false|home", api.summarize(tasks));
    }
}