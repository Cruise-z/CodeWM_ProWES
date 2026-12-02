import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap and initialize resources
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

        // Delete a task
        api.delete(id2);
        assertFalse(api.repository.findById(id2).isPresent());

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Updated Task A", taskViews.get(0).title);

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("1|Updated Task A|4|2024-02-15||updatedwork", summary);
    }

    @Test
    void testCompletion() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-03-20", "Personal");
        int id2 = api.create("Task D", 4, "2024-04-30", "Office");

        // Complete a task
        api.setCompleted(id1, true);
        Main.Task completedTask = api.repository.findById(id1).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTask.isCompleted());

        // List completed tasks
        List<Main.TaskView> completedTaskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTaskViews.size());
        assertTrue(completedTaskViews.get(0).completed);

        // List uncompleted tasks
        List<Main.TaskView> uncompletedTaskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, uncompletedTaskViews.size());
        assertFalse(uncompletedTaskViews.get(0).completed);
    }

    @Test
    void testFiltering() {
        // Create tasks
        api.create("Meeting", 4, "2024-02-20", "Office", "Important");
        api.create("Groceries", 2, "2024-02-25", "Personal");
        api.create("Project Review", 5, "2024-02-30", "Office");

        // Filter by tag
        List<Main.TaskView> officeTasks = api.list(null, null, null, "office", null, null, null);
        assertEquals(2, officeTasks.size());
        assertTrue(officeTasks.stream().anyMatch(task -> task.tagsCsv.contains("office")));

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(lowPriorityTasks.get(0).priority, 2);

        // Filter by due date bounds
        List<Main.TaskView> upcomingTasks = api.list(null, null, null, null, "2024-02-28", "2024-02-20", null);
        assertEquals(2, upcomingTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-20", "Personal");
        api.create("High Priority", 5, null, "Office");
        api.create("Medium Priority", 3, "2024-02-30", "Office");

        // List tasks and check default sorting
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals("High Priority", taskViews.get(0).title); // Priority 5, due date null
        assertEquals("Medium Priority", taskViews.get(1).title); // Priority 3, due date 2024-02-30
        assertEquals("Low Priority", taskViews.get(2).title); // Priority 1, due date 2024-02-20

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("2|High Priority|5|||office\n3|Medium Priority|3|2024-02-30|||office\n1|Low Priority|1|2024-02-20|||personal", summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-20", "Personal"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-20", "Personal"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Validate date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 2, "invalid-date", "Personal"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", dateException.getMessage().substring(0, 42));

        // Validate tag pattern
        List<Main.TaskView> taskViews = api.list(null, null, null, "invalid-tag", null, null, null);
        assertEquals(0, taskViews.size());
    }
}