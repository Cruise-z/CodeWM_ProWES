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
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-01", "Work", "Updated");
        Main.TaskView updatedTaskA = tasks.stream()
                                          .filter(task -> task.id == id1)
                                          .findFirst()
                                          .orElseThrow(AssertionError::new);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals(LocalDate.of(2024, 2, 1), updatedTaskA.dueIso != null ? LocalDate.parse(updatedTaskA.dueIso) : null);

        // Delete task
        Main.API.delete(id2);
        tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testValidationRules() {
        // Invalid priority
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
            Main.API.create("Task C", 6, "2024-01-01")
        );
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () ->
            Main.API.create("Task D", 3, "invalid-date")
        );
        assertTrue(exception.getMessage().contains("Date must be in ISO format yyyy-MM-dd"));

        // Title cannot be null or blank
        exception = assertThrows(IllegalArgumentException.class, () ->
            Main.API.create("", 3, "2024-01-01")
        );
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));
    }

    @Test
    public void testFilteringAndSorting() {
        Main.API.create("Task E", 3, "2024-02-01", "Work", "Urgent");
        Main.API.create("Task F", 4, "2024-02-02", "Home");
        Main.API.create("Task G", 5, null, "Work", "Personal");

        // Filter by completed
        Main.API.setCompleted(1, true);
        List<Main.TaskView> filteredTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        // Filter by tag
        filteredTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());

        // Filter by priority range
        filteredTasks = Main.API.list(false, 3, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        // Filter by due bounds
        filteredTasks = Main.API.list(false, null, null, null, "2024-02-02", "2024-02-02", null);
        assertEquals(1, filteredTasks.size());

        // Default sorting
        List<Main.TaskView> allTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
        assertEquals(allTasks.get(0).priority, 4); // Higher priority first
        assertEquals(allTasks.get(1).priority, 3); // Lower priority second
        assertNull(allTasks.get(1).dueIso); // Null due date last
    }

    @Test
    public void testDeterministicSummarizer() {
        Main.API.create("Task H", 3, "2024-02-01", "Work", "Urgent");
        Main.API.create("Task I", 4, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.join("\n",
            "1|Task H|3|2024-02-01|false|work,urgent",
            "2|Task I|4||false|home"
        );
        assertEquals(expectedSummary, summary);
    }
}