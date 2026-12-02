import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completed
        api.setCompleted(taskId1, true);

        // Validate completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    public void testFiltersAndSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Low");

        // Filter and sort
        List<Main.TaskView> filteredAndSorted = api.list(
                false,
                2,
                4,
                "work",
                "2024-01-11",
                "2024-01-08",
                "priority,asc"
        );

        // Validate results
        assertEquals(2, filteredAndSorted.size());
        assertEquals(taskId3, filteredAndSorted.get(0).id);
        assertEquals(taskId1, filteredAndSorted.get(1).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Low");

        // List tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize
        String summary = api.summarize(tasks);

        // Validate summary
        String expectedSummary = String.format("%d|Task C|2|2024-01-09|false|low,work\n" +
                                              "%d|Task A|3|2024-01-10|false|urgent,work\n" +
                                              "%d|Task B|5||false|home",
                                              taskId3, taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Valid task
        api.create("Valid Task", 3, "2024-01-10", "Work", "Urgent");
    }
}