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

        // List completed tasks
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // List incomplete tasks
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testTaskFiltering() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, "2023-12-02", "Home");
        int id3 = api.create("Task 3", 1, "2023-12-03", "Work", "Personal");

        // Filter by tag
        List<Main.TaskView> tasksByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasksByTag.size());

        // Filter by priority range
        List<Main.TaskView> tasksByPriority = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, tasksByPriority.size());

        // Filter by due date bounds
        List<Main.TaskView> tasksByDate = api.list(null, null, null, null, "2023-12-02", "2023-12-03", null);
        assertEquals(2, tasksByDate.size());
    }

    @Test
    public void testTaskSorting() {
        int id1 = api.create("Task 1", 3, "2023-12-02", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, "2023-12-01", "Home");
        int id3 = api.create("Task 3", 3, null, "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Expected order: Task 2, Task 1, Task 3
        List<String> expectedTitles = List.of("Task 2", "Task 1", "Task 3");
        List<String> actualTitles = tasks.stream()
                .map(taskView -> taskView.title)
                .collect(Collectors.toList());

        assertEquals(expectedTitles, actualTitles);
    }

    @Test
    public void testTaskSummarization() {
        int id1 = api.create("Task 1", 3, "2023-12-02", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, "2023-12-01", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = String.format("2|Task 2|5|2023-12-01||%n1|Task 1|3|2023-12-02||work,urgent");

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Invalid priority
        Exception e = assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2023-12-01"));
        assertEquals("Priority must be between 1 and 5", e.getMessage());

        // Invalid title
        e = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2023-12-01"));
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid date format
        e = assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));
        assertTrue(e.getMessage().contains("Invalid date format"));

        // Immutable ID
        int id1 = api.create("Task 1", 3, "2023-12-01");
        Exception ex = assertThrows(IllegalArgumentException.class, () -> api.edit(id1, "Updated Task", null, null, "Invalid Tag"));
        assertNull(ex.getMessage()); // This is just for completeness, the edit operation does not throw for this case
    }
}