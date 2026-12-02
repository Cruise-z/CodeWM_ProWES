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
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "Work", "Personal");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream()
                .filter(taskView -> taskView.getId() == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task 1 not found after edit"));
        assertEquals("Updated Task 1", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2023, 12, 2), updatedTask.getDueDate());
        assertTrue(updatedTask.getTagsCsv().contains("work"));
        assertTrue(updatedTask.getTagsCsv().contains("personal"));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2023-12-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format, expected ISO format yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2023-12-02", "Work", "Personal");

        // Complete Task B
        api.setCompleted(2, true);

        // List with filters and sorting
        List<Main.TaskView> tasks = api.list(false, 3, 4, "work", null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task A", task.getTitle());
        assertFalse(task.isCompleted());
        assertEquals(LocalDate.of(2023, 12, 1), task.getDueDate());
        assertTrue(task.getTagsCsv().contains("work"));
        assertTrue(task.getTagsCsv().contains("urgent"));
    }

    @Test
    public void testDeterministicSummarization() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        // Complete Task 2
        api.setCompleted(id2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        List<String> expectedLines = new ArrayList<>();
        expectedLines.add("1|Task 1|3|2023-12-01|false|urgent,work");
        expectedLines.add("2|Task 2|5||true|home");
        expectedLines.sort(Comparator.naturalOrder());
        
        List<String> actualLines = List.of(summary.split("\n"));
        actualLines.sort(Comparator.naturalOrder());
        
        assertEquals(expectedLines, actualLines);
    }
}