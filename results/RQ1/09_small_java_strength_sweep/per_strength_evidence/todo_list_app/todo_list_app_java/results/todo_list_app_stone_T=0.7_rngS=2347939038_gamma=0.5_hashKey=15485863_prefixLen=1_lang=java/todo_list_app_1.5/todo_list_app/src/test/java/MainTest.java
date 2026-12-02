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

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(0, highPriorityTasks.size()); // Task A is completed, so it's not included

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(0, dueTasks.size()); // Task A is completed, so it's not included

        // Default sort order
        api.setCompleted(taskId1, false);
        int taskId3 = api.create("Task C", 3, "2024-01-09", "Home");
        int taskId4 = api.create("Task D", 5, "2024-01-10", "Work", "Personal");
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(taskId3, sortedTasks.get(0).id); // Due date 2024-01-09
        assertEquals(taskId1, sortedTasks.get(1).id); // Due date 2024-01-10, lower priority
        assertEquals(taskId4, sortedTasks.get(2).id); // Due date 2024-01-10, higher priority
        assertEquals(taskId2, sortedTasks.get(3).id); // Null due date
    }

    @Test
    public void testDeterministicSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);

        api.setCompleted(taskId1, true);
        tasks = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("2|Task B|5|null|false|home", summary);
    }
}