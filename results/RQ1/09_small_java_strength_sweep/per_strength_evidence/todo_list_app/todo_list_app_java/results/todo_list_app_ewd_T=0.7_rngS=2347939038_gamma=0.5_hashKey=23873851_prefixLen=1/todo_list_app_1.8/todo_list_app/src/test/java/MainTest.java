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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completed
        api.setCompleted(taskId1, true);

        // Verify completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);
        assertEquals("Task B", pendingTasks.get(0).title);
    }

    @Test
    public void testFiltersAndSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Low");

        // Filter and sort
        List<Main.TaskView> tasks = api.list(false, 2, 3, "work", "2024-01-10", "2024-01-01", null);
        assertEquals(2, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);

        // Default sorting: dueDate ascending (nulls last), priority descending, id ascending
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task B", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Low");

        // List tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task C|2|2024-01-09|false|low,work\n1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Valid input
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(taskId);
    }
}