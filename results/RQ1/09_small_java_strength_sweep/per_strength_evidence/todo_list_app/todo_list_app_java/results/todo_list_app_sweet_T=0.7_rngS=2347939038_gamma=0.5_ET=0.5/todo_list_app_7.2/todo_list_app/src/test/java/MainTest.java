import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap code
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testApiCrudOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedWork");
        Main.TaskView updatedTaskA = api.list(null, null, null, "updatedwork", null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskA.title());
        assertEquals(4, updatedTaskA.priority());
        assertEquals("2024-02-15", updatedTaskA.dueIso());

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Ensure id immutability
        assertEquals(id1, updatedTaskA.id());
    }

    @Test
    void testApiFiltersAndSorting() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-01", "Personal");
        api.create("Normal Priority", 3, "2024-02-02", "Personal");
        api.create("High Priority", 5, "2024-02-03", "Personal");

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // Complete a task
        api.setCompleted(2, true);
        List<Main.TaskView> incompleteAfterMarkAsDone = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteAfterMarkAsDone.size());

        // Filter by completed again
        List<Main.TaskView> doneTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, doneTasks.size());

        // Filter by high priority
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 6, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        // Filter by date bounds
        List<Main.TaskView> withinDates = api.list(null, null, null, null, "2024-02-02", "2024-02-02", null);
        assertEquals(1, withinDates.size());

        // Sorting by default order
        List<Main.TaskView> defaultSortedTaskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(defaultSortedTaskViews.get(0).id(), 2); // Task with id 2 was completed and should be last
        assertEquals(defaultSortedTaskViews.get(0).dueIso(), "2024-02-02"); // Task with id 2 due date should be second
        assertEquals(defaultSortedTaskViews.get(2).dueIso(), "2024-02-03"); // Task with id 3 due date should be last
    }

    @Test
    void testApiSummarizesTaskListStably() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-01", "Personal");
        api.create("Normal Priority", 3, "2024-02-02", "Personal");
        api.create("High Priority", 5, "2024-02-03", "Personal");

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        // Summarize
        String summary = api.summarize(taskViews);
        assertEquals("""
                1|Low Priority|1|2024-02-01|false|personal
                2|Normal Priority|3|2024-02-02|false|personal
                3|High Priority|5|2024-02-03|false|personal
                """, summary);

        // Complete a task and re-summarize
        api.setCompleted(2, true);
        taskViews = api.list(null, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("""
                1|Low Priority|1|2024-02-01|false|personal
                3|High Priority|5|2024-02-03|false|personal
                2|Normal Priority|3|2024-02-02|true|personal
                """, summary);
    }

    @Test
    void testApiValidations() {
        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-01", "Personal"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        Throwable lowPriorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Lowest Priority", 0, "2024-02-01", "Personal"));
        assertEquals("Priority must be between 1 and 5", lowPriorityException.getMessage());

        Throwable highPriorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Highest Priority", 6, "2024-02-01", "Personal"));
        assertEquals("Priority must be between 1 and 5", highPriorityException.getMessage());

        // Validate date format
        Throwable dateFormatException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "invalid-date", "Personal"));
        assertTrue(dateFormatException.getMessage().startsWith("Invalid date format"));

        // Validate tag normalization
        int id = api.create("Normalize Tags", 2, "2024-02-01", "  Work", "  URGENT  ", "Personal");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("personal,urgent,work", task.tagsCsv());
    }
}