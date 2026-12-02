import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");

        // Verify edit
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Attempt to delete non-existing task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(taskId1);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testSetCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark task completed
        api.setCompleted(taskId1, true);

        // Verify completion status
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);
        assertFalse(api.list(false, null, null, null, null, null, null).contains(completedTask));

        // Mark task incomplete
        api.setCompleted(taskId1, false);

        // Verify completion status
        Main.TaskView task = api.list(false, null, null, null, null, null, null).get(0);
        assertFalse(task.completed);
    }

    @Test
    public void testFiltersAndSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Urgent");
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-11", null);
        assertEquals(2, dueBoundTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(taskId3, sortedTasks.get(0).id); // due 2024-01-09
        assertEquals(taskId1, sortedTasks.get(1).id); // due 2024-01-10

        // Verify summarize
        String summary = api.summarize(sortedTasks);
        String expectedSummary = 
                "1|Task A|3|2024-01-10|open|urgent,work\n" +
                "3|Task C|2|2024-01-09|open|urgent,work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception titleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", titleException.getMessage());

        // Invalid priority
        Exception priorityExceptionLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionLow.getMessage());

        Exception priorityExceptionHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionHigh.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Normalize tags
        int taskId = api.create("Task A", 3, "2024-01-10", " Work ", "UrgENT", "   ");
        Main.TaskView taskWithNormalizedTags = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("urgent,work", taskWithNormalizedTags.tagsCsv);
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
                "1|Task A|3|2024-01-10|open|urgent,work\n" +
                "2|Task B|5|null|done|home";
        assertEquals(expectedSummary, summary);
    }
}