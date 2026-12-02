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
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");

        // Verify edit changes
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(2, updatedTask.priority);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals("2024-01-11", updatedTask.dueIso);

        // Delete task
        api.delete(taskId2);

        // Verify deletion
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark tasks as completed
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> openTasks = api.list(false, null, null, null, null, null, null);

        // Verify completion status
        assertEquals(1, completedTasks.size());
        assertEquals(1, openTasks.size());

        // Verify specific task completion status
        Main.TaskView taskA = completedTasks.get(0);
        Main.TaskView taskB = openTasks.get(0);
        assertTrue(taskA.completed);
        assertFalse(taskB.completed);
    }

    @Test
    public void testFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Important");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date range
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(2, dueDateTasks.size());

        // Combined filters
        List<Main.TaskView> combinedTasks = api.list(false, 3, 3, "work", null, null, null);
        assertEquals(1, combinedTasks.size());

        // Verify specific task details
        Main.TaskView taskA = combinedTasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("important,urgent", taskA.tagsCsv);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-10", "Home");
        api.create("Task C", 2, null, "Work", "Important");

        // List all tasks with default sorting
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Verify order (due date, then priority, then id)
        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);
        Main.TaskView taskC = tasks.get(2);

        assertEquals(2, taskA.id);
        assertEquals(5, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("home", taskA.tagsCsv);

        assertEquals(1, taskB.id);
        assertEquals(3, taskB.priority);
        assertEquals("2024-01-10", taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("important,urgent", taskB.tagsCsv);

        assertEquals(3, taskC.id);
        assertEquals(2, taskC.priority);
        assertNull(taskC.dueIso);
        assertFalse(taskC.completed);
        assertEquals("important", taskC.tagsCsv);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, null, "Home", "Important");

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|open|important,urgent\n" +
            "2|Task B|2||open|home,important";

        // Verify summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        // Invalid priority
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        // Invalid date format
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid due date format, must be in ISO yyyy-MM-dd", exception3.getMessage());

        // Valid scenario
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(taskId);
    }

    @Test
    public void testReset() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, null, "Home", "Important");

        // Reset repository and id generator
        api.reset();

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Verify no tasks remain
        assertEquals(0, tasks.size());

        // Create task again after reset
        int taskId1 = api.create("New Task", 3, "2024-01-10", "Work");
        
        // Verify new task ID starts from 1 again
        assertEquals(1, taskId1);
    }
}