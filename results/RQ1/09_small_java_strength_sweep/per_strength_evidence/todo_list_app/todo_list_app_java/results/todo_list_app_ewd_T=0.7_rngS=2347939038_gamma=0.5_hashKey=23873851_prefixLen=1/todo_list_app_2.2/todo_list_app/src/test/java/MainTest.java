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

        // Validate creation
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
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark a task as completed
        api.setCompleted(taskId1, true);

        // Verify completion status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home", "Urgent");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Home", "Important");

        // Filter by completed
        api.setCompleted(taskId2, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> urgentTasks = api.list(false, null, null, "urgent", null, null, null);
        assertEquals(1, urgentTasks.size());

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 3, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueBefore2024_01_11 = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBefore2024_01_11.size());

        List<Main.TaskView> dueAfter2024_01_10 = api.list(false, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter2024_01_10.size());

        // Combined filters
        List<Main.TaskView> filteredTasks = api.list(false, 2, 5, "home", "2024-01-11", "2024-01-09", null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-10", "Home");
        api.create("Task C", 3, "2024-01-09", "Home");
        api.create("Task D", 2, null, "Work");
        api.create("Task E", 3, "2024-01-10", "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        // Verify default sorting: dueDate asc, priority desc, id asc
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals(2, tasks.get(1).priority);
        assertEquals(5, tasks.get(2).priority);
        assertEquals(3, tasks.get(3).priority);
        assertEquals(3, tasks.get(4).priority);

        // Verify null due dates come last
        assertNull(tasks.get(4).dueIso);
    }

    @Test
    public void testSummarization() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Home", "Important");
        api.create("Task D", 2, null, "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = 
                "1|Task A|3|2024-01-10|false|urgent,work\n" +
                "3|Task C|2|2024-01-09|false|home,important\n" +
                "4|Task D|2||false|work\n" +
                "2|Task B|5||false|home";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityExceptionLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionLow.getMessage());

        Exception priorityExceptionHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionHigh.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().contains("Invalid date format"));

        // Valid cases
        api.create("Valid Task", 3, "2024-01-10", "Work");
        api.create("Another Task", 5, null, "Home");
    }
}