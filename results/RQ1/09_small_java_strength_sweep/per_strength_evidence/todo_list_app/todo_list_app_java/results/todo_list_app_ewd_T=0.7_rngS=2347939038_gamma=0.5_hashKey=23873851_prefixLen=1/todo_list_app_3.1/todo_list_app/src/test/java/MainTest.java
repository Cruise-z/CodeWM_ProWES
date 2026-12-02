import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");

        // Verify edit changes
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals(false, updatedTask.completed);
        assertEquals("urgent,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);

        // Verify deletion
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark tasks as completed
        api.setCompleted(taskId1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Verify completion status
        Main.TaskView taskA = completedTasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals(true, taskA.completed);
    }

    @Test
    public void testFiltersAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home", "Personal");
        api.create("Task C", 2, null, "Work");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueDateTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        // Verify sorting: dueDate ascending (nulls last), priority descending, id ascending
        Main.TaskView taskA = sortedTasks.get(0);
        Main.TaskView taskC = sortedTasks.get(1);
        Main.TaskView taskB = sortedTasks.get(2);

        assertEquals(2, taskA.id); // Null dueDate comes first
        assertEquals(3, taskA.priority);

        assertEquals(1, taskC.id); // Lower priority after
        assertEquals(2, taskC.priority);

        assertEquals(3, taskB.id); // Highest id last
        assertEquals(5, taskB.priority);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home", "Personal");
        api.create("Task C", 2, null, "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
                "1|Task A|3|2024-01-10|open|urgent,work\n" +
                "2|Task B|5|2024-01-11|open|home,personal\n" +
                "3|Task C|2||open|work";

        // Verify summary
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
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid due date format, must be in ISO yyyy-MM-dd", exception.getMessage());

        // Valid scenario
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }

    @Test
    public void testReset() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-11", "Home");

        // Reset repository
        api.reset();

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        // Verify next id starts from 1 again
        int taskId = api.create("New Task", 2, "2024-01-12");
        assertEquals(1, taskId);
    }
}