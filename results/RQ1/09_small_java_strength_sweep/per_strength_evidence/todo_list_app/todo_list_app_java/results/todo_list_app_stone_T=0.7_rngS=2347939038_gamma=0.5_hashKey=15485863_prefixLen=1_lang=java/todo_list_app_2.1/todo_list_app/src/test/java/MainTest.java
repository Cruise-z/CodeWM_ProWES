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
        api.edit(taskId1, "Updated Task A", 4, null, "Work", "Important");
        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", updatedTasks.get(0).title);
        assertEquals(4, updatedTasks.get(0).priority);
        assertEquals("work,important", updatedTasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("Task B", taggedTasks.get(0).title);
        assertFalse(taggedTasks.get(0).completed);

        // Filter by priority range
        List<Main.TaskView> priorityRangeTasks = api.list(false, 3, 5, null, null, null, null);
        assertEquals(1, priorityRangeTasks.size());
        assertEquals("Task B", priorityRangeTasks.get(0).title);
        assertFalse(priorityRangeTasks.get(0).completed);

        // Filter by due bounds
        List<Main.TaskView> dueBoundsTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, dueBoundsTasks.size());
        assertEquals("Task B", dueBoundsTasks.get(0).title);
        assertFalse(dueBoundsTasks.get(0).completed);

        // Default sort order
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task B", sortedTasks.get(0).title);
    }

    @Test
    public void testSummarization() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5|2024-01-11|false|home\n1|Task A|3|2024-01-10|false|work", summary);

        // Toggle completion and summarize again
        api.setCompleted(taskId1, true);
        tasks = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("2|Task B|5|2024-01-11|false|home", summary);

        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|work", summary);
    }
}