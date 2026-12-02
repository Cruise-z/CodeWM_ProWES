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

        // Validate creation
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");

        // Validate edit
        Main.TaskView updatedTaskView = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskView.title);
        assertEquals(2, updatedTaskView.priority);
        assertEquals("2024-01-11", updatedTaskView.dueIso);
        assertEquals("important,work", updatedTaskView.tagsCsv);

        // Delete a task
        api.delete(taskId2);

        // Validate deletion
        List<Main.TaskView> remainingTaskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTaskViews.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark a task as completed
        api.setCompleted(taskId1, true);

        // Validate completion status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // Mark a task as not completed
        api.setCompleted(taskId2, false);

        // Validate completion status
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, pendingTasks.size());
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-09", "Home", "Chores");
        api.create("Task C", 5, null, "Work", "High Priority");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueDateTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("2024-01-09", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(1).dueIso);
        assertNull(sortedTasks.get(2).dueIso);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-09", "Home", "Chores");
        api.create("Task C", 5, null, "Work", "High Priority");

        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(taskViews);
        String expectedSummary = 
                "1|Task A|3|2024-01-10|false|urgent,work\n" +
                "2|Task B|2|2024-01-09|false|chores,home\n" +
                "3|Task C|5||false|high priority,work";

        // Validate summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        // Invalid date format
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
        assertEquals("Invalid ISO date format: invalid-date", e2.getMessage());

        // Valid input
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}