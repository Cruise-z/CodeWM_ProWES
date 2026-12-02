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
        int taskId = api.create("Task C", 4, "2024-01-11", "Personal");
        assertFalse(api.list(true, null, null, null, null, null, null).isEmpty()); // Initially incomplete
        assertTrue(api.list(false, null, null, null, null, null, null).isEmpty());  // Initially not complete

        api.setCompleted(taskId, true);

        assertFalse(api.list(false, null, null, null, null, null, null).isEmpty());  // Now not incomplete
        assertTrue(api.list(true, null, null, null, null, null, null).isEmpty());   // Now complete
    }

    @Test
    public void testFilteringTasks() {
        int taskId1 = api.create("Task D", 1, "2024-01-11", "Work");
        int taskId2 = api.create("Task E", 5, "2024-01-11", "Home", "Important");
        int taskId3 = api.create("Task F", 3, "2024-01-11");

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals(taskId1, filteredByTag.get(0).getId());

        List<Main.TaskView> filteredByPriorityRange = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, filteredByPriorityRange.size());
        assertEquals(taskId3, filteredByPriorityRange.get(0).getId());

        List<Main.TaskView> filteredByDate = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(3, filteredByDate.size());
    }

    @Test
    public void testSortingTasks() {
        int taskId1 = api.create("Task G", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task H", 1, "2024-01-11", "Home");
        int taskId3 = api.create("Task I", 5, null, "Personal");
        int taskId4 = api.create("Task J", 2, "2024-01-11");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(4, taskViews.size());
        assertEquals(taskId3, taskViews.get(0).getId());  // Null due date first
        assertEquals(taskId1, taskViews.get(1).getId());  // Priority 3
        assertEquals(taskId4, taskViews.get(2).getId());  // Priority 2
        assertEquals(taskId2, taskViews.get(3).getId());  // Priority 1
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task K", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task L", 5, "2024-01-11", "Home", "Important");
        api.setCompleted(taskId1, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("2|Task L|5|2024-01-11|false|important,home\n1|Task K|3|2024-01-11|true|work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11")); // Title cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 0, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 6, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 3, "invalid-date")); // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Task P", 3, ""));           // Date can be null
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Q", 3, "   "));         // Date can be null
        assertThrows(IllegalArgumentException.class, () -> api.create("Task R", 3, "   "));         // Date can be null

        // Tag normalization
        int taskId = api.create("Task S", 3, "2024-01-11", "   Work   ", "   Home", "   Work   ");
        List<Main.TaskView> taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
    }
}