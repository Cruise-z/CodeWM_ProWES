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

        // Default sort order: dueDate asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task G", sortedTasks.get(0).title); // Null dueDate, highest priority
        assertEquals("Task F", sortedTasks.get(1).title); // Earliest dueDate
        assertEquals("Task H", sortedTasks.get(2).title); // Next earliest dueDate
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task I", 3, "2024-05-01", "TagA");
        Main.API.create("Task J", 1, null, "TagB");

        // Summarize tasks
        List<Main.TaskView> tasksToSummarize = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasksToSummarize);
        assertEquals("3|Task I|3|2024-05-01|false|taga\n4|Task J|1||false|tagb", summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task K", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task L", 3, "invalid-date"));
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());

        // Tag normalization
        Main.API.create("Task M", 2, "2024-02-10", "  TAG1 ", "tag2  ");
        Main.TaskView normalizedTask = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.title.equals("Task M"))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("tag1,tag2", normalizedTask.tagsCsv);
    }
}