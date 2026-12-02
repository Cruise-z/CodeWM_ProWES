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

        // Assert deterministic id immutability
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt invalid priority/title/date/tag normalization
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 6, "invalid-date", "Invalid Tag"));
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format"));

        // Edit and delete tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-02-15", "Updated Tag");
        api.delete(taskId2);

        // Verify edits and deletions
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).getTitle());
        assertEquals(2, tasks.get(0).getPriority());
        assertEquals("2024-02-15", tasks.get(0).getDueIso());
        assertEquals("updated tag", tasks.get(0).getTagsCsv());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 4, "2024-01-20", "Personal");
        api.create("Task D", 2, "2024-02-25", "Work");
        api.create("Task E", 5, "2024-02-25", "Home");
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertTrue(workTasks.get(0).getTagsCsv().contains("work"));

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-25", "2024-02-25", null);
        assertEquals(2, dueTasks.size());

        // Default sort order (due asc, nulls last; then priority desc; then id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-20", sortedTasks.get(0).getDueIso());
        assertEquals("2024-02-25", sortedTasks.get(1).getDueIso());
        assertEquals("2024-02-25", sortedTasks.get(2).getDueIso());
        assertEquals(2, sortedTasks.get(0).getPriority());
        assertEquals(5, sortedTasks.get(1).getPriority());
        assertEquals(4, sortedTasks.get(2).getPriority());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 1, "2024-01-15", "Shopping", "Important");
        api.create("Task G", 3, null, "Travel");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task F|1|2024-01-15|false|important,shopping\n" +
                                 "2|Task G|3|null|false|travel";
        assertEquals(expectedSummary, summary);
    }
}