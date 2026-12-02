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
        List<Main.TaskView> dueBeforeMay = Main.API.list(null, null, null, null, "2024-05-01", null, null);
        assertEquals(2, dueBeforeMay.size());

        List<Main.TaskView> dueAfterApril = Main.API.list(null, null, null, null, null, "2024-04-01", null);
        assertEquals(2, dueAfterApril.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-06-01", "Travel");
        Main.API.create("Task G", 4, "2024-06-01", "Travel");
        Main.API.create("Task H", 4, null, "Travel");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task F", tasks.get(0).title);
        assertEquals("Task G", tasks.get(1).title);
        assertEquals("Task H", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task I", 1, "2024-07-01", "Meeting");
        Main.API.create("Task J", 2, "2024-07-02", "Call");
        Main.API.create("Task K", 3, null, "Email");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task I|1|2024-07-01|false|meeting\n" +
                                "2|Task J|2|2024-07-02|false|call\n" +
                                "3|Task K|3||false|email";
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
            Main.API.create("Invalid Priority", 6, "2024-08-02", "InvalidPriority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "invalid-date", "InvalidDate");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Normalization of tags
        int id = Main.API.create("Normalize Tags", 3, "2024-08-03", " Tag1 ", " TAG2 ", "tag3");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after creation"));
        assertEquals("tag1,tag2,tag3", task.tagsCsv);
    }
}