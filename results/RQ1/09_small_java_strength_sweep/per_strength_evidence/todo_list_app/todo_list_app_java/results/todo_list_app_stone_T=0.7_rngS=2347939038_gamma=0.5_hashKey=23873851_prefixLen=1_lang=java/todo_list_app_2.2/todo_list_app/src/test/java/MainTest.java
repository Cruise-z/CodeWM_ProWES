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
        int taskId = api.create("Task C", 3, "2024-02-15", "Personal");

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
        api.create("Task D", 1, "2024-01-01", "Work");
        api.create("Task E", 2, "2024-01-10", "Home");
        api.create("Task F", 3, null, "Work", "Urgent");
        api.create("Task G", 5, "2024-01-15", "Home", "Important");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 3, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(false, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfterTasks.size());

        // Combined filters
        List<Main.TaskView> combinedFilteredTasks = api.list(false, 2, 3, "Home", "2024-01-11", "2024-01-01", null);
        assertEquals(1, combinedFilteredTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task H", 3, "2024-01-10", "Work");
        api.create("Task I", 2, "2024-01-10", "Home");
        api.create("Task J", 3, null, "Work");
        api.create("Task K", 1, "2024-01-10", "Home");
        api.create("Task L", 2, null, "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        // Verify default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals("I", tasks.get(0).title);
        assertEquals("K", tasks.get(1).title);
        assertEquals("L", tasks.get(2).title);
        assertEquals("H", tasks.get(3).title);
        assertEquals("J", tasks.get(4).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task M", 3, "2024-01-10", "Work");
        api.create("Task N", 2, null, "Home");
        api.setCompleted(api.create("Task O", 1, "2024-01-10", "Work"), true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = 
            "1|Task M|3|2024-01-10|false|work\n" +
            "2|Task N|2||false|home\n" +
            "3|Task O|1|2024-01-10|true|work";
        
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
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Q", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid ISO date format"));

        // Valid case
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}