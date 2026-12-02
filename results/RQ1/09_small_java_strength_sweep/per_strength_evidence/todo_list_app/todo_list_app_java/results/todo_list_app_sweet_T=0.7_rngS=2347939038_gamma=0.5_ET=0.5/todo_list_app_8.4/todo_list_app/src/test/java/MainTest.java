import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Initialize without side effects
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testLifecycle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incremental
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedWork");
        Main.Task updatedTaskA = api.repository.findById(id1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTaskA.getTitle());
        assertEquals(4, updatedTaskA.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTaskA.getDueDate());
        assertTrue(updatedTaskA.getTags().contains("updatedwork"));

        // Complete a task
        api.setCompleted(id2, true);
        Main.Task completedTaskB = api.repository.findById(id2).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTaskB.isCompleted());

        // Delete a task
        api.delete(id1);
        assertFalse(api.repository.findById(id1).isPresent());

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, "UpdatedWork", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(id2, taskViews.get(0).id); // Note: id2 is not deleted

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5||true|home", summary);
    }

    @Test
    void testValidation() {
        // Validate priority range
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 0,));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate empty title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 2,));
        assertEquals("Title cannot be blank", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage().substring(0, 19)); // Truncate stack trace info

        // Validate tag normalization
        int id = api.create("Normalize Tags", 2, null, "  Work", "Urgent ", "  Work ");
        Main.Task task = api.repository.findById(id).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(task.getTags().contains("work"));
        assertTrue(task.getTags().contains("urgent"));
        assertEquals(2, task.getTags().size());
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-30");
        api.create("Normal Priority", 3, "2024-02-30");
        api.create("High Priority", 5, "");

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // Filter by high priority
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        // Filter by date bounds
        List<Main.TaskView> datedTasks = api.list(null, null, null, null, "2024-02-30", "2024-02-30", null);
        assertEquals(2, datedTasks.size());

        // Custom sort (default comparator in this case)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, Main.Sorters.DEFAULT_COMPARATOR.toString());
        assertEquals(highPriorityTasks.get(0).id, sortedTasks.get(0).id); // Expected high priority task first

        // Summarize
        String summary = api.summarize(sortedTasks);
        assertEquals("""
                3|High Priority|5||false|
                1|Low Priority|1|2024-02-30|false|work urgent
                2|Normal Priority|3|2024-02-30|false|work urgent""", summary);
    }
}