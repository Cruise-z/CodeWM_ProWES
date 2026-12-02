import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Attempt to create invalid task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11"));

        // Attempt to create invalid task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11"));

        // Attempt to create invalid task with invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));

        // Edit task
        api.edit(taskId1, "Task A Updated", 4, "2024-01-12", "Work", "Important");
        assertEquals("Task A Updated", api.list(false, null, null, null, null, null, null).get(0).title);
        assertEquals(4, api.list(false, null, null, null, null, null, null).get(0).priority);

        // Delete task
        api.delete(taskId1);
        assertEquals(1, api.list(false, null, null, null, null, null, null).size());

        // Validate ID immutability
        assertEquals(taskId2, api.list(false, null, null, null, null, null, null).get(0).id);
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-12", "Work");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2to5Tasks = api.list(false, 2, 5, null, null, null, null);
        assertEquals(2, priority2to5Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBefore20240111 = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, dueBefore20240111.size());
        assertEquals(taskId1, dueBefore20240111.get(0).id);

        List<Main.TaskView> dueAfter20240111 = api.list(false, null, null, null, null, "2024-01-11", null);
        assertEquals(2, dueAfter20240111.size());

        // Default sort order: due asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(taskId1, sortedTasks.get(0).id);
        assertEquals(taskId3, sortedTasks.get(1).id);
        assertEquals(taskId2, sortedTasks.get(2).id);
    }

    @Test
    public void testDeterministicSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task A|3|2024-01-10|false|urgent,work\n%d|Task B|5|null|false|home",
                taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }
}