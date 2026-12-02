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
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-03-15", "2024-03-20", null);
        assertEquals(2, dueTasks.size());
        assertEquals("Task C", dueTasks.get(0).title);
        assertEquals("Task D", dueTasks.get(1).title);
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task F", 3, "2024-04-01", "Tag1", "Tag2");
        Main.API.create("Task G", 5, null, "Tag3");
        Main.API.create("Task H", 2, "2024-04-02", "Tag1");

        // Default sort order: dueDate ascending (nulls last), priority descending, id ascending
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task G", sortedTasks.get(0).title); // Null dueDate comes first
        assertEquals("Task F", sortedTasks.get(1).title); // Same dueDate, higher priority
        assertEquals("Task H", sortedTasks.get(2).title); // Same dueDate, lower priority

        // Custom sort order (id ascending)
        List<Main.TaskView> customSortedTasks = Main.API.list(null, null, null, null, null, null, "id");
        assertEquals(3, customSortedTasks.size());
        assertEquals("Task F", customSortedTasks.get(0).title);
        assertEquals("Task G", customSortedTasks.get(1).title);
        assertEquals("Task H", customSortedTasks.get(2).title);
    }

    @Test
    public void testSummarization() {
        // Create tasks
        Main.API.create("Task I", 4, "2024-05-01", "TagA");
        Main.API.create("Task J", 2, "2024-05-02", "TagB", "TagC");
        Main.API.setCompleted(1, true);

        // Summarize tasks
        List<Main.TaskView> tasksToSummarize = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasksToSummarize);
        String expectedSummary = "1|Task I|4|2024-05-01|true|taga\n2|Task J|2|2024-05-02|false|tagb,tagc";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-06-01", "TagX");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task K", 6, "2024-06-02", "TagY");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task L", 3, "invalid-date", "TagZ");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format, expected ISO yyyy-MM-dd"));

        // Tag normalization
        int id = Main.API.create("Task M", 1, "2024-06-03", "  TAG1  ", "tag2", "  Tag2  ");
        Main.TaskView taskWithNormalizedTags = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after creation"));
        assertEquals("tag1,tag2", taskWithNormalizedTags.tagsCsv);
    }
}