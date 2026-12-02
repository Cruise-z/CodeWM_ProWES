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
        Main.API.edit(id1, "Updated Task A", 4, null, "UpdatedTag");

        // Verify task update
        Main.TaskView updatedTask = Main.API.list(null, null, null, "updatedtag", null, null, null).get(0);
        assertEquals(4, updatedTask.priority);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);

        // Verify task deletion
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Validate title and priority
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 6, "2024-01-01", "Invalid Tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 0, "2024-01-01", "Invalid Tag");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks
        Main.API.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        Main.API.create("Task 2", 5, "2023-12-02", "Home");
        Main.API.create("Task 3", 4, "2023-12-02", "Work", "Personal");

        // Mark task as completed
        Main.API.setCompleted(1, true);

        // Filter by completed
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 4, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(4, tasks.get(0).priority);

        // Filter by due date bounds
        tasks = Main.API.list(null, null, null, null, "2023-12-02", LocalDate.now().plusDays(1).toString(), null);
        assertEquals(1, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);

        // Default sorting
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id); // Completed task is first due to nulls last
        assertEquals(3, tasks.get(1).id); // Higher priority
        assertEquals(2, tasks.get(2).id); // Lower priority
    }

    @Test
    public void testDeterministicSummarizer() {
        // Create tasks
        Main.API.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        Main.API.create("Task 2", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize
        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.format("1|Task 1|3|2023-12-01|false|work,urgent%n2|Task 2|5||false|home");
        assertEquals(expectedSummary, summary);
    }
}