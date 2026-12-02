import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Workshop");

        // Validate edit
        Main.TaskView task1 = api.list(null, null, null, "workshop", null, null, null).get(0);
        assertEquals("Updated Task A", task1.title);
        assertEquals(2, task1.priority);
        assertEquals("2024-01-11", task1.dueIso);
        assertTrue(task1.tagsCsv.contains("workshop"));

        // Delete a task
        api.delete(taskId2);

        // Validate deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Work");

        // Toggle completion
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-10", "Home");
        api.create("Task C", 3, null, "Work");
        api.create("Task D", 1, "2024-01-11", "Home");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Null dueDate first
        assertEquals("Task B", tasks.get(1).title); // Same dueDate, higher priority
        assertEquals("Task A", tasks.get(2).title); // Same dueDate, same priority, lower id
        assertEquals("Task D", tasks.get(3).title);

        // List tasks with custom sorting by id (ascending)
        tasks = api.list(null, null, null, null, null, null, "id");
        assertEquals(4, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                 "2|Task B|2||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format"));

        // Valid tags
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "   URGENT   ", "home ");
        Main.TaskView task = api.list(null, null, null, "urgent", null, null, null).get(0);
        assertEquals("urgent,home", task.tagsCsv);
    }
}