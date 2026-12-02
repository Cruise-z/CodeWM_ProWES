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
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(2, dueDateTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        // Verify sort order (due asc, nulls last, then priority desc, then id asc)
        Main.TaskView taskA = sortedTasks.get(0);
        Main.TaskView taskC = sortedTasks.get(1);
        Main.TaskView taskB = sortedTasks.get(2);

        assertEquals(2, taskA.id); // null dueDate last
        assertEquals(1, taskC.id); // lower dueDate, higher priority, lower id
        assertEquals(3, taskB.id); // higher id as last tie-breaker
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Personal");
        api.create("Task C", 2, "2024-01-09", "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
                "1|Task A|3|2024-01-10|false|urgent,work\n" +
                "3|Task C|2|2024-01-09|false|work\n" +
                "2|Task B|5||false|home,personal";
        
        // Verify summary format and stability
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        // Invalid date format
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid due date format, must be in ISO yyyy-MM-dd", e2.getMessage());

        // Valid input, should pass without exception
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}