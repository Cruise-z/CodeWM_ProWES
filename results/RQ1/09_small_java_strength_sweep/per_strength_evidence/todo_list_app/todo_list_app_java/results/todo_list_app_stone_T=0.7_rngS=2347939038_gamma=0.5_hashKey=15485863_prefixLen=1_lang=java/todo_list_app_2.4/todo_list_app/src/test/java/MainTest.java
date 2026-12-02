import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API();
        api.reset(); // Ensure a clean state
    }

    @Test
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ID immutability
        assertEquals(taskId1, 1);
        assertEquals(taskId2, 2);

        // Validate creation with normalization
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("work,urgent", tasks.get(0).tagsCsv);
        assertEquals("home", tasks.get(1).tagsCsv);

        // Attempt to create with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11", "Invalid"));

        // Attempt to create with invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Invalid"));

        // Attempt to create with blank title
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Invalid"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Personal");
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("personal,work", tasks.get(0).tagsCsv);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Toggle completion
        api.setCompleted(1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(2, highPriorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-01", null);
        assertEquals(1, dueTasks.size());
        assertEquals(1, dueTasks.get(0).id);

        // Default sort order: due asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(2, sortedTasks.get(0).id); // Null due date should come first
        assertEquals(1, sortedTasks.get(1).id); // Lower priority comes second
    }

    @Test
    public void testSummarizer() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home";
        assertEquals(expectedSummary, summary);

        // Toggle completion and summarize again
        api.setCompleted(1, true);
        tasks = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        expectedSummary = "2|Task B|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }
}