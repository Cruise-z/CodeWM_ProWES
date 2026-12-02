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
    public void testCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "Work", "Important");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-15", "Invalid Priority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-15", "Invalid Title");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task D", 3, "invalid-date", "Invalid Date");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage().substring(0, 44));

        // Valid task
        int id = Main.API.create("Valid Task", 3, "2024-01-15", "Valid Tag");
        assertEquals(1, id);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task E", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task F", 5, "2024-01-15", "Home", "Personal");
        Main.API.create("Task G", 2, "2024-01-05", "Work", "Routine");
        Main.API.create("Task H", 1, null, "Home", "Chores");

        // Filter by completed
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasks.size());

        // Filter by due date bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-10", "2024-01-15", null);
        assertEquals(2, tasks.size());

        // Default sort order
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(3, tasks.get(0).id); // Task G (due 2024-01-05)
        assertEquals(1, tasks.get(1).id); // Task E (due 2024-01-10)
        assertEquals(2, tasks.get(2).id); // Task F (due 2024-01-15)
        assertEquals(4, tasks.get(3).id); // Task H (due null)

        // Custom sort order (if implemented)
        // tasks = Main.API.list(null, null, null, null, null, null, "customSortSpec");
    }

    @Test
    public void testSummarization() {
        // Create tasks
        Main.API.create("Task I", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task J", 5, "2024-01-15", "Home", "Personal");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task I|3|2024-01-10|false|urgent,work\n" +
                               "2|Task J|5|2024-01-15|false|home,personal";

        assertEquals(expectedSummary, summary);
    }
}