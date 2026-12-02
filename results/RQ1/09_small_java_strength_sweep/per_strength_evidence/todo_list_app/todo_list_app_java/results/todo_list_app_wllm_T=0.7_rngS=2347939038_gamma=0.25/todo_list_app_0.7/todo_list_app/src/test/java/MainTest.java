import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertNotEquals(id1, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag");
        Main.TaskView updatedTaskA = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task A not found after update"));

        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("updatedtag", updatedTaskA.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        List<Main.TaskView> tasksAfterDelete = Main.API.list(null, null, null, null, null, null, null);
        assertFalse(tasksAfterDelete.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("   ", 3, null, "Tag");
        });
        assertEquals("Title cannot be null or empty", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date", "Tag");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format, expected ISO yyyy-MM-dd"));

        // Valid task creation
        int validId = Main.API.create("Valid Task", 2, "2024-01-01", "Tag1", "Tag2");
        assertNotNull(validId);
    }

    @Test
    public void testFilteringAndSorting() {
        Main.API.create("Task 1", 3, "2024-01-15", "Work");
        Main.API.create("Task 2", 5, null, "Home");
        Main.API.create("Task 3", 2, "2024-01-10", "Work");
        Main.API.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBefore15 = Main.API.list(false, null, null, null, "2024-01-15", null, null);
        assertEquals(3, dueBefore15.size());

        // Default sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // 2024-01-10
        assertEquals(1, sortedTasks.get(1).id); // 2024-01-15
        assertEquals(2, sortedTasks.get(2).id); // No due date
    }

    @Test
    public void testSummarize() {
        Main.API.create("Summary Task 1", 3, "2024-01-15", "Work");
        Main.API.create("Summary Task 2", 5, null, "Home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Summary Task 1|3|2024-01-15|pending|work\n" +
                               "2|Summary Task 2|5||done|home";
        assertEquals(expectedSummary, summary);
    }
}