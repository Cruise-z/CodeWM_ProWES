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
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark a task as completed
        api.setCompleted(taskId1, true);

        // Validate completion status
        Main.TaskView completedTaskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTaskView.completed);
        assertEquals(taskId1, completedTaskView.id);

        // Ensure other tasks are not completed
        Main.TaskView otherTaskView = api.list(false, null, null, null, null, null, null).get(0);
        assertFalse(otherTaskView.completed);
        assertEquals(taskId2, otherTaskView.id);
    }

    @Test
    public void testFiltersAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Important");
        api.create("Task C", 2, "2024-01-11", "Work", "Urgent");
        api.create("Task D", 1, "2024-01-09", "Home", "Normal");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueBoundTasks.size());

        // Default sorting (due asc, nulls last, then priority desc, then id asc)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(4, sortedTasks.get(0).id); // 2024-01-09, priority 1
        assertEquals(1, sortedTasks.get(1).id); // 2024-01-10, priority 3
        assertEquals(3, sortedTasks.get(2).id); // 2024-01-11, priority 2
        assertEquals(2, sortedTasks.get(3).id); // null, priority 5
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Important");

        // List tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(taskViews);

        // Validate summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|5|null|false|home,important";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Valid task
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(taskId);
    }
}