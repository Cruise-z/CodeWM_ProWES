import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCrudOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId2, "Task BB", 4, "2024-01-15", "Housework");

        // Verify edit
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task BB", taskViews.get(1).getTitle());
        assertEquals(4, taskViews.get(1).getPriority());
        assertEquals("2024-01-15", taskViews.get(1).getDueIso());
        assertEquals("housework", taskViews.get(1).getTagsCsv());

        // Delete task
        api.delete(taskId1);

        // Verify deletion
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 2, null, "Work", "Personal");

        // Set completion
        api.setCompleted(taskId2, true);

        // Verify completion
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertTrue(taskViews.get(0).isCompleted());

        // Filter by tag
        taskViews = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).getTitle());
        assertEquals("Task C", taskViews.get(1).getTitle());

        // Filter by priority range
        taskViews = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).getTitle());
        assertEquals("Task C", taskViews.get(1).getTitle());

        // Filter by due bounds
        taskViews = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(1, taskViews.size());
        assertEquals("Task B", taskViews.get(0).getTitle());
    }

    @Test
    public void testSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 2, null, "Work", "Personal");

        // List tasks to check sorting
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals("Task B", taskViews.get(0).getTitle()); // Earlier due date
        assertEquals("Task A", taskViews.get(1).getTitle()); // Same due date, higher priority
        assertEquals("Task C", taskViews.get(2).getTitle()); // Null due date, lowest priority

        // Verify summary format
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5|2024-01-09|false|home\n1|Task A|3|2024-01-10|false|work,urgent\n3|Task C|2|null|false|work,personal", summary);
    }

    @Test
    public void testValidationFailures() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 6, "2024-01-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Invalid");
        });
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        // Invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Y", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Invalid tag normalization
        exception = assertThrows(NullPointerException.class, () -> {
            api.create("Task Z", 3, "2024-01-01", (String[]) null);
        });
        assertNotNull(exception.getMessage());

        // Invalid edit of non-existing task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Non Existing", 5, "2024-01-01", "Invalid");
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        // Invalid delete of non-existing task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());

        // Invalid update of non-existing task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with id 999 does not exist.", exception.getMessage());
    }
}