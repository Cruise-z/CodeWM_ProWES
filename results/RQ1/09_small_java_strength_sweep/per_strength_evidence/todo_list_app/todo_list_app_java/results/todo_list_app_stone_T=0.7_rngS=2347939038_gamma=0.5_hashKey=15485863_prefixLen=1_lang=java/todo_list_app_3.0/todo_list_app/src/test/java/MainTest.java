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
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).stream()
                .filter(taskView -> taskView.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Task A Updated", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("work,important", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> tasksAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(taskId2, tasksAfterDelete.get(0).id);
    }

    @Test
    public void testValidation() {
        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-12", "Work"));

        // Attempt to create a task with an invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "   ", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, null, "Work"));

        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-12", "Work"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks
        api.create("Task 1", 3, "2024-01-10", "Work", "Personal");
        api.create("Task 2", 5, "2024-01-11", "Home");
        api.create("Task 3", 2, null, "Work");
        api.create("Task 4", 4, "2024-01-11", "Home", "Shopping");

        // Filter and list tasks
        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 1", filteredTasks.get(0).title);
        assertEquals(3, filteredTasks.get(0).priority);
        assertEquals("2024-01-10", filteredTasks.get(0).dueIso);
        assertEquals("personal,work", filteredTasks.get(0).tagsCsv);

        // Toggle completion and filter again
        api.setCompleted(filteredTasks.get(0).id, true);
        filteredTasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(0, filteredTasks.size());

        // Sort tasks by default criteria
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task 3", sortedTasks.get(0).title); // null due date first
        assertEquals("Task 1", sortedTasks.get(1).title); // 2024-01-10
        assertEquals("Task 2", sortedTasks.get(2).title); // 2024-01-11, lower priority
        assertEquals("Task 4", sortedTasks.get(3).title); // 2024-01-11, higher priority
    }

    @Test
    public void testSummarization() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task A|3|2024-01-10|false|urgent,work\n%d|Task B|5||false|home", taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }
}