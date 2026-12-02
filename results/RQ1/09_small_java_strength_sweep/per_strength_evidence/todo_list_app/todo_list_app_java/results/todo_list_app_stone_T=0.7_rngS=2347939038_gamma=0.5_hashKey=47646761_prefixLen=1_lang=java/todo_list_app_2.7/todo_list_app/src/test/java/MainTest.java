import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCrudOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId2, "Task B Updated", 4, null, "Housework");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task B Updated", tasks.get(1).title);
        assertEquals(4, tasks.get(1).priority);
        assertEquals("housework", tasks.get(1).tagsCsv);

        // Delete task
        api.delete(taskId1);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(task -> task.completed));

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());
        assertTrue(highPriorityTasks.stream().allMatch(task -> task.priority >= 4));

        // Filter by due bounds
        List<Main.TaskView> dueBefore = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(2, dueBefore.size());
        assertTrue(dueBefore.stream().allMatch(task -> task.dueIso != null && LocalDate.parse(task.dueIso).isBefore(LocalDate.of(2024, 1, 10))));

        List<Main.TaskView> dueAfter = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(3, dueAfter.size());
        assertTrue(dueAfter.stream().allMatch(task -> task.dueIso == null || LocalDate.parse(task.dueIso).isAfter(LocalDate.of(2024, 1, 8))));
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // due 2024-01-09
        assertEquals("Task A", tasks.get(1).title); // due 2024-01-10
        assertEquals("Task B", tasks.get(2).title); // no due date, comes last

        // List tasks with custom sorting (not applicable here as no custom sorting is implemented)
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "custom");
        assertEquals(tasks, customSortedTasks); // falls back to default sorting
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 5, "2024-01-09", "Work", "Housework");

        // Mark tasks as completed
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.join(System.lineSeparator(),
                "1|Task A|3|2024-01-10|false|work,urgent",
                "2|Task B|5||true|home",
                "3|Task C|5|2024-01-09|false|work,housework");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Non-existent task edit
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 5, "2024-01-01", "Tag");
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        // Non-existent task delete
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        // Non-existent task setCompleted
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        // Non-existent task update
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.update(new Main.Task(999, "Nonexistent Task", false, 5, null, new TreeSet<>()));
        });
        assertEquals("Task with ID 999 does not exist.", exception.getMessage());

        // Invalid tag normalization
        List<Main.TaskView> tasks = api.create("Task A", 3, "2024-01-10", "Work", "   ", "Urgent", "WORK");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("work,urgent", tasks.get(0).tagsCsv); // tags are normalized and deduped
    }
}