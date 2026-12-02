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
    public void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 2, null, "UpdatedTag");
        Main.API.edit(taskId2, null, null, "2024-02-15");

        // Retrieve tasks and check updates
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertTrue(tasks.get(0).tagsCsv.contains("updatedtag"));
        assertEquals("2024-02-15", tasks.get(1).dueIso);

        // Delete task
        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validation failures
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Work", "Personal");

        // Set completion status
        Main.API.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);

        // Filter by tag
        tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(3, tasks.get(0).priority);

        // Filter by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, tasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Work", "Personal");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null due date comes first
        assertEquals(1, tasks.get(1).id); // Next by priority desc
        assertEquals(3, tasks.get(2).id); // Finally by id asc

        // List tasks with custom sorting (default in this case)
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id);
        assertEquals(1, tasks.get(1).id);
        assertEquals(3, tasks.get(2).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Work", "Personal");

        // Set completion status
        Main.API.setCompleted(2, true);

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary =
                "2|Task B|true|5|null|home\n" +
                "1|Task A|false|3|2024-01-10|urgent\n" +
                "3|Task C|false|2|2024-01-15|personal";
        assertEquals(expectedSummary, summary);
    }
}