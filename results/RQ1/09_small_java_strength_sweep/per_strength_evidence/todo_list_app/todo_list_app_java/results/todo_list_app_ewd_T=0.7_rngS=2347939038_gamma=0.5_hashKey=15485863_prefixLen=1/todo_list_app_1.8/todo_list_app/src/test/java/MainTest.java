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
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        Main.Task completedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTask.isCompleted());

        // Filter tasks
        List<Main.TaskView> filteredTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId2, filteredTasks.get(0).id);

        filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId1, filteredTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 2, null, "Leisure");
        int taskId4 = api.create("Task D", 1, "2024-01-10", "Work");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(taskId2, sortedTasks.get(0).id); // Due 2024-01-09
        assertEquals(taskId1, sortedTasks.get(1).id); // Due 2024-01-10, Priority 3
        assertEquals(taskId4, sortedTasks.get(2).id); // Due 2024-01-10, Priority 1
        assertEquals(taskId3, sortedTasks.get(3).id); // Null due date, Priority 2
    }

    @Test
    public void testSummarization() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5|null|false|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);

        // Toggle completion and summarize again
        api.setCompleted(taskId1, true);
        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task Y", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Normalization check
        int taskId = api.create(" Task Z ", 1, "2024-01-12", " Tag1 ", " TAG2 ");
        Main.Task task = api.repository.findById(taskId).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Task Z", task.getTitle());
        assertTrue(task.getTags().contains("tag1"));
        assertTrue(task.getTags().contains("tag2"));
    }
}