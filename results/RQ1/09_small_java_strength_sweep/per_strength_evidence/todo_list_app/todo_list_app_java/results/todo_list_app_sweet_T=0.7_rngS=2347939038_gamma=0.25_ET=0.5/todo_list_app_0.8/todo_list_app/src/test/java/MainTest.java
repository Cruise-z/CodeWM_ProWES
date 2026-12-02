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
        List<Main.TaskView> dueBeforeApril1 = Main.API.list(null, null, null, null, "2024-04-01", null, null);
        assertEquals(2, dueBeforeApril1.size());

        List<Main.TaskView> dueAfterMarch15 = Main.API.list(null, null, null, null, null, "2024-03-15", null);
        assertEquals(3, dueAfterMarch15.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-01-10", "Work");
        Main.API.create("Task G", 5, null, "Home");
        Main.API.create("Task H", 2, "2024-01-10", "Personal");

        // List all tasks and check default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task H", tasks.get(0).title); // Same due date, higher priority
        assertEquals("Task F", tasks.get(1).title); // Same due date, lower priority
        assertEquals("Task G", tasks.get(2).title); // No due date, comes last

        // Custom sort by ID (ascending)
        List<Main.TaskView> sortedById = Main.API.list(null, null, null, null, null, null, "id");
        assertEquals(3, sortedById.size());
        assertEquals("Task F", sortedById.get(0).title);
        assertEquals("Task G", sortedById.get(1).title);
        assertEquals("Task H", sortedById.get(2).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task I", 1, "2024-05-01", "Travel");
        Main.API.create("Task J", 4, null, "Study");
        Main.API.create("Task K", 2, "2024-05-02", "Leisure");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Expected summary format
        String expectedSummary = "3|Task I|1|2024-05-01|false|travel\n" +
                               "4|Task J|4||false|study\n" +
                               "5|Task K|2|2024-05-02|false|leisure";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task L", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task M", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Valid task creation
        Main.API.create("Task N", 3, "2024-01-10", "Work");
    }
}