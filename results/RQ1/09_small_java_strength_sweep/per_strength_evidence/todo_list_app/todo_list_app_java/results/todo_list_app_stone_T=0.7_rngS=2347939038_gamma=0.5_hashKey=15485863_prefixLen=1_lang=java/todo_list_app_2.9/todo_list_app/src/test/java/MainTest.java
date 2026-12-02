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
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate created tasks
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Task A Updated", 4, "2024-01-11", "Work", "Important");
        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", updatedTasks.get(0).title);
        assertEquals(4, updatedTasks.get(0).priority);
        assertEquals("2024-01-11", updatedTasks.get(0).dueIso);
        assertEquals("home,important,work", updatedTasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals("Task B", remainingTasks.get(0).title);
    }

    @Test
    public void testCompletionToggle() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set completion state
        api.setCompleted(taskId1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);
        assertEquals(true, completedTasks.get(0).completed);

        api.setCompleted(taskId2, true);
        List<Main.TaskView> allCompletedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, allCompletedTasks.size());
    }

    @Test
    public void testFiltering() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home", "Important");
        api.create("Task C", 2, "2024-01-12", "Work", "Personal");
        api.setCompleted(1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task C", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task B", highPriorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task B", dueTasks.get(0).title);
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, null, "Personal");
        api.create("Task D", 5, "2024-01-11", "Work");

        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task C", sortedTasks.get(0).title); // Null due date first
        assertEquals("Task A", sortedTasks.get(1).title); // Lower due date
        assertEquals("Task B", sortedTasks.get(2).title); // Same due date, higher priority
        assertEquals("Task D", sortedTasks.get(3).title); // Same due date, lower priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);

        api.setCompleted(taskId1, true);
        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "2024-01-10", ""));

        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task B", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task B", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task B", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task B", 3, "2024-01-10", ""));
    }

    @Test
    public void testIdImmutability() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertEquals(1, taskId);

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals(1, tasks.get(0).id);
        assertEquals(2, tasks.get(1).id);
    }
}