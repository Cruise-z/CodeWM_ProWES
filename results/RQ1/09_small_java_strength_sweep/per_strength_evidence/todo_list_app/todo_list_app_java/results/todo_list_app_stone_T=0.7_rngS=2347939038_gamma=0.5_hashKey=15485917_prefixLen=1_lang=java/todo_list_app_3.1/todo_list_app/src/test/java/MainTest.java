import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, null, "Updated Work", "Updated Urgent");

        // Verify task update
        Main.TaskView updatedTask = tasks.stream()
                                         .filter(task -> task.id == id1)
                                         .findFirst()
                                         .orElseThrow(AssertionError::new);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("updated work,updated urgent", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);

        // Verify task deletion
        List<Main.TaskView> remainingTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
    }

    @Test
    public void testValidationRules() {
        // Validate invalid priority
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                                                       () -> Main.API.create("Task C", 6, "2024-02-01", "Invalid"));
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class,
                                 () -> Main.API.create("  ", 3, "2024-02-01", "Invalid"));
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class,
                                 () -> Main.API.create("Task C", 3, "invalid-date", "Invalid"));
        assertTrue(exception.getMessage().contains("Invalid ISO date format"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks for testing
        Main.API.create("Task X", 3, "2023-05-05", "Work", "Urgent");
        Main.API.create("Task Y", 1, "2023-06-06", "Personal", "Normal");
        Main.API.create("Task Z", 4, "2023-05-05", "Work", "High");

        // Complete Task Z
        Main.API.setCompleted(Main.API.list(null, null, null, "Work", null, null, null).get(2).id, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTagTasks = Main.API.list(false, null, null, "Work", null, null, null);
        assertEquals(1, workTagTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityRangeTasks = Main.API.list(false, 3, 4, null, null, null, null);
        assertEquals(1, priorityRangeTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBoundsTasks = Main.API.list(false, null, null, null, "2023-05-05", "2023-05-05", null);
        assertEquals(1, dueBoundsTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, sortedTasks.size()); // Only Task Y is not completed and matches priority range
        assertEquals(1, sortedTasks.get(0).priority);

        // Custom sorting logic (if needed)
        // Note: Custom sorting spec is not provided in the current implementation, so we skip this part
    }

    @Test
    public void testDeterministicSummarizer() {
        // Create multiple tasks for summarization
        Main.API.create("Task P", 3, "2023-06-06", "Work", "Urgent", "High");
        Main.API.create("Task Q", 1, "2023-05-05", "Personal", "Normal");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.join("\n",
                                              "1|Task P|3|2023-06-06||urgent,high",
                                              "2|Task Q|1|2023-05-05||normal");

        assertEquals(expectedSummary, summary);
    }
}