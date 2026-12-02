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

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        Main.Task updatedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-10"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("work"));
        assertTrue(updatedTask.getTags().contains("important"));

        // Delete task
        api.delete(taskId2);
        assertFalse(api.repository.findById(taskId2).isPresent());

        // Attempt to edit deleted task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "Should Fail", 3, null));
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionToggleAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-15", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        Main.Task completedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTask.isCompleted());

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-14", "2024-01-16", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals(taskId2, dueBoundTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-10", "Personal");
        api.create("Task D", 2, "2024-01-09", "Work");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("2024-01-10", tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);
        assertNull(tasks.get(3).dueIso);
        assertEquals(5, tasks.get(3).priority);
    }

    @Test
    public void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exceptionTitle.getMessage());

        // Invalid priority
        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());

        // Invalid date
        Exception exceptionDate = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format", exceptionDate.getMessage());

        // Tag normalization
        int taskId = api.create("Task A", 3, "2024-01-10", " Work ", "URGENT", "  ");
        Main.Task taskWithNormalizedTags = api.repository.findById(taskId).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(taskWithNormalizedTags.getTags().contains("work"));
        assertTrue(taskWithNormalizedTags.getTags().contains("urgent"));
        assertEquals(2, taskWithNormalizedTags.getTags().size());
    }
}