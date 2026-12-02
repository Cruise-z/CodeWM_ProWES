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

        // Validate IDs are unique
        assertNotEquals(id1, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "UpdatedTag");
        Main.TaskView editedTask = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-10", editedTask.dueIso);
        assertEquals("updatedtag", editedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        List<Main.TaskView> remainingTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(id1, remainingTasks.get(0).id);
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        // Create tasks
        Main.API.create("Task C", 2, "2024-03-15", "Personal");
        Main.API.create("Task D", 1, "2024-03-20", "Work");
        Main.API.create("Task E", 5, null, "Home");

        // Set completion status
        Main.API.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task D", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = Main.API.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals("Task C", lowPriorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = Main.API.list(null, null, null, null, "2024-03-18", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = Main.API.list(null, null, null, null, null, "2024-03-16", null);
        assertEquals(2, dueAfterTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-04-10", "Urgent");
        Main.API.create("Task G", 5, null, "Home");
        Main.API.create("Task H", 2, "2024-04-10", "Personal");
        Main.API.create("Task I", 4, "2024-04-15", "Work");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task G", sortedTasks.get(0).title); // Null due date comes first
        assertEquals("Task H", sortedTasks.get(1).title); // Same due date, lower priority comes first
        assertEquals("Task F", sortedTasks.get(2).title); // Same due date, lower priority comes first
        assertEquals("Task I", sortedTasks.get(3).title); // Latest due date

        // List tasks with custom sorting (e.g., by ID)
        List<Main.TaskView> idSortedTasks = Main.API.list(null, null, null, null, null, null, "id");
        assertEquals(4, idSortedTasks.size());
        assertEquals(3, idSortedTasks.get(0).id);
        assertEquals(4, idSortedTasks.get(1).id);
        assertEquals(5, idSortedTasks.get(2).id);
        assertEquals(6, idSortedTasks.get(3).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task J", 3, "2024-05-10", "Urgent", "Important");
        Main.API.create("Task K", 1, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "3|Task J|3|2024-05-10|false|important,urgent\n4|Task K|1||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task L", 6, "2024-06-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task M", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-06-01", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }
}