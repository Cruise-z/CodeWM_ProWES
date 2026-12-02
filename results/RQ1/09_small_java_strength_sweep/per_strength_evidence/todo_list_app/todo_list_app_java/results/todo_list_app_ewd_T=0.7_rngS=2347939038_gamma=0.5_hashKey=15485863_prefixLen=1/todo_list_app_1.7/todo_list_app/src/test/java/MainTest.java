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
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        Main.Task completedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTask.isCompleted());

        // Filter tasks by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // Filter tasks by tag
        List<Main.TaskView> taggedTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(taskId2, taggedTasks.get(0).id);

        // Filter tasks by priority range
        List<Main.TaskView> priorityFilteredTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(taskId1, priorityFilteredTasks.get(0).id);

        // Filter tasks by due date bounds
        List<Main.TaskView> dueDateFilteredTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, dueDateFilteredTasks.size());
        assertEquals(taskId2, dueDateFilteredTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Personal");

        // List tasks without custom sortSpec
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(taskId3, tasks.get(0).id); // Due date ascending, nulls last
        assertEquals(taskId1, tasks.get(1).id);
        assertEquals(taskId2, tasks.get(2).id);

        // List tasks with custom sortSpec (placeholder for future enhancement)
        List<Main.TaskView> customSortedTasks = api.list(false, null, null, null, null, null, "custom");
        assertEquals(3, customSortedTasks.size());
        assertEquals(taskId1, customSortedTasks.get(0).id); // Id ascending by default if sortSpec is custom placeholder
        assertEquals(taskId2, customSortedTasks.get(1).id);
        assertEquals(taskId3, customSortedTasks.get(2).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion for one task
        api.setCompleted(taskId1, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        // Invalid priority
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());

        // Invalid date format
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format", exception4.getMessage());

        // Normalization of tags
        int taskId = api.create("Task A", 3, "2024-01-10", " Tag1 ", " TAG2 ", "tag1");
        Main.Task taskWithNormalizedTags = api.repository.findById(taskId).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals(2, taskWithNormalizedTags.getTags().size());
        assertTrue(taskWithNormalizedTags.getTags().contains("tag1"));
        assertTrue(taskWithNormalizedTags.getTags().contains("tag2"));
    }
}