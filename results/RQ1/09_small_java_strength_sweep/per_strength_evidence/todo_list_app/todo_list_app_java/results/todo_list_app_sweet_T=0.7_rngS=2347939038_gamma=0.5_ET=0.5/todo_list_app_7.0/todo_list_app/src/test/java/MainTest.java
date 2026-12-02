import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.Main.main(new String[]{}); // Bootstrap
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, " home ");

        // Validate IDs are unique and increment from 1
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal");

        // Validate edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title());
        assertEquals(4, tasks.get(0).priority());
        assertEquals("2024-02-15", tasks.get(0).dueIso());
        assertEquals("personal", tasks.get(0).tagsCsv());

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate invalid operations
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-30"));
        assertEquals("Invalid priority", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 2, "2024-02-30"));
        assertEquals("Invalid title", exception.getMessage());

        // Invalid tag
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Task", 2, "2024-02-30", "invalid-tag"));
        assertEquals("Invalid tag", exception.getMessage());

        // Immutable ID during edit
        assertEquals(id1, tasks.get(0).id());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-01", "Chores");
        api.create("Mid Priority", 3, "2024-02-02", "Shopping");
        api.create("High Priority", 5, null, "Urgent");
        api.create("Completed Task", 2, "2024-02-02", "Done");

        // Complete a task
        api.setCompleted(4, true);

        // List tasks by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List tasks by tag
        List<Main.TaskView> choresTasks = api.list(null, null, null, "chores", null, null, null);
        assertEquals(1, choresTasks.size());

        // List tasks by priority range
        List<Main.TaskView> lowToMidPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMidPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> withinBoundsTasks = api.list(null, null, null, null, "2024-02-02", "2024-02-02", null);
        assertEquals(2, withinBoundsTasks.size());

        // Validate default sorting
        List<Main.TaskView> allTasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(
                allTasksSorted.stream().map(Main.TaskView::id).collect(Collectors.toList()),
                List.of(2, 4, 1, 3)); // Sorted by due date (2024-02-02, 2024-02-02, 2024-02-01, null)

        // Validate null sort specification uses default comparator
        List<Main.TaskView> allTasksSortedBySpec = api.list(null, null, null, null, null, null, null);
        assertEquals(allTasksSorted, allTasksSortedBySpec);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-01", "Chores");
        api.create("Mid Priority", 3, "2024-02-02", "Shopping");
        api.create("High Priority", 5, null, "Urgent");
        api.complete(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Low Priority|1|2024-02-01|false|chores\n" +
                               "3|High Priority|5||false|urgent\n" +
                               "2|Mid Priority|3|2024-02-02|true|shopping";

        assertEquals(expectedSummary, summary);
    }
}