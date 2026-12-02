import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        // List tasks with filtering
        List<Main.TaskView> filteredTasks = api.list(null, 4, 5, "home", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(id2, filteredTasks.get(0).id);
    }

    @Test
    public void testEditAndDeleteTasks() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "Personal");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "UpdatedTag");

        // Retrieve the updated task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-20", tasks.get(0).dueIso);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);

        // Delete the task
        api.delete(id);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2024-01-10");
        int id2 = api.create("Task 2", 2, null);

        // Set completion status
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);
        assertTrue(completedTasks.get(0).completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id2, incompleteTasks.get(0).id);
        assertFalse(incompleteTasks.get(0).completed);
    }

    @Test
    public void testFilterByPriorityAndDueDate() {
        // Create tasks
        api.create("Task 1", 5, "2024-01-15");
        api.create("Task 2", 3, "2024-02-20");
        api.create("Task 3", 2, "2024-01-10");

        // Filter by priority range and due date bounds
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, "2024-02-20", "2024-01-01", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 2", filteredTasks.get(0).title);
        assertEquals(3, filteredTasks.get(0).priority);
        assertEquals("2024-02-20", filteredTasks.get(0).dueIso);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-15");
        api.create("Task B", 5, "2024-02-20");
        api.create("Task C", 2, null);
        api.create("Task D", 2, "2024-01-10");

        // List tasks and check sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("2024-01-15", tasks.get(1).dueIso);
        assertEquals(null, tasks.get(2).dueIso);
        assertEquals("2024-02-20", tasks.get(3).dueIso);

        // Check final sorting by priority and id
        assertEquals("Task D", tasks.get(2).title);
        assertEquals("Task C", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task A|3|2024-01-10|false|work%n%d|Task B|5|null|false|home", id1, id2);

        // Assertion
        assertEquals(expectedSummary.trim(), summary);
    }

    @Test
    public void testValidationFailures() {
        // Attempt to create tasks with invalid data
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 2, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Updated Title", 6, "2024-02-20"));
    }
}