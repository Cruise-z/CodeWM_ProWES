import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify created tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-10", "Updated", "Workshop");
        Main.TaskView updatedTask = tasks.stream()
                                         .filter(task -> task.id == id1)
                                         .findFirst()
                                         .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("updated,workshop,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Null or blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task X", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task Y", 5, "2024-01-15", "Home");
        api.create("Task Z", 2, "2024-01-20", "Work", "Personal");

        // Filter by completed
        api.setCompleted(1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTagTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTagTasks.size());
        assertEquals(3, workTagTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 3, 5, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(2, priorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals(2, dueBoundTasks.get(0).id);

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(1, sortedTasks.get(0).id); // Completed task first
        assertEquals(2, sortedTasks.get(1).id); // Priority 5
        assertEquals(3, sortedTasks.get(2).id); // Priority 3
    }

    @Test
    public void testSummarization() {
        // Create tasks
        api.create("Task X", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task Y", 5, "2024-01-15", "Home");
        api.create("Task Z", 2, "2024-01-20", "Work", "Personal");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task X|3|2024-01-10|false|urgent,work\n" +
                               "2|Task Y|5|2024-01-15|false|home\n" +
                               "3|Task Z|2|2024-01-20|false|personal,work";
        assertEquals(expectedSummary, summary);
    }
}