import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");

        // Validate created task IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task 1", 4, "2024-02-15", "personal");
        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task 1", updatedTasks.get(0).title);
        assertEquals(4, updatedTasks.get(0).priority);
        assertEquals("2024-02-15", updatedTasks.get(0).dueIso);
        assertEquals("personal", updatedTasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals("Task 2", remainingTasks.get(0).title);
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Task 1", 3, "2024-01-10", "work");

        // Mark task as completed
        api.setCompleted(taskId, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(true, completedTasks.get(0).completed);

        // Mark task as incomplete
        api.setCompleted(taskId, false);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(false, incompleteTasks.get(0).completed);
    }

    @Test
    public void testFilterByCriteria() {
        // Create multiple tasks
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");
        int taskId3 = api.create("Task 3", 2, "2024-02-15", "work", "personal");

        // Filter tasks by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter tasks by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Task 1", workTasks.get(0).title);
        assertEquals("Task 3", workTasks.get(1).title);

        // Filter tasks by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task 2", highPriorityTasks.get(0).title);

        // Filter tasks by due date bounds
        List<Main.TaskView> upcomingTasks = api.list(false, null, null, null, "2024-01-31", "2024-02-16", null);
        assertEquals(1, upcomingTasks.size());
        assertEquals("Task 3", upcomingTasks.get(0).title);
    }

    @Test
    public void testSortingTasks() {
        // Create multiple tasks
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");
        int taskId3 = api.create("Task 3", 2, "2024-01-10", "work", "personal");

        // List tasks and check default sorting (dueDate ASC, priority DESC, id ASC)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(taskId3, sortedTasks.get(0).id); // Same date, highest priority
        assertEquals(taskId1, sortedTasks.get(1).id); // Same date, lower priority
        assertEquals(taskId2, sortedTasks.get(2).id); // Null due date, last
    }

    @Test
    public void testSummarizeTasks() {
        // Create multiple tasks
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        int taskId2 = api.create("Task 2", 5, null, "home");
        int taskId3 = api.create("Task 3", 2, "2024-01-10", "work", "personal");

        // Summarize tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        String expectedSummary = String.join("\n",
                "3|Task 3|2|2024-01-10|false|personal",
                "1|Task 1|3|2024-01-10|false|urgent",
                "2|Task 2|5||false|home");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title and priority
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-10", "work"));

        // Validate due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date", "work"));

        // Validate tag normalization
        int taskId = api.create("Task 1", 3, "2024-01-10", "Work ", " Urgent");
        List<Main.TaskView> taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("work,urgent", taskViews.get(0).tagsCsv);

        // Validate ID immutability
        int initialId = api.create("Task 2", 5, null, "home");
        assertThrows(IllegalArgumentException.class, () -> api.edit(initialId, "Task 2", 5, null, "new-id"));
    }
}