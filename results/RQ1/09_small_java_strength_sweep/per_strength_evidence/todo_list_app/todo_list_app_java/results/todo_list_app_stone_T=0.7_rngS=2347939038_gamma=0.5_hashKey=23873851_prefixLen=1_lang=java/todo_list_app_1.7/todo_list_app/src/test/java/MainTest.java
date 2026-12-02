import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 1, "2024-02-15", "Personal");

        // Mark task as completed
        api.setCompleted(taskId, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Mark task as not completed
        api.setCompleted(taskId, false);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFiltering() {
        api.create("Task D", 3, "2024-01-20", "Work");
        api.create("Task E", 2, "2024-01-15", "Home");
        api.create("Task F", 5, null, "Work", "Urgent");

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-16", "2024-01-19", null);
        assertEquals(1, dueDateTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task G", 3, "2024-01-25", "Work");
        api.create("Task H", 2, "2024-01-20", "Home");
        api.create("Task I", 3, null, "Personal");

        // Default sorting: dueDate ascending (nulls last), priority descending, id ascending
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task H", sortedTasks.get(0).title);
        assertEquals("Task G", sortedTasks.get(1).title);
        assertEquals("Task I", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task J", 3, "2024-02-01", "Work");
        int taskId2 = api.create("Task K", 2, "2024-02-02", "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task J|3|2024-02-01||work\n%d|Task K|2|2024-02-02|done|home", taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 6, "2024-01-01");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 3, "invalid-date");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        int taskId = api.create("Task N", 3, "2024-01-01", "  Work  ", "  Urgent  ");
        List<Main.TaskView> tasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
    }
}