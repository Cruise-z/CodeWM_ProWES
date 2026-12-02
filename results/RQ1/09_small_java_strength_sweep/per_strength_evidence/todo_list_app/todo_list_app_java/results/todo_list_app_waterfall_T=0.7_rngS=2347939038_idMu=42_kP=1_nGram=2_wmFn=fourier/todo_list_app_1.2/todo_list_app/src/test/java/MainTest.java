import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Initialize the API by calling main and resetting the repository
        Main.main(new String[]{});
        Main.API.reset();
    }

    @Test
    void testCreateAndRetrieveTask() {
        // Create a new task
        int taskId = Main.API.create("Buy groceries", 3, "2024-01-15", "shopping", "errand");

        // Retrieve the task and verify its details
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(taskId, task.id);
        assertEquals("buy groceries", task.title);
        assertFalse(task.completed);
        assertEquals(3, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals("errand,shopping", task.tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a new task
        int taskId = Main.API.create("Write report", 2, "2024-02-20", "work");

        // Edit the task
        Main.API.edit(taskId, "Write final report", 1, "2024-02-25", "urgent");

        // Retrieve the edited task and verify its details
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(taskId, task.id);
        assertEquals("write final report", task.title);
        assertFalse(task.completed);
        assertEquals(1, task.priority);
        assertEquals("2024-02-25", task.dueIso);
        assertEquals("urgent", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create a new task
        int taskId = Main.API.create("Clean room", 4, null, "home");

        // Delete the task
        Main.API.delete(taskId);

        // Verify that the task is deleted
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        // Create a new task
        int taskId = Main.API.create("Attend meeting", 5, "2024-01-10", "work");

        // Mark the task as completed
        Main.API.setCompleted(taskId, true);

        // Retrieve the task and verify its completion status
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks with different completion statuses
        Main.API.create("Task 1", 3, "2024-01-10", "work");
        Main.API.create("Task 2", 2, null, "home");
        Main.API.setCompleted(2, true);

        // Filter tasks by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("task 2", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("task 1", pendingTasks.get(0).title);
    }

    @Test
    void testFilterByTag() {
        // Create tasks with different tags
        Main.API.create("Task 1", 3, "2024-01-10", "work", "urgent");
        Main.API.create("Task 2", 2, null, "home");
        Main.API.create("Task 3", 5, "2024-02-15", "work", "meeting");

        // Filter tasks by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        List<Main.TaskView> homeTasks = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> urgentTasks = Main.API.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, urgentTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks with different priorities
        Main.API.create("Task 1", 1, "2024-01-10", "low");
        Main.API.create("Task 2", 3, null, "medium");
        Main.API.create("Task 3", 5, "2024-02-15", "high");

        // Filter tasks by priority range
        List<Main.TaskView> mediumHighTasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());

        List<Main.TaskView> highTasks = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(1, highTasks.size());

        List<Main.TaskView> lowMediumTasks = Main.API.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowMediumTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks with different due dates
        Main.API.create("Task 1", 3, "2024-01-10", "work");
        Main.API.create("Task 2", 2, "2024-02-15", "home");
        Main.API.create("Task 3", 5, "2024-03-20", "urgent");

        // Filter tasks by due date bounds
        List<Main.TaskView> januaryTasks = Main.API.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, januaryTasks.size());

        List<Main.TaskView> februaryTasks = Main.API.list(null, null, null, null, "2024-02-29", "2024-02-01", null);
        assertEquals(1, februaryTasks.size());

        List<Main.TaskView> marchTasks = Main.API.list(null, null, null, null, "2024-03-31", "2024-03-01", null);
        assertEquals(1, marchTasks.size());

        List<Main.TaskView> firstQuarterTasks = Main.API.list(null, null, null, null, "2024-03-31", "2024-01-01", null);
        assertEquals(3, firstQuarterTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks with different due dates, priorities, and IDs
        Main.API.create("Task 1", 3, "2024-01-10", "work");
        Main.API.create("Task 2", 2, null, "home");
        Main.API.create("Task 3", 3, "2024-01-10", "urgent");
        Main.API.create("Task 4", 5, "2024-01-10", "meeting");

        // List tasks and verify default sorting order
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("task 2", tasks.get(0).title); // Null due date comes first
        assertEquals("task 1", tasks.get(1).title); // Same due date, higher priority
        assertEquals("task 3", tasks.get(2).title); // Same due date, same priority, lower ID
        assertEquals("task 4", tasks.get(3).title); // Same due date, same priority, higher ID
    }

    @Test
    void testSummarize() {
        // Create tasks
        Main.API.create("Task 1", 3, "2024-01-10", "work");
        Main.API.create("Task 2", 2, null, "home");
        Main.API.setCompleted(2, true);

        // List tasks and summarize
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "2|task 2|2||done|home\n1|task 1|3|2024-01-10||false|work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-01-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("   ", 3, "2024-01-10", "work"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task 1", 0, "2024-01-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task 1", 6, "2024-01-10", "work"));

        // Validate due date
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task 1", 3, "invalid-date", "work"));

        // Validate tags
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty()); // No tasks should be created due to validation errors
    }
}