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
        api.edit(id1, "Updated Task A", 4, "2024-01-15", "Updated", "Tag2");
        Main.TaskView updatedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-01-15", updatedTaskA.dueIso);
        assertEquals("tag2,updated,work,urgent", updatedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate immutability of IDs
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        api.create("Task C", 2, "2024-02-01", "Personal");
        api.create("Task D", 4, "2024-02-02", "Work");
        api.create("Task E", 1, "2024-02-03", "Personal");

        // Complete a task
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(2, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-02", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-02", null);
        assertEquals(2, dueAfterTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task F", 2, "2024-02-01", "Personal");
        api.create("Task G", 4, "2024-02-02", "Work");
        api.create("Task H", 1, "2024-02-03", "Personal");
        api.create("Task I", 4, null, "Urgent");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(4, tasks.get(0).id); // Null due date should be last
        assertEquals(2, tasks.get(1).id); // Highest priority
        assertEquals(3, tasks.get(2).id); // Next highest priority
        assertEquals(1, tasks.get(3).id); // Lowest priority

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "4|Task I|4|null|false|urgent\n2|Task G|4|2024-02-02|false|work\n3|Task H|1|2024-02-03|false|personal\n1|Task F|2|2024-02-01|false|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Validate title and tags
        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-01"));
        assertEquals("Title must not be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-01"));
        assertEquals("Title must not be null or blank", exception.getMessage());
    }
}