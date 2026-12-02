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
    void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertNotEquals(taskId1, taskId2);

        // Edit a task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Delete a task
        api.delete(taskId2);

        // Validate task deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).getTitle());
        assertEquals(4, tasks.get(0).getPriority());
        assertEquals("2024-02-15", tasks.get(0).getDueIso());
        assertEquals("important,personal", tasks.get(0).getTagsCsv());

        // Validate invalid operations
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Non-existent Task", 3, "2024-01-10"));
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-15", "Home");
        api.create("Task C", 2, null, "Personal");

        // Set completion state
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).getTitle());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task B", dueTasks.get(0).getTitle());

        // Default sort order: due asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task C", sortedTasks.get(0).getTitle()); // Null due date, highest priority
        assertEquals("Task A", sortedTasks.get(1).getTitle()); // Earliest due date
        assertEquals("Task B", sortedTasks.get(2).getTitle()); // Latest due date
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-15", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                 "3|Task C|2|2024-01-15|false|personal\n" +
                                 "2|Task B|5|null|false|home";

        assertEquals(expectedSummary, summary);
    }
}