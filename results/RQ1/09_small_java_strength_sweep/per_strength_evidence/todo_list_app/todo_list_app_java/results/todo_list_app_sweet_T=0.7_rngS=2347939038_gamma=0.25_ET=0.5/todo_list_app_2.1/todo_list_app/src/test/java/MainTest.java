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
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work", "Updated Urgent");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("updated work,updated urgent", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(id2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set completion
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // Verify completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task B", incompleteTasks.get(0).title);
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-15", "Work");
        api.create("Task D", 4, "2024-01-12", "Personal");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(3, priority2To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeJanuary14Tasks = api.list(null, null, null, null, "2024-01-14", null, null);
        assertEquals(2, dueBeforeJanuary14Tasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task D", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task C", sortedTasks.get(2).title);
        assertNull(sortedTasks.get(3).dueIso);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertEquals("Title cannot be blank", exception.getMessage());
    }
}