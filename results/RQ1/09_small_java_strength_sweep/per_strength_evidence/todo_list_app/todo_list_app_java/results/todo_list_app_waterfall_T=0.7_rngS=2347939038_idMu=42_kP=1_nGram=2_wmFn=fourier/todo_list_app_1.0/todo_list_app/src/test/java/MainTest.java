import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-15", "Work", "Important");

        // List tasks to check edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskView1 = tasks.stream().filter(task -> task.id == taskId1).findFirst().orElse(null);
        assertNotNull(taskView1);
        assertEquals("Updated Task A", taskView1.title);
        assertEquals(4, taskView1.priority);
        assertEquals("2024-02-15", taskView1.dueIso);
        assertEquals("important,work", taskView1.tagsCsv);

        // Delete task
        api.delete(taskId2);

        // List tasks to check deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // List non-completed tasks
        List<Main.TaskView> nonCompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, nonCompletedTasks.size());
        assertEquals(taskId2, nonCompletedTasks.get(0).id);
    }

    @Test
    void testFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 1, "2024-01-15", "Work", "Meeting");
        api.create("Task D", 2, "2024-01-01", "Home", "Shopping");

        // Filter by completed (none completed yet)
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Filter by tag
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());

        // Filter by priority range
        tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, tasks.size());

        // Filter by due bounds
        tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, tasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-15", "Work", "Meeting");
        api.create("Task D", 2, "2024-01-01", "Home", "Shopping");

        // List tasks to check sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task D", tasks.get(0).title); // dueDate 2024-01-01
        assertEquals("Task A", tasks.get(1).title); // dueDate 2024-01-10
        assertEquals("Task C", tasks.get(2).title); // dueDate 2024-01-15
        assertEquals("Task B", tasks.get(3).title); // dueDate null
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks to summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                 "2|Task B|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Valid task creation
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
    }
}