import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final Main.API api = new Main.API();

    @BeforeEach
    public void setUp() {
        api.reset();
    }

    @Test
    public void testBasicCrudOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and sequential
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve and verify task details
        Main.TaskView taskAView = api.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(task -> task.id == id1)
                                     .findFirst()
                                     .orElseThrow(() -> new AssertionError("Task A not found"));

        assertEquals("Task A", taskAView.title);
        assertEquals(3, taskAView.priority);
        assertEquals("2024-01-10", taskAView.dueIso);
        assertEquals("home,urgent,work", taskAView.tagsCsv);

        Main.TaskView taskBView = api.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(task -> task.id == id2)
                                     .findFirst()
                                     .orElseThrow(() -> new AssertionError("Task B not found"));

        assertEquals("Task B", taskBView.title);
        assertEquals(5, taskBView.priority);
        assertNull(taskBView.dueIso);
        assertEquals("home", taskBView.tagsCsv);

        // Edit task
        api.edit(id1, "Updated Task A", 1, "2024-02-15", "Personal");

        Main.TaskView updatedTaskAView = api.list(null, null, null, null, null, null, null)
                                           .stream()
                                           .filter(task -> task.id == id1)
                                           .findFirst()
                                           .orElseThrow(() -> new AssertionError("Task A not found after edit"));

        assertEquals("Updated Task A", updatedTaskAView.title);
        assertEquals(1, updatedTaskAView.priority);
        assertEquals("2024-02-15", updatedTaskAView.dueIso);
        assertEquals("personal", updatedTaskAView.tagsCsv);

        // Delete task
        api.delete(id1);

        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(2, remainingTasks.get(0).id);
    }

    @Test
    public void testCompletionAndFiltersSorting() {
        // Create tasks
        api.create("Task C", 1, "2023-12-12", "Work");
        api.create("Task D", 5, "2023-12-13", "Home");
        api.create("Task E", 3, "2023-12-11", "Work");

        // Set completion status
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, pendingTasks.size());

        // Filter by tag
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(2, homeTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(2, highPriorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> tasksInDecember = api.list(null, null, null, null, "2023-12-13", "2023-12-11", null);
        assertEquals(3, tasksInDecember.size());

        // Default sort order
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("3|Task E|3|2023-12-11|false|work\n" +
                     "1|Task C|1|2023-12-12|false|work\n" +
                     "2|Task D|5|2023-12-13|true|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        // Validate title
        Exception exceptionTitleNull = assertThrows(IllegalArgumentException.class, () ->
            api.create(null, 1, "2023-12-12", "Work")
        );
        assertTrue(exceptionTitleNull.getMessage().contains("Title cannot be null"));

        Exception exceptionTitleBlank = assertThrows(IllegalArgumentException.class, () ->
            api.create("   ", 1, "2023-12-12", "Work")
        );
        assertTrue(exceptionTitleBlank.getMessage().contains("Title cannot be blank after trimming"));

        // Validate priority
        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task", 0, "2023-12-12", "Work")
        );
        assertTrue(exceptionPriorityLow.getMessage().contains("Priority must be between 1 and 5"));

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task", 6, "2023-12-12", "Work")
        );
        assertTrue(exceptionPriorityHigh.getMessage().contains("Priority must be between 1 and 5"));

        // Validate date
        Exception exceptionInvalidDate = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task", 1, "2023-13-12", "Work")
        );
        assertTrue(exceptionInvalidDate.getMessage().contains("Invalid date format. Expected ISO 8601 format (yyyy-MM-dd)"));

        // Validate edit
        Exception exceptionEditNotFound = assertThrows(IllegalArgumentException.class, () ->
            api.edit(999, "Nonexistent Task", 1, "2023-12-12", "Work")
        );
        assertTrue(exceptionEditNotFound.getMessage().contains("Task not found with ID: 999"));
    }

    @Test
    public void testDeterministicSummaries() {
        // Create tasks
        api.create("Task G", 2, "2023-12-12", "Work");
        api.create("Task H", 1, "2023-12-13", "Home");
        api.create("Task I", 5, "2023-12-11", "Work");

        // Summarize tasks
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("3|Task I|5|2023-12-11|false|work\n" +
                     "1|Task G|2|2023-12-12|false|work\n" +
                     "2|Task H|1|2023-12-13|false|home", summary);
    }
}