import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-15", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date", "Invalid");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format. Expected format: yyyy-MM-dd"));

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-15", "UpdatedTag");
        Main.Task updatedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(2, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-01-15"), updatedTask.getDueDate());
        assertEquals(Set.of("updatedtag"), updatedTask.getTags());

        // Delete a task
        api.delete(taskId2);
        assertFalse(api.repository.findById(taskId2).isPresent());

        // Ensure task 1 is still present
        assertTrue(api.repository.findById(taskId1).isPresent());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set task 2 as completed
        api.setCompleted(taskId2, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).getId());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).getId());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(taskId1, lowPriorityTasks.get(0).getId());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(1, dueAfterTasks.size());
        assertEquals(taskId1, dueAfterTasks.get(0).getId());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(taskId1, sortedTasks.get(0).getId()); // Due date is earlier
        assertEquals(taskId2, sortedTasks.get(1).getId()); // Due date is null
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent\n2|Task B|5|null|true|home";
        assertEquals(expectedSummary, summary);
    }
}