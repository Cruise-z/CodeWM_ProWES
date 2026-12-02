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
        assertEquals(id1, 1);
        assertEquals(id2, 2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 2);
        assertEquals(tasks.get(0).id, 1);
        assertEquals(tasks.get(0).title, "Updated Task A");
        assertEquals(tasks.get(0).priority, 4);
        assertNotNull(tasks.get(0).dueIso);
        assertEquals(tasks.get(0).tagsCsv, "updated,work");

        // Delete task
        api.delete(id2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 1);
        assertEquals(tasks.get(0).id, 1);
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 4, "2024-02-15", "Home");

        // Set completion
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // Verify completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(completedTasks.size(), 1);
        assertEquals(completedTasks.get(0).id, 1);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(incompleteTasks.size(), 1);
        assertEquals(incompleteTasks.get(0).id, 2);
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Personal");
        api.create("Task D", 2, "2024-01-01", "Home");

        // Filter by completed (false) and tag "Work"
        List<Main.TaskView> filteredTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(filteredTasks.size(), 2);

        // Filter by priority range 3-5
        filteredTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(filteredTasks.size(), 3);

        // Filter by due date before 2024-02-15
        filteredTasks = api.list(null, null, null, null, "2024-02-14", null, null);
        assertEquals(filteredTasks.size(), 3);

        // Filter by due date after 2024-01-10
        filteredTasks = api.list(null, null, null, null, null, "2024-01-11", null);
        assertEquals(filteredTasks.size(), 2);

        // Default sort order: dueDate ascending (nulls last), priority descending, id ascending
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(allTasks.get(0).id, 4);
        assertEquals(allTasks.get(1).id, 1);
        assertEquals(allTasks.get(2).id, 3);
        assertEquals(allTasks.get(3).id, 2);
    }

    @Test
    void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Personal");
        api.create("Task D", 2, "2024-01-01", "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Expected summary
        String expectedSummary = "4|Task D|2|2024-01-01|false|home\n" +
                                "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                "3|Task C|4|2024-02-15|false|personal,work\n" +
                                "2|Task B|5||false|home";

        // Verify summary
        assertEquals(summary, expectedSummary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority Task", 6, "2024-01-10"));
        assertEquals(exception.getMessage(), "Priority must be between 1 and 5");

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertEquals(exception.getMessage(), "Invalid date format, must be ISO 8601 (yyyy-MM-dd)");

        // Valid task creation
        int id = api.create("Valid Task", 3, "2024-01-10");
        assertNotNull(id);
    }
}