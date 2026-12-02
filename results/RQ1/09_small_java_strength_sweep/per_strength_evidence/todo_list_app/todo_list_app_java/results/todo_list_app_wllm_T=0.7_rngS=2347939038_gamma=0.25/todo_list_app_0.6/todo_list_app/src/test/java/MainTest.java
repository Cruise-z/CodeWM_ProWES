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

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-10", "Work", "Important");

        // Delete a task
        Main.API.delete(id2);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.findById(id2));
        assertEquals("Task not found", exception.getMessage());

        // Check the edited task details
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(id1, taskView.id);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(2, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("important,work", taskView.tagsCsv);
    }

    @Test
    public void testCompletionToggle() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion status
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, false);

        // Verify completion status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-02-15", "Work");
        Main.API.create("Task D", 4, "2024-01-10", "Personal");
        Main.API.create("Task E", 2, "2024-01-09", "Home");

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2to4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2to4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeFeb15 = Main.API.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(4, dueBeforeFeb15.size());

        List<Main.TaskView> dueAfterJan09 = Main.API.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(5, dueAfterJan09.size());

        // Default sorting: dueDate asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(5, sortedTasks.size());
        assertEquals("2024-01-09", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(1).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(2).dueIso);
        assertEquals("2024-02-15", sortedTasks.get(3).dueIso);
        assertNull(sortedTasks.get(4).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Verify summary format
        String expectedSummary = "1|Task A|3|2024-01-10|pending|urgent,work\n2|Task B|5||pending|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, 
            () -> Main.API.create("Task X", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid title
        Exception titleException = assertThrows(IllegalArgumentException.class, 
            () -> Main.API.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or empty", titleException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, 
            () -> Main.API.create("Task Y", 3, "invalid-date"));
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", dateException.getMessage());

        // Valid task creation
        int validId = Main.API.create("Valid Task", 3, "2024-01-10");
        assertNotNull(validId);
    }
}