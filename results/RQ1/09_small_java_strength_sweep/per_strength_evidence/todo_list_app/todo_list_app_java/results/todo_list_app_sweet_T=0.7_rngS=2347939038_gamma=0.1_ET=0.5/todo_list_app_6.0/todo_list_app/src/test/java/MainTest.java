import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        // Initialize the API before each test
        api = new Main.API();
        api.reset(); // Ensures a clean state before each test
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null));
        assertNotNull(api.findById(id2).orElse(null));

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work", "Normal");

        // Verify edit
        Main.Task updatedTask = api.findById(id1).orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("updated work"));
        assertTrue(updatedTask.getTags().contains("normal"));

        // Delete task
        api.delete(id2);

        // Verify deletion
        assertNull(api.findById(id2).orElse(null));
    }

    @Test
    public void testSetCompletedFilterByCompleted() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set one task as completed
        api.setCompleted(id1, true);

        // Verify filtering by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).getId());

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id2, incompleteTasks.get(0).getId());
    }

    @Test
    public void testFilterByTagAndPriorityAndDueBounds() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, "2024-02-15", "Home");
        int id3 = api.create("Task C", 4, "2024-02-15", "Work", "Normal");

        // Filter by tag and priority range and due bounds
        List<Main.TaskView> filteredTasks = api.list(null, 3, 5, "work", "2024-02-15", "2024-01-10", null);

        // Verify filtering
        assertEquals(2, filteredTasks.size());
        assertNotNull(filteredTasks.stream().anyMatch(task -> task.getId() == id1));
        assertNotNull(filteredTasks.stream().anyMatch(task -> task.getId() == id3));
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        // List tasks sorted by default comparator
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        // Verify sorting order: dueDate asc (nulls last), priority desc, id asc
        assertEquals(3, sortedTasks.size());
        assertEquals(LocalDate.parse("2024-01-10"), sortedTasks.get(0).getDueIso());
        assertEquals(LocalDate.parse("2024-02-15"), sortedTasks.get(1).getDueIso());
        assertNull(sortedTasks.get(2).getDueIso());
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary format
        assertEquals(
                String.format("%d|Task A|3|2024-01-10|false|work%n%d|Task B|5||false|home", id1, id2),
                summary
        );
    }

    @Test
    public void testValidation() {
        // Validate priority range
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task Y", 3, "invalid-date"));
        assertEquals("Invalid date format, expected isoLocalDate", exception.getMessage());

        // Validate normalized tags
        int id = api.create("Task Z", 4, "2024-02-15", " TAG1 ", " tag2 ");
        Main.Task(task = api.findById(id).orElse(null);
        assertNotNull(task);
        assertTrue(task.getTags().contains("tag1"));
        assertTrue(task.getTags().contains("tag2"));
        assertEquals(2, task.getTags().size());
    }
}