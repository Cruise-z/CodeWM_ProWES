import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, null);
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Attempt to create a task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("   ", 3, null);
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Attempt to create a task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 2, "2024-01-15", "Work", "Important");

        // Delete task
        Main.API.delete(taskId2);

        // Ensure task is deleted
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-09", "Work");

        // Set completion state
        Main.API.setCompleted(1, true);
        Main.API.setCompleted(2, false);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-10", "2024-01-09", null);
        assertEquals(2, dueTasks.size());

        // Default sorting: dueDate asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-09", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-10", sortedTasks.get(1).dueIso);
        assertNull(sortedTasks.get(2).dueIso);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }
}