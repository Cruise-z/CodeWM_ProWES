import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "Work", "Updated");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream()
                .filter(taskView -> taskView.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task 1", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2023-12-02", updatedTask.dueIso);
        assertEquals("updated,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(id2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");

        // Mark task as completed
        api.setCompleted(id1, true);

        // Verify completion status
        Main.TaskView task = api.list(true, null, null, null, null, null, null)
                .stream()
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(task.completed);

        // Mark task as incomplete
        api.setCompleted(id1, false);

        // Verify completion status
        task = api.list(false, null, null, null, null, null, null)
                .stream()
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertFalse(task.completed);
    }

    @Test
    public void testTaskFiltering() {
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, "2023-12-02", "Home");
        api.create("Task 3", 4, "2023-12-03", "Work", "Personal");

        // Filter by completed (false)
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Filter by tag (Work)
        tasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range (3-5)
        tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, tasks.size());

        // Filter by due date bounds
        tasks = api.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testTaskSorting() {
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2023-12-02", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Default sorting: due date (asc, nulls last), priority (desc), id (asc)
        assertEquals(3, tasks.size());
        assertEquals(LocalDate.parse("2023-12-01"), LocalDate.parse(tasks.get(0).dueIso));
        assertEquals(LocalDate.parse("2023-12-02"), LocalDate.parse(tasks.get(1).dueIso));
        assertNull(tasks.get(2).dueIso);
    }

    @Test
    public void testTaskSummarization() {
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2023-12-02", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task 1|3|2023-12-01||urgent,work\n" +
                                 "3|Task 3|4|2023-12-02||personal,work\n" +
                                 "2|Task 2|5|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationRules() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 0, "2023-12-01", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2023-12-01", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
}