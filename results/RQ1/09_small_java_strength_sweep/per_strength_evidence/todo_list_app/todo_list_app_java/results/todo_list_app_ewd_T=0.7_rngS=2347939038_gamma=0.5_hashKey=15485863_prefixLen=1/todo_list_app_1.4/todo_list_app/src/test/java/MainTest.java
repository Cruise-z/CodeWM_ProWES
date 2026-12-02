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
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "Should Fail", 3, "2024-01-15"));
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-15"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid title
        Exception titleException = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", titleException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date"));
        assertEquals("Invalid date format: invalid-date", dateException.getMessage());

        // Valid tags
        int taskId3 = api.create("Task E", 2, "2024-01-16", "Tag1", "  TAG2  ", "tag1");
        Main.Task taskWithTags = api.repository.findById(taskId3).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals(2, taskWithTags.getTags().size());
        assertTrue(taskWithTags.getTags().contains("tag1"));
        assertTrue(taskWithTags.getTags().contains("tag2"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-09", "Work");
        int taskId4 = api.create("Task D", 2, "2024-01-11", "Home", "Personal");

        // Set completion states
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId4, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().anyMatch(task -> task.id == taskId2));
        assertTrue(completedTasks.stream().anyMatch(task -> task.id == taskId4));

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(taskId1, priorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(2, dueTasks.size());
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == taskId3));
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == taskId1));

        // Default sort order
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(taskId3, sortedTasks.get(0).id);
        assertEquals(taskId1, sortedTasks.get(1).id);
    }

    @Test
    public void testSummarization() {
        // Create multiple tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Expected summary format
        String expectedSummary = String.format("%d|Task A|3|2024-01-10|false|urgent,work\n%d|Task B|5|null|true|home", taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }
}