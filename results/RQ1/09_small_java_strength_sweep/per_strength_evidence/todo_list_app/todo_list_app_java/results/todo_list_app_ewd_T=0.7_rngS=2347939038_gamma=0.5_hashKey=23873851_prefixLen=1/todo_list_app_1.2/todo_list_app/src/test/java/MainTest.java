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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Validate edited task
        Main.TaskView taskView1 = tasks.get(0);
        assertEquals(1, taskView1.id);
        assertEquals("Updated Task A", taskView1.title);
        assertEquals(2, taskView1.priority);
        assertEquals("2024-02-10", taskView1.dueIso);
        assertEquals("important,work", taskView1.tagsCsv);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate task deletion
        Main.TaskView taskView2 = tasks.get(0);
        assertEquals(2, taskView2.id);
        assertEquals("Task B", taskView2.title);
        assertEquals(5, taskView2.priority);
        assertNull(taskView2.dueIso);
        assertEquals("home", taskView2.tagsCsv);
    }

    @Test
    public void testCompletionAndFiltering() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-05", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-15", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals(1, workTasks.get(0).id);
        assertEquals(3, workTasks.get(1).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertEquals(1, priorityTasks.get(0).id);
        assertEquals(3, priorityTasks.get(1).id);

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals(1, dueBoundTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-05", "Home");
        api.create("Task C", 2, "2024-01-15", "Work");
        api.create("Task D", 4, null, "Home");

        // List all tasks with default sorting
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Validate sorting order: dueDate asc, priority desc, id asc
        assertEquals(2, tasks.get(0).id); // Task B, due 2024-01-05, priority 5
        assertEquals(1, tasks.get(1).id); // Task A, due 2024-01-10, priority 3
        assertEquals(3, tasks.get(2).id); // Task C, due 2024-01-15, priority 2
        assertEquals(4, tasks.get(3).id); // Task D, due null, priority 4
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-05", "Home");
        api.create("Task C", 2, "2024-01-15", "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "2|Task B|5|2024-01-05|false|home\n" +
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "3|Task C|2|2024-01-15|false|work";
        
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
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());

        // Valid task creation
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}