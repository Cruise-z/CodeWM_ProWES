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
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag");
        Main.TaskView editedTask = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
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
        Main.API.create("Task C", 2, "2024-03-20", "Personal");
        Main.API.create("Task D", 1, "2024-04-25", "Work");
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
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-04-30", "2024-03-15", null);
        assertEquals(2, dueTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-06-10", "Travel");
        Main.API.create("Task G", 4, "2024-06-10", "Health");
        Main.API.create("Task H", 2, null, "Study");
        Main.API.create("Task I", 1, "2024-06-10", "Leisure");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task H", tasks.get(0).title); // Null due date comes first
        assertEquals("Task I", tasks.get(1).title); // Same due date, higher priority first
        assertEquals("Task F", tasks.get(2).title); // Same due date, lower priority, lower id first
        assertEquals("Task G", tasks.get(3).title); // Same due date, lower priority, higher id first
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task J", 3, "2024-07-15", "Meeting");
        Main.API.create("Task K", 2, "2024-07-15", "Shopping");
        Main.API.create("Task L", 1, null, "Reading");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "3|Task L|1||false|reading\n" +
                                 "1|Task J|3|2024-07-15|false|meeting\n" +
                                 "2|Task K|2|2024-07-15|false|shopping";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-08-01", "InvalidTitle");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 6, "2024-08-02", "InvalidPriority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 3, "invalid-date", "InvalidDate");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        int id = Main.API.create("Normalize Tags", 3, "2024-08-03", "  TAG1 ", " tag2 ");
        Main.TaskView taskWithNormalizedTags = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after creation"));
        assertEquals("tag1,tag2", taskWithNormalizedTags.tagsCsv);
    }
}