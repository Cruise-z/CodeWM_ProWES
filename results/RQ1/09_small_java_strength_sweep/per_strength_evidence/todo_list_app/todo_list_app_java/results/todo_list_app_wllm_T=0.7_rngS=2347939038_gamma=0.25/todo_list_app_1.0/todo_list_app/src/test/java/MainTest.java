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
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date", "Tag");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Valid task creation
        int id = Main.API.create("Valid Task", 3, "2024-01-10", "ValidTag");
        assertNotNull(id);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task C", 1, "2024-01-10", "Work");
        Main.API.create("Task D", 2, "2024-02-20", "Home");
        Main.API.create("Task E", 3, null, "Work");
        Main.API.create("Task F", 4, "2024-01-15", "Personal");
        Main.API.create("Task G", 5, "2024-01-10", "Work");

        // Filter by completed
        Main.API.setCompleted(1, true);
        Main.API.setCompleted(2, true);

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(3, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(3, priority2To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBetweenTasks = Main.API.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(3, dueBetweenTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(5, sortedTasks.size());
        assertEquals("2024-01-01", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(1).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(2).dueIso);
        assertEquals("2024-01-15", sortedTasks.get(3).dueIso);
        assertEquals("2024-02-20", sortedTasks.get(4).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task H", 1, "2024-01-10", "Work");
        Main.API.create("Task I", 2, "2024-02-20", "Home");
        Main.API.create("Task J", 3, null, "Work");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task H|1|2024-01-10|not-done|work\n" +
                                 "2|Task I|2|2024-02-20|not-done|home\n" +
                                 "3|Task J|3||not-done|work";

        assertEquals(expectedSummary, summary);
    }
}