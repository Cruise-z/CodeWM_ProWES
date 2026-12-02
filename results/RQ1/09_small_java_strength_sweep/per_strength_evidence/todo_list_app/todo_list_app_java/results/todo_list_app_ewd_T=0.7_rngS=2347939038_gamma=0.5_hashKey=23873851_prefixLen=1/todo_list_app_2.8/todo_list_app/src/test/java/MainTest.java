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

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");

        // Verify edit
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));

        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);

        // Delete task
        api.delete(taskId2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark task as completed
        api.setCompleted(taskId1, true);

        // Verify completion status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> openTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, openTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);
        Main.TaskView openTask = openTasks.get(0);

        assertEquals(taskId1, completedTask.id);
        assertTrue(completedTask.completed);
        assertNotNull(completedTask.dueIso);
        assertEquals(taskId2, openTask.id);
        assertFalse(openTask.completed);
        assertNull(openTask.dueIso);
    }

    @Test
    public void testFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Important");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-01", "2024-01-10", null);
        assertEquals(2, dueBoundTasks.size());

        // Combine filters
        List<Main.TaskView> combinedTasks = api.list(false, 3, 3, "Work", null, null, null);
        assertEquals(1, combinedTasks.size());

        Main.TaskView task = combinedTasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertFalse(task.completed);
        assertEquals("work,urgent", task.tagsCsv);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-01", "Home");
        api.create("Task C", 3, "2024-01-10", "Work", "Important");
        api.create("Task D", 3, null, "Home");
        api.create("Task E", 3, null, "Work");

        // List all tasks with default sorting
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        // Verify sorting: dueDate ascending (nulls last), priority descending, id ascending
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertEquals(2, tasks.get(0).priority);

        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(3, tasks.get(1).priority);

        assertEquals("2024-01-10", tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);

        assertEquals(null, tasks.get(3).dueIso);
        assertEquals(3, tasks.get(3).priority);

        assertEquals(null, tasks.get(4).dueIso);
        assertEquals(3, tasks.get(4).priority);

        // Verify deterministic summarizer
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|work,urgent\n" +
            "2|Task B|2|2024-01-01|false|home\n" +
            "3|Task C|3|2024-01-10|false|work,important\n" +
            "4|Task D|3||false|home\n" +
            "5|Task E|3||false|work";
        
        String summary = api.summarize(tasks);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", e2.getMessage());

        // Invalid date format
        Exception e3 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
        assertEquals("Invalid date format", e3.getMessage());

        // Normalize tags
        int taskId1 = api.create("Normalize Tags Task", 3, "2024-01-10", "   Work  ", "UrgENT", "   ");
        Main.TaskView taskWithNormalizedTags = api.list(false, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after creation"));

        assertEquals("work,urgent", taskWithNormalizedTags.tagsCsv);
    }
}