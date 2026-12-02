import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incremental
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 2, "2024-02-15", "UpdatedWork");
        Main.Task updatedTaskA = api.repository.findById(id1).get();
        assertEquals("Updated Task A", updatedTaskA.getTitle());
        assertEquals(2, updatedTaskA.getPriority());
        assertEquals(Main.Validator.DATE_FORMATTER.parse("2024-02-15"), updatedTaskA.getDueDate());
        assertTrue(updatedTaskA.getTags().contains("updatedwork"));

        // Delete task
        api.delete(id2);
        assertFalse(api.repository.findById(id2).isPresent());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-11"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2024-01-12"));
        assertEquals("Invalid title", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 2, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage().substring(0, 19)); // Truncated since exception has stack trace details

        // Validate tag normalization
        id1 = api.create("Normalize Tags Task", 4, "2024-02-20", " Tag1 ", " tag1 ");
        Main.Task normalizedTagsTask = api.repository.findById(id1).get();
        assertEquals(1, normalizedTagsTask.getTags().size());
        assertTrue(normalizedTagsTask.getTags().contains("tag1"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Low Priority Home Task", 1, "2024-02-25", "Home");
        api.create("High Priority Work Task", 5, "2024-02-24", "Work");
        api.create("Completed Home Task", 2, "2024-02-25", "Home");
        api.setCompleted(3, true);

        // List with no filters
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Home Task", completedTasks.get(0).title);

        // List tasks by tag
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(2, homeTasks.size());

        // List tasks by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> filteredByDate = api.list(null, null, null, null, "2024-02-25", "2024-02-25", null);
        assertEquals(2, filteredByDate.size());

        // List and sort tasks
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Low Priority Home Task", sortedTasks.get(0).title); // due date earlier
        assertEquals("Completed Home Task", sortedTasks.get(1).title); // same due date, lower priority
        assertEquals("High Priority Work Task", sortedTasks.get(2).title); // higher priority

        // List and sort with custom sort specification
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "custom");
        assertEquals("Low Priority Home Task", customSortedTasks.get(0).title); // same due date, lower priority
        assertEquals("Completed Home Task", customSortedTasks.get(1).title); // higher priority
        assertEquals("High Priority Work Task", customSortedTasks.get(2).title); // same due date, lower priority
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Summary Task 1", 4, "2024-02-28", "Tag1");
        api.create("Summary Task 2", 2, null, "Tag2");
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Summary Task 1|4|2024-02-28||tag1\n2|Summary Task 2|2||done|tag2";
        assertEquals(expectedSummary, summary);
    }
}