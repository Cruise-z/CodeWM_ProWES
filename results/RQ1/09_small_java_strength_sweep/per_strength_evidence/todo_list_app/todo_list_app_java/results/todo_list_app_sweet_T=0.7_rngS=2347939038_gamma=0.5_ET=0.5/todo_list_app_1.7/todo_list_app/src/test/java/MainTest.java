import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // Validate edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertTrue(tasks.get(0).tagsCsv.contains("important"));
        assertTrue(tasks.get(0).tagsCsv.contains("work"));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate invalid creation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 6, "invalid-date", "InvalidTag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-03-01", "Personal");
        api.create("Task D", 5, "2024-02-28", "Work");
        api.create("Task E", 4, "2024-03-02", "Shopping");

        // Complete a task
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task D", completedTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task D", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-01", "2024-03-02", null);
        assertEquals(2, dueTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title);
        assertEquals("Task E", sortedTasks.get(1).title);
        assertEquals("Task D", sortedTasks.get(2).title);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 3, "2024-04-01", "Meeting");
        api.create("Task G", 1, "2024-04-02", "Call");
        api.create("Task H", 2, null, "Project");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task F|3|2024-04-01|false|meeting\n" +
                                 "4|Task G|1|2024-04-02|false|call\n" +
                                 "5|Task H|2||false|project";
        assertEquals(expectedSummary, summary);
    }
}