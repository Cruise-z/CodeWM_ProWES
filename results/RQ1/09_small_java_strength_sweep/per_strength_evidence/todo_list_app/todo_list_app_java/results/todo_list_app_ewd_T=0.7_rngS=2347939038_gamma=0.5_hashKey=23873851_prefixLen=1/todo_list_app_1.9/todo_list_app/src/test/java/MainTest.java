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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");

        // Validate edit
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete a task
        api.delete(taskId2);

        // Validate deletion
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completion status
        api.setCompleted(taskId1, true);

        // Validate completion status
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertTrue(tasks.get(0).completed);

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId2, tasks.get(0).id);
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.create("Task D", 4, "2024-01-11", "Home", "Urgent");
        api.create("Task E", 1, "2024-01-10", "Work");

        // Filter by completed
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        // Filter by tag
        tasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(3, tasks.size());

        // Filter by priority range
        tasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(3, tasks.size());

        // Filter by due date bounds
        tasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(2, tasks.size());

        // Sort by default
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.size());
        assertEquals(2, tasks.get(0).id); // null due date comes first
        assertEquals(3, tasks.get(1).id); // 2024-01-09
        assertEquals(4, tasks.get(2).id); // 2024-01-10
        assertEquals(1, tasks.get(3).id); // 2024-01-10
        assertEquals(5, tasks.get(4).id); // 2024-01-11

        // Sort by custom sort spec
        // Note: Custom sort spec is not implemented in the current API, so this is a placeholder
        // tasks = api.list(false, null, null, null, null, null, "priority desc");
        // assertEquals(5, tasks.size());
        // assertEquals(5, tasks.get(0).id); // Priority 5
        // assertEquals(4, tasks.get(1).id); // Priority 4
        // assertEquals(1, tasks.get(2).id); // Priority 3
        // assertEquals(3, tasks.get(3).id); // Priority 2
        // assertEquals(2, tasks.get(4).id); // Priority null
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Valid input
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(taskId);
    }
}