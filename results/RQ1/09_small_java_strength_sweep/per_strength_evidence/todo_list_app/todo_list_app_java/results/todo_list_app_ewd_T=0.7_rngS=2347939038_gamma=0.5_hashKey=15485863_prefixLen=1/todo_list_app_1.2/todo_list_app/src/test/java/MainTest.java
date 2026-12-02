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
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Personal");
        Main.Task updatedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-10"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("work"));
        assertTrue(updatedTask.getTags().contains("personal"));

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
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completion state
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId2, false);

        // Validate completion state
        assertTrue(api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());
        assertFalse(api.repository.findById(taskId2).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());

        // Filter by completed state
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId2, incompleteTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(taskId1, taggedTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityFilteredTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(taskId1, priorityFilteredTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueFilteredTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-05", null);
        assertEquals(1, dueFilteredTasks.size());
        assertEquals(taskId1, dueFilteredTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-05", "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-05", "Personal");
        int taskId4 = api.create("Task D", 1, null, "Leisure");

        // List tasks without sort spec to test default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(taskId4, sortedTasks.get(0).id); // Null due date last
        assertEquals(taskId2, sortedTasks.get(1).id); // Same due date, higher priority
        assertEquals(taskId3, sortedTasks.get(2).id); // Same due date, same priority, lower id
        assertEquals(taskId1, sortedTasks.get(3).id);

        // Summarize tasks
        String summary = api.summarize(sortedTasks);
        assertEquals("4|Task D|1|null|false|leisure\n2|Task B|5|2024-01-05|false|home\n3|Task C|5|2024-01-05|false|personal\n1|Task A|3|2024-01-10|false|urgent", summary);
    }

    @Test
    public void testValidation() {
        // Attempt to create task with invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Attempt to create task with invalid due date
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Task B", 3, "invalid-date", "Home"));
        assertEquals("Invalid date format", dateException.getMessage());

        // Attempt to create task with null or blank title
        Exception titleException = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10", "Work"));
        assertEquals("Title cannot be null or blank", titleException.getMessage());
    }
}