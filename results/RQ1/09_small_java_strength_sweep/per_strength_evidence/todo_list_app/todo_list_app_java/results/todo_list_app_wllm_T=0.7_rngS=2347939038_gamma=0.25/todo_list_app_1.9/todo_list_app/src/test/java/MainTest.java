import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-10", "Updated", "Workshop");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("updated,workshop", updatedTask.tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate id immutability
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Null or empty title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    void testCompletionAndFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Home");

        // Set completion
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority3Tasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, priority3Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(2, dueBeforeTasks.size());

        // Filter by multiple criteria
        List<Main.TaskView> filteredTasks = api.list(false, 4, 5, "home", "2024-02-15", "2024-02-15", null);
        assertEquals(1, filteredTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Home");
        api.create("Task D", 4, "2024-02-15", "Home");

        // List with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Task B|5||true|home", api.summarize(sortedTasks));

        // List with custom sorting (default in this case)
        sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Task B|5||true|home", api.summarize(sortedTasks));
    }

    @Test
    void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }
}