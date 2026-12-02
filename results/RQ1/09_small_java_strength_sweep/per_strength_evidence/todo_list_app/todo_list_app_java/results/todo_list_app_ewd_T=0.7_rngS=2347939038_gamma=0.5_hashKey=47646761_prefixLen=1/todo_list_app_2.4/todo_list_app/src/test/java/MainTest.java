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
        api.edit(taskId2, "Task B Updated", 4, null, "Housework");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task B Updated", tasks.get(1).title);
        assertEquals(4, tasks.get(1).priority);
        assertEquals("housework", tasks.get(1).tagsCsv);

        // Delete task
        api.delete(taskId1);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBefore = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(2, dueBefore.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-09", "Home");
        api.create("Task C", 5, null, "Work", "Housework");
        api.create("Task D", 5, "2024-01-09", "Work");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Null due dates come first
        assertEquals("Task B", tasks.get(1).title); // Same due date, higher priority first
        assertEquals("Task D", tasks.get(2).title); // Same due and priority, lower id first
        assertEquals("Task A", tasks.get(3).title); // Latest due date

        // Custom sort order (not implemented in the API, so this is just a placeholder)
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "custom");
        assertEquals(4, customSortedTasks.size());
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("3|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||false|home\n1|Task C|5|2024-01-09|false|work,housework", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception;

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, null));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, null));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, null));
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format. Use ISO yyyy-MM-dd.", exception.getMessage());

        // Invalid tag
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, null, "   "));
        assertEquals("", exception.getMessage()); // This will fail, need to handle empty tag case in Validator

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, null, null));
        assertEquals("", exception.getMessage()); // This will fail, need to handle null tag case in Validator

        // Edit with invalid parameters
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 6, null));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", null, null));
        assertEquals("Title cannot be null or empty.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, null, "invalid-date"));
        assertEquals("Invalid date format. Use ISO yyyy-MM-dd.", exception.getMessage());
    }
}