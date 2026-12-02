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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and immutable
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Work");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-12", "Work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Attempt to create task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "2024-01-32", "Work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format. Expected ISO yyyy-MM-dd"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "UpdatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-10", tasks.get(0).dueIso);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Ensure task is deleted
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId2, "Should Fail", 5, null, "Home");
        });
        assertTrue(exception.getMessage().contains("Task not found with id: 2"));
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-20", "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-15", "Work", "Personal");

        // Toggle completion
        api.setCompleted(taskId2, true);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Filter by completed
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        // Filter by tag
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);

        // Filter by due bounds
        tasks = api.list(null, null, null, null, "2024-01-16", "2024-01-20", null);
        assertEquals(2, tasks.size());

        // Default sorting (due asc, nulls last; then priority desc; then id asc)
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task B", tasks.get(2).title);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-20", "Home");
        int taskId3 = api.create("Task C", 1, "2024-01-15", "Work", "Personal");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                "2|Task B|5|2024-01-20|true|home\n" +
                                "3|Task C|1|2024-01-15|false|personal,work";
        assertEquals(expectedSummary, summary);
    }
}