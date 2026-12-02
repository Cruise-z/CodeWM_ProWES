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
        List<Main.TaskView> priorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals(2, dueBoundTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-09", "Home");
        api.create("Task C", 5, null, "Work", "Housework");
        api.create("Task D", 5, "2024-01-09", "Work");

        // List tasks to check sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("2024-01-09", tasks.get(1).dueIso);
        assertEquals("", tasks.get(2).dueIso);
        assertEquals("2024-01-10", tasks.get(3).dueIso);

        // Verify priority descending order for tasks on the same due date
        assertEquals(5, tasks.get(0).priority);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(5, tasks.get(3).priority);

        // Verify id ascending order for tasks on the same due and priority
        assertEquals(2, tasks.get(0).id);
        assertEquals(4, tasks.get(1).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Work", "Housework");
        api.create("Task D", 5, "2024-01-09", "Work");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "3|Task A|3|2024-01-10|false|work,urgent\n" +
            "4|Task D|5|2024-01-09|false|work\n" +
            "5|Task C|5|2024-01-09|false|work,housework\n" +
            "2|Task B|5||false|home";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}