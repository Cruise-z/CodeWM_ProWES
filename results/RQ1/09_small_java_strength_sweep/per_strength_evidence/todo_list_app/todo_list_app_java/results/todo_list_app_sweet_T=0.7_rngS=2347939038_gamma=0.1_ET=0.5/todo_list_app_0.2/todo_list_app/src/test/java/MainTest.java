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
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Validate edited task
        Main.TaskView taskView1 = tasks.stream().filter(task -> task.id == taskId1).findFirst().orElse(null);
        assertNotNull(taskView1);
        assertEquals("Updated Task A", taskView1.title);
        assertEquals(4, taskView1.priority);
        assertEquals("2024-02-10", taskView1.dueIso);
        assertEquals("home,personal,work", taskView1.tagsCsv);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completion state
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(taskId1, priorityTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-01", null);
        assertEquals(1, dueTasks.size());
        assertEquals(taskId1, dueTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-10", "Personal");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(taskId2, tasks.get(0).id); // dueDate ascending
        assertEquals(taskId1, tasks.get(1).id); // priority descending
        assertEquals(taskId3, tasks.get(2).id); // id ascending

        // List tasks with custom sorting
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "priority asc,dueDate desc");
        assertEquals(3, customSortedTasks.size());
        assertEquals(taskId3, customSortedTasks.get(0).id); // priority ascending
        assertEquals(taskId1, customSortedTasks.get(1).id); // dueDate descending
        assertEquals(taskId2, customSortedTasks.get(2).id); // id ascending
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n2|Task B|5||false|home";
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
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Valid task
        int validTaskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertEquals(1, validTaskId);
    }
}