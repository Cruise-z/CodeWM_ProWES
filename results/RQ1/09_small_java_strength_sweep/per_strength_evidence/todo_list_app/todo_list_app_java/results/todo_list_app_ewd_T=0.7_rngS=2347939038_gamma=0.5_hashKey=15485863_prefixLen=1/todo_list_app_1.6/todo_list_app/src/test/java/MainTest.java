import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ids
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        Main.TaskView updatedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-10", updatedTaskA.dueIso);
        assertEquals("important,work", updatedTaskA.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).id);
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 2, "2024-03-01", "Personal");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set completed
        api.setCompleted(taskId, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set incomplete
        api.setCompleted(taskId, false);
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task D", 1, "2024-04-01", "Work");
        api.create("Task E", 3, "2024-04-02", "Work", "Important");
        api.create("Task F", 2, null, "Home");
        api.create("Task G", 4, "2024-04-01", "Home", "Personal");
        api.create("Task H", 5, "2024-04-01", "Work", "Urgent");

        // Filter by completed
        List<Main.TaskView> filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(5, filteredByCompleted.size());

        // Filter by tag
        List<Main.TaskView> filteredByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(3, filteredByTag.size());

        // Filter by priority range
        List<Main.TaskView> filteredByPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, filteredByPriorityRange.size());

        // Filter by due bounds
        List<Main.TaskView> filteredByDueBounds = api.list(null, null, null, null, "2024-04-01", null, null);
        assertEquals(4, filteredByDueBounds.size());

        // Default sort order: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2", sortedTasks.get(0).id); // Null dueDate comes first
        assertEquals("1", sortedTasks.get(1).id); // Lower dueDate comes next
        assertEquals("3", sortedTasks.get(2).id); // Same dueDate, lower priority comes next
        assertEquals("4", sortedTasks.get(3).id); // Same dueDate, higher priority comes before lower priority
        assertEquals("5", sortedTasks.get(4).id); // Same dueDate, higher priority comes before lower priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task I", 1, "2024-05-01", "Work", "Important");
        int taskId2 = api.create("Task J", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task I|1|2024-05-01|false|important,work\n%d|Task J|5||false|home", taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 0, "2024-01-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-01"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 3, "invalid-date"));
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Normalize tags
        int taskId = api.create("Task M", 2, "2024-01-01", " Tag1 ", "TAG2", " tag2 ", "   ");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("tag1,tag2", taskView.tagsCsv);
    }
}