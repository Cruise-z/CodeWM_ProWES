import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset the API to a clean state before each test
    }

    @Test
    public void testCreateEditDeleteTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1, "First task should have ID 1");
        assertEquals(2, taskId2, "Second task should have ID 2");

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Updated Tag");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate task details
        assertEquals(2, tasks.size(), "There should be two tasks");
        assertEquals("Updated Task A", tasks.get(0).title, "First task title should be updated");
        assertEquals(2, tasks.get(0).priority, "First task priority should be updated");
        assertEquals("2024-02-10", tasks.get(0).dueIso, "First task due date should be updated");
        assertEquals("updated tag", tasks.get(0).tagsCsv, "First task tags should be updated");

        // Delete a task
        api.delete(taskId1);
        tasks = api.list(null, null, null, null, null, null, null);

        // Validate remaining task
        assertEquals(1, tasks.size(), "Only one task should remain");
        assertEquals("Task B", tasks.get(0).title, "Remaining task should be Task B");
    }

    @Test
    public void testValidationRules() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, null, "Invalid");
        });

        // Empty title
        assertThrows(IllegalArgumentException.class, () -> {
            api.create(" ", 3, null, "Invalid");
        });

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "2024-13-10", "Invalid");
        });
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-02-15", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate default sort order
        assertEquals(3, tasks.size(), "There should be three tasks");
        assertEquals("Task B", tasks.get(0).title, "First task should be Task B (no due date)");
        assertEquals("Task A", tasks.get(1).title, "Second task should be Task A (earlier due date)");
        assertEquals("Task C", tasks.get(2).title, "Third task should be Task C (later due date)");

        // Filter by completed status
        api.setCompleted(2, true);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size(), "Only two incomplete tasks should remain");

        // Filter by tag
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size(), "Only two tasks tagged with 'work' should be listed");

        // Filter by priority range
        tasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, tasks.size(), "Only two tasks within priority range 2-3 should be listed");

        // Filter by due bounds
        tasks = api.list(null, null, null, null, "2024-01-15", "2024-02-15", null);
        assertEquals(2, tasks.size(), "Only two tasks within due bounds should be listed");
    }

    @Test
    public void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10||work,urgent\n2|Task B|5||done|home";

        // Validate summary
        assertEquals(expectedSummary, summary, "Summary should match expected output");
    }
}