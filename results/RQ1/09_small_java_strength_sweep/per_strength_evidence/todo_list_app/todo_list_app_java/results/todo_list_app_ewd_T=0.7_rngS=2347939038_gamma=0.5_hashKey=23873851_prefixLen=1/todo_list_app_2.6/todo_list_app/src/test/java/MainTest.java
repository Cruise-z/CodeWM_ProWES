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
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "Work", "Normal");

        // Set completion status
        api.setCompleted(taskId2, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-01", null);
        assertEquals(2, dueBoundTasks.size());

        // Combined filters
        List<Main.TaskView> combinedFilteredTasks = api.list(false, 2, 3, "work", null, null, null);
        assertEquals(2, combinedFilteredTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Normal");

        // List all tasks with default sorting
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Validate sorting: dueDate ascending (nulls last), priority descending, id ascending
        assertEquals(taskViews.get(0).id, 3); // 2024-01-01, priority 2
        assertEquals(taskViews.get(1).id, 1); // 2024-01-10, priority 3
        assertEquals(taskViews.get(2).id, 2); // null, priority 5

        // Custom sortSpec (not provided in this example, but if needed can be added)
        // List<Main.TaskView> customSortedTaskViews = api.list(false, null, null, null, null, null, "customSpec");
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Normal");

        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Generate summary
        String summary = api.summarize(taskViews);

        // Validate summary format and stability
        String expectedSummary = 
                "3|Task C|2|2024-01-01||normal,work\n" +
                "1|Task A|3|2024-01-10||urgent,work\n" +
                "2|Task B|5|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityExceptionLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionLow.getMessage());

        Exception priorityExceptionHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionHigh.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "Invalid Date", "Work");
        });
        assertEquals("Due date is not a valid ISO format", dateException.getMessage());

        // Valid input, should not throw
        api.create("Valid Title", 3, "2024-01-10", "Work");
    }
}