import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("", tasks.get(1).dueIso);
    }

    @Test
    public void testEditAndDeleteTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-01-11", "UpdatedTag");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(id2);

        // List tasks again
        tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 1, "2024-01-12", "Work");

        // Mark a task as completed
        api.setCompleted(id2, true);

        // List tasks by completion
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        tasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
        assertTrue(tasks.get(0).completed);

        // Filter by tag
        tasks = api.list(null, null, null, "Work", null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = api.list(null, 1, 3, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        // Filter by due bounds
        LocalDate dueAfter = LocalDate.of(2024, 1, 11);
        LocalDate dueBefore = LocalDate.of(2024, 1, 12);
        tasks = api.list(null, null, null, null, dueBefore, dueAfter, null);

        // Assertions
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions
        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                               "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 0, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 1, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Validate title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 1, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }
}