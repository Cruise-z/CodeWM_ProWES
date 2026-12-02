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
        Main.API.edit(taskId2, null, null, "2024-02-15", "UpdatedHomeTag");

        // Verify edits
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);
        assertEquals("2024-02-15", tasks.get(1).dueIso);
        assertEquals("updatedhometag", tasks.get(1).tagsCsv);

        // Delete task
        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Attempt to edit task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId2, "   ", null, null);
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-01-15", "Work");

        // Set completion status
        Main.API.setCompleted(2, true);

        // List tasks with filtering and sorting
        List<Main.TaskView> tasks = Main.API.list(false, 1, 3, "work", "2024-01-15", "2024-01-10", null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals(3, tasks.get(0).priority);

        // List all tasks with default sorting
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task B", tasks.get(2).title);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-01-15", "Work");

        // Set completion status
        Main.API.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n2|Task B|5|null|true|home\n3|Task C|1|2024-01-15|false|work";
        assertEquals(expectedSummary, summary);
    }
}