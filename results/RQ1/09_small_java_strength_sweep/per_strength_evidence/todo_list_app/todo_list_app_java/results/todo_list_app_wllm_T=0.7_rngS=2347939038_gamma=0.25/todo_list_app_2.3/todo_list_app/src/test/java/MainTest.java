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
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-10", editedTask.dueIso);
        assertEquals("updated,workshop", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify deletion
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    void testCompletionToggle() {
        int id1 = api.create("Task A", 3, "2024-01-10");
        int id2 = api.create("Task B", 5, null);

        // Set completion
        api.setCompleted(id1, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Verify uncompleted task remains uncompleted
        Main.TaskView uncompletedTask = api.list(null, null, null, null, null, null, null).get(1);
        assertFalse(uncompletedTask.completed);

        // Filter completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter uncompleted tasks
        List<Main.TaskView> uncompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, uncompletedTasks.size());
    }

    @Test
    void testFiltering() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority3To4Tasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, priority3To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueInFebruaryTasks = api.list(null, null, null, null, "2024-02-31", "2024-02-01", null);
        assertEquals(2, dueInFebruaryTasks.size());

        // Combine filters
        List<Main.TaskView> filteredTasks = api.list(null, 4, 4, "work", "2024-02-31", "2024-02-01", null);
        assertEquals(1, filteredTasks.size());
    }

    @Test
    void testSorting() {
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 5, null);
        api.create("Task C", 4, "2024-02-15");

        // Default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);

        // Sorting by priority range
        List<Main.TaskView> prioritySortedTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals("Task C", prioritySortedTasks.get(0).title);
        assertEquals("Task A", prioritySortedTasks.get(1).title);
        assertEquals("Task B", prioritySortedTasks.get(2).title);
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "2|Task B|5||false|\n1|Task A|3|2024-01-10|false|work\n3|Task C|4|2024-02-15|false|work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 3, "invalid-date"));
        assertEquals("Invalid date format, must be ISO 8601 (yyyy-MM-dd)", exception.getMessage());

        // Valid task creation
        int id = api.create("Valid Task", 3, "2024-01-10");
        assertNotNull(api.findById(id));
    }
}