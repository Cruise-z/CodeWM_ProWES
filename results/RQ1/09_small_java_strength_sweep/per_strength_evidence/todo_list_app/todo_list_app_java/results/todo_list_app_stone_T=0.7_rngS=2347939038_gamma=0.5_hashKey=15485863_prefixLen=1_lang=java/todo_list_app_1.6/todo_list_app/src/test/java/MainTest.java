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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-11", "Home");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Home");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Important");
        Main.Task updatedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-01-11"), updatedTask.getDueDate());
        assertEquals(Set.of("work", "important"), updatedTask.getTags());

        // Delete task
        api.delete(taskId2);
        assertFalse(api.repository.findById(taskId2).isPresent());

        // Id immutability
        assertEquals(taskId1, updatedTask.getId());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        assertTrue(api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(0, workTasks.size()); // Task A is completed, so it's not included

        List<Main.TaskView> homeTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priority3Tasks = api.list(false, 3, 3, null, null, null, null);
        assertEquals(0, priority3Tasks.size()); // Task A is completed

        List<Main.TaskView> priority5Tasks = api.list(false, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
        assertEquals(taskId2, priority5Tasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, dueBeforeTasks.size());
        assertEquals(taskId2, dueBeforeTasks.get(0).id);

        List<Main.TaskView> dueAfterTasks = api.list(false, null, null, null, null, "2024-01-09", null);
        assertEquals(1, dueAfterTasks.size());
        assertEquals(taskId1, dueAfterTasks.get(0).id);

        // Default sort order (due asc, nulls last; then priority desc; then id asc)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, sortedTasks.size());
        assertEquals(taskId2, sortedTasks.get(0).id);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task B|5|null|false|home%n%d|Task A|3|2024-01-10|false|urgent,work", taskId2, taskId1);
        assertEquals(expectedSummary, summary);

        // Summarize with completed task
        api.setCompleted(taskId1, true);
        tasks = api.list(null, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        expectedSummary = String.format("%d|Task B|5|null|false|home%n%d|Task A|3|2024-01-10|true|urgent,work", taskId2, taskId1);
        assertEquals(expectedSummary, summary);
    }
}