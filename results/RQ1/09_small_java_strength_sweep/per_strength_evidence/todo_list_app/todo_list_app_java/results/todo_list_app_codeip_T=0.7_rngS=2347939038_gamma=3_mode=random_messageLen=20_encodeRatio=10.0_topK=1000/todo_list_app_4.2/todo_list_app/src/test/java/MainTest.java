import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    // Initialize the application before each test
    @BeforeEach
    public void setUp() {
        Main.API.reset();
        Main.main(new String[0]);
    }

    // Test basic runtime entry behavior
    @Test
    public void testRuntimeEntryPoint() {
        // Since the main method is just a no-op, we're checking that no exception is thrown.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    // Test create, edit, delete with validation and id immutability
    @Test
    public void testCrudOperationsWithValidation() {
        // Create tasks with valid data
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);
        assertEquals("task a", Main.API.list(null, null, null, null, null, null, null).get(0).getTitle());

        // Attempt to create a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task B", 6, null));

        // Attempt to create a task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task B", 5, "invalid-date"));

        // Edit task with valid data
        Main.API.edit(taskId1, "Task AA", 4, "2024-02-10", "Workshop");
        assertEquals("task aa", Main.API.list(null, null, null, null, null, null, null).get(0).getTitle());
        assertEquals("workshop", Main.API.list(null, null, null, null, null, null, null).get(0).getTagsCsv());

        // Attempt to edit a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> Main.API.edit(taskId1, "Task AA", 7, null));

        // Delete task and verify it's gone
        Main.API.delete(taskId1);
        assertTrue(Main.API.list(null, null, null, null, null, null, null).isEmpty());
    }

    // Test completion toggle and filtering by completed, tag, priority, due bounds
    @Test
    public void testFiltersAndCompletion() {
        // Create tasks for testing
        Main.API.create("Task X", 3, "2024-03-10", "Workshop");
        Main.API.create("Task Y", 5, null, "Home");
        Main.API.setCompleted(1, true);

        // List all incomplete tasks with priority >= 3
        List<Main.TaskView> filteredTasks1 = Main.API.list(false, 3, null, null, null, null, null);
        assertEquals(1, filteredTasks1.size());
        assertEquals("task x", filteredTasks1.get(0).getTitle());

        // List all completed tasks with due date <= 2024-03-10 and tagged "Workshop"
        List<Main.TaskView> filteredTasks2 = Main.API.list(true, null, null, "Workshop", "2024-03-10", null, null);
        assertEquals(1, filteredTasks2.size());
        assertEquals("task x", filteredTasks2.get(0).getTitle());

        // List all tasks with due date >= today and tagged "Home"
        // Since the due date is null, we should get all home tasks irrespective of date
        List<Main.TaskView> filteredTasks3 = Main.API.list(null, null, null, "Home", null, null, null);
        assertEquals(1, filteredTasks3.size());
        assertEquals("task y", filteredTasks3.get(0).getTitle());
    }

    // Test deterministic sorting (due asc, nulls last; then priority desc; then id asc)
    @Test
    public void testDefaultSort() {
        // Create tasks for testing
        Main.API.create("Task Alpha", 3, "2024-05-10", "AlphaTag");
        Main.API.create("Task Beta", 5, null, "BetaTag");
        Main.API.create("Task Gamma", 5, "2024-05-10", "GammaTag");

        // List all tasks with default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);

        // Expected order: Task Gamma, Task Beta, Task Alpha (due date, priority, then id)
        assertEquals("task gamma", sortedTasks.get(0).getTitle());
        assertEquals("task beta", sortedTasks.get(1).getTitle());
        assertEquals("task alpha", sortedTasks.get(2).getTitle());
    }

    // Test deterministic summarize string format and stability across runs
    @Test
    public void testSummarize() {
        // Create tasks for testing
        Main.API.create("Task Delta", 2, "2024-07-10", "DeltaTag");
        Main.API.setCompleted(1, true);
        Main.API.create("Task Echo", 1, null);

        // List all tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Expected summarized string format
        String expectedSummary1 = String.format("1|task delta|2|%s|true|deltatag%n2|task echo|1||false|", DATE_FORMATTER.format(LocalDate.of(2024, 7, 10)));
        assertEquals(expectedSummary1.strip(), Main.API.summarize(tasks));
    }
}