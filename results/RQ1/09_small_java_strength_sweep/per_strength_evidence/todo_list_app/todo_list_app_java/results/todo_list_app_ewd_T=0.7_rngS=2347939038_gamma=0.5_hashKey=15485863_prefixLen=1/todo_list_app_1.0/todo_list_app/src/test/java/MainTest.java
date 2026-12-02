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

        // Set completion status
        api.setCompleted(taskId1, true);

        // List tasks by completion status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(taskId1, highPriorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-01-12", null, null);
        assertEquals(1, dueBeforeTasks.size());
        assertEquals(taskId1, dueBeforeTasks.get(0).id);

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-01-14", null);
        assertEquals(1, dueAfterTasks.size());
        assertEquals(taskId2, dueAfterTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-01-15", "Work");
        api.create("Task B", 3, "2024-01-10", "Home");
        api.create("Task A", 4, null, "Personal");
        api.create("Task D", 4, "2024-01-10", "Study");

        // List tasks and check default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Due date 2024-01-10, Priority 3
        assertEquals("Task D", tasks.get(1).title); // Due date 2024-01-10, Priority 4
        assertEquals("Task A", tasks.get(2).title); // Due date null, Priority 4
        assertEquals("Task C", tasks.get(3).title); // Due date 2024-01-15, Priority 2
    }

    @Test
    public void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertEquals("Title cannot be blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Tag normalization
        int taskId = api.create("Task A", 3, "2024-01-10", "  Work  ", "  URGENT  ", "Duplicate", "duplicate");
        Main.Task task = api.repository.findById(taskId).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals(1, task.getTags().size());
        assertTrue(task.getTags().contains("work"));
        assertTrue(task.getTags().contains("urgent"));
        assertFalse(task.getTags().contains("duplicate"));
    }
}