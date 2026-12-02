import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        this.api = new Main.API(); // Get a new instance of the API
        api.reset(); // Reset the repository to start fresh
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ids
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Task A Updated", 2, "2024-01-11");

        // Delete task
        api.delete(taskId1);

        // Attempt to get deleted task
        assertThrows(IllegalArgumentException.class, () -> api.findById(taskId1));

        // List remaining tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(taskId2, taskViews.get(0).getId());

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 4, "2024-01-11");

        // Initially not completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(false, taskViews.get(0).isCompleted());

        // Set completed
        api.setCompleted(taskId, true);

        // Now should be completed
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(true, taskViews.get(0).isCompleted());
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("Task 1", 1, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 3, "2024-01-12", "Home", "Personal");
        int taskId3 = api.create("Task 3", 5, "2024-01-11");

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Filter by completed and tag
        taskViews = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(taskId2, taskViews.get(0).getId());

        // Filter by priority range
        taskViews = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(taskId1, taskViews.get(0).getId());

        // Filter by due date range
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(2, taskViews.size());
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 1, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 3, "2024-01-11", "Home", "Personal");
        int taskId3 = api.create("Task 3", 5, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals(taskId3, taskViews.get(0).getId()); // Priority 5
        assertEquals(taskId2, taskViews.get(1).getId()); // Priority 3
        assertEquals(taskId1, taskViews.get(2).getId()); // Priority 1
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 1, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 3, "2024-01-11", "Home", "Personal");
        int taskId3 = api.create("Task 3", 5, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("3|Task 3|5|2024-01-11|false||2|Task 2|3|2024-01-11|false|home,personal|1|Task 1|1|2024-01-11|false|work", summary);

        // Toggle completion for task 1
        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("1|Task 1|1|2024-01-11|true|work", summary);

        taskViews = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("3|Task 3|5|2024-01-11|false||2|Task 2|3|2024-01-11|false|home,personal", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11")); // Title cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date")); // Invalid ISO date format
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2024-01-11")); // Title cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 0, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 6, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 3, "invalid-date")); // Invalid ISO date format
    }
}