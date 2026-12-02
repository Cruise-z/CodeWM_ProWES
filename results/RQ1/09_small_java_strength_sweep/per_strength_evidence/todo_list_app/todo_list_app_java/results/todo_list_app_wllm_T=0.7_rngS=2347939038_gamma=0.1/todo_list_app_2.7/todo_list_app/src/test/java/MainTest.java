import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(id1, 1);
        assertEquals(id2, 2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work", "Updated Urgent");

        // Verify edit
        Main.TaskView taskView1 = new Main.TaskView(api.findById(id1).orElseThrow());
        assertEquals("Updated Task A", taskView1.getTitle());
        assertEquals(4, taskView1.getPriority());
        assertEquals("2024-02-15", taskView1.getDueIso());
        assertEquals("updated home,updated urgent,updated work", taskView1.getTagsCsv());

        // Delete task
        api.delete(id2);

        // Verify deletion
        assertFalse(api.findById(id2).isPresent());
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date"));
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testCompletionAndFiltering() {
        // Create tasks
        api.create("Task E", 3, "2024-01-15", "Work");
        api.create("Task F", 4, "2024-02-20", "Home");
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task F", completedTasks.get(0).getTitle());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task E", workTasks.get(0).getTitle());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-25", "2024-02-15", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task F", dueTasks.get(0).getTitle());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task G", 4, "2024-02-15", "Work");
        api.create("Task H", 3, "2024-02-15", "Home");
        api.create("Task I", 4, "2024-02-15", "Study");
        api.create("Task J", 4, null, "Travel");

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task J", sortedTasks.get(0).getTitle()); // Null due date first
        assertEquals("Task G", sortedTasks.get(1).getTitle()); // Due date 2024-02-15, priority 4
        assertEquals("Task I", sortedTasks.get(2).getTitle()); // Due date 2024-02-15, priority 4
        assertEquals("Task H", sortedTasks.get(3).getTitle()); // Due date 2024-02-15, priority 3

        // Custom sorting (not implemented in this example)
        // List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "custom-sort-spec");
        // Implement Sorters.parseSortSpec if needed
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task K", 4, "2024-02-15", "Work");
        api.create("Task L", 3, "2024-02-15", "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("3|Task K|4|2024-02-15|false|work\n4|Task L|3|2024-02-15|false|home", summary);
    }

    private Main.Task findById(int id) {
        return api.repository.findById(id).orElse(null);
    }
}