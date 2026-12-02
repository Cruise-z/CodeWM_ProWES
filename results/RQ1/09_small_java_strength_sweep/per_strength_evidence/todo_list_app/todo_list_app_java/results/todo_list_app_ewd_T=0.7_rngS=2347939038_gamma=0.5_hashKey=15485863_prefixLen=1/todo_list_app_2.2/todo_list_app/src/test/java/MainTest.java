import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        // Create another valid task
        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId2);

        // Attempt to create invalid task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11"));

        // Attempt to create invalid task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11"));

        // Attempt to create invalid task with invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));

        // Edit valid task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-12", "Work", "Important");
        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|null|Work", taskViews.get(1).toString());
        assertEquals("1|Updated Task A|false|2024-01-12|true|important,work", taskViews.get(0).toString());

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("2|Task B|false|null|Work", taskViews.get(0).toString());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.API.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("2|Task B|true|null|Home", completedTasks.get(0).toString());

        // Filter by tag
        List<Main.API.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("1|Task A|false|2024-01-10|true|urgent,work", workTasks.get(0).toString());

        // Filter by priority range
        List<Main.API.TaskView> priority3Tasks = api.list(false, 3, 3, null, null, null, null);
        assertEquals(1, priority3Tasks.size());
        assertEquals("1|Task A|false|2024-01-10|true|urgent,work", priority3Tasks.get(0).toString());

        // Filter by due bounds
        List<Main.API.TaskView> dueBeforeTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, dueBeforeTasks.size());
        assertEquals("1|Task A|false|2024-01-10|true|urgent,work", dueBeforeTasks.get(0).toString());

        // Default sort order
        List<Main.API.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|true|null|Home", sortedTasks.get(0).toString());
        assertEquals("1|Task A|false|2024-01-10|true|urgent,work", sortedTasks.get(1).toString());
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // Summarize
        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("1|Task A|false|2024-01-10|false|urgent,work\n2|Task B|true|null|true|home", summary);
    }
}