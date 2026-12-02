
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A should exist");
        assertNotNull(api.findById(id2).orElse(null), "Task B should exist");

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A should exist with correct updates");

        // Delete task
        api.delete(id2);
        assertNull(api.findById(id2).orElse(null), "Task B should be deleted");
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-31"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-31"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 4, "invalid-date"));
        assertEquals("Invalid date format, expected ISO YYYY-MM-DD", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-02-20", "Work", "Urgent");
        int id2 = api.create("Task B", 4, "2024-02-25", "Home", "Normal");
        int id3 = api.create("Task C", 5, null, "Chore");

        // Mark as completed
        api.setCompleted(id2, true);

        // Verify completion
        assertTrue(api.findById(id2).orElseThrow().isCompleted(), "Task B should be marked as completed");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "Only one task should be completed");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size(), "Only one task with tag Work");

        // Filter by priority range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4Tasks.size(), "Only one task with priority 4");

        // Filter by date bounds
        List<Main.TaskView> datedTasks = api.list(null, null, null, null, "2024-02-31", "2024-02-19", null);
        assertEquals(1, datedTasks.size(), "Only one task with due date within range");
    }

    @Test
    public void testSorting() {
        // Create tasks
        int id1 = api.create("Task A", 4, "2024-02-20");
        int id2 = api.create("Task B", 4, "2024-02-25");
        int id3 = api.create("Task C", 4, null);
        int id4 = api.create("Task D", 4, "2024-02-20");

        // List tasks sorted by default ordering
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id3, tasks.get(0).getId(), "Null due date should come first");
        assertEquals(id1, tasks.get(1).getId(), "Equal due dates, sort by priority desc");
        assertEquals(id4, tasks.get(2).getId(), "Equal due dates, sort by priority desc");
        assertEquals(id2, tasks.get(3).getId(), "Equal due dates, sort by priority desc");
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int id1 = api.create("Task A", 4, "2024-02-20");
        int id2 = api.create("Task B", 4, "2024-02-25");
        int id3 = api.create("Task C", 4, null);

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary format
        String expectedSummary = 
              String.format("%d|Task C|4|null|false|\n" +
                            "%d|Task A|4|2024-02-20|false|\n" +
                            "%d|Task B|4|2024-02-25|false|", id3, id1, id2);

        assertEquals(expectedSummary, summary, "Summary string does not match expected output");
    }
}