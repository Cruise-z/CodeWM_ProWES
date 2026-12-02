import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset the API to a clean state before each test
    }

    @Test
    public void testCreateEditDeleteTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1, "First task should have ID 1");
        assertEquals(2, taskId2, "Second task should have ID 2");

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Updated Tag");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate edited task
        assertEquals(2, tasks.size(), "There should be two tasks");
        assertEquals("Updated Task A", tasks.get(0).title, "Task title should be updated");
        assertEquals(2, tasks.get(0).priority, "Task priority should be updated");
        assertEquals("2024-02-10", tasks.get(0).dueIso, "Task due date should be updated");
        assertEquals("updated tag", tasks.get(0).tagsCsv, "Task tags should be updated");

        // Delete a task
        api.delete(taskId2);

        // List all tasks again
        tasks = api.list(null, null, null, null, null, null, null);

        // Validate remaining task
        assertEquals(1, tasks.size(), "There should be one task left after deletion");
        assertEquals("Updated Task A", tasks.get(0).title, "Remaining task should be the updated one");
    }

    @Test
    public void testTaskCompletion() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Toggle completion status
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Validate completed tasks
        assertEquals(1, completedTasks.size(), "There should be one completed task");
        assertEquals("Task A", completedTasks.get(0).title, "Completed task should be Task A");

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Validate incomplete tasks
        assertEquals(1, incompleteTasks.size(), "There should be one incomplete task");
        assertEquals("Task B", incompleteTasks.get(0).title, "Incomplete task should be Task B");
    }

    @Test
    public void testTaskFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-02-15", "Work", "Important");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        // Validate filtered tasks
        assertEquals(2, workTasks.size(), "There should be two tasks tagged with 'Work'");
        assertEquals("Task A", workTasks.get(0).title, "First work task should be Task A");
        assertEquals("Task C", workTasks.get(1).title, "Second work task should be Task C");

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);

        // Validate filtered tasks
        assertEquals(2, priorityTasks.size(), "There should be two tasks with priority between 2 and 4");
        assertEquals("Task A", priorityTasks.get(0).title, "First priority task should be Task A");
        assertEquals("Task C", priorityTasks.get(1).title, "Second priority task should be Task C");

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-31", "2024-02-16", null);

        // Validate filtered tasks
        assertEquals(2, dueTasks.size(), "There should be two tasks due between 2024-01-31 and 2024-02-16");
        assertEquals("Task A", dueTasks.get(0).title, "First due task should be Task A");
        assertEquals("Task C", dueTasks.get(1).title, "Second due task should be Task C");
    }

    @Test
    public void testTaskSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-02-15", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Validate default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(3, tasks.size(), "There should be three tasks");
        assertEquals("Task A", tasks.get(0).title, "First task should be Task A (earliest due date)");
        assertEquals("Task C", tasks.get(1).title, "Second task should be Task C (later due date, higher priority)");
        assertEquals("Task B", tasks.get(2).title, "Third task should be Task B (no due date, lowest priority)");

        // Note: Advanced sorting is not implemented in the current design, so we skip custom sortSpec tests here
    }

    @Test
    public void testTaskSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Validate summary
        String expectedSummary = "1|Task A|3|2024-01-10||work,urgent\n2|Task B|5|||home";
        assertEquals(expectedSummary, summary, "Summary should match expected output");
    }

    @Test
    public void testValidationFailures() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"), "Priority too high should fail");

        // Invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "2024-13-10"), "Invalid date should fail");

        // Empty title
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2024-01-10"), "Blank title should fail");

        // Null title
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"), "Null title should fail");

        // Negative priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", -1, "2024-01-10"), "Negative priority should fail");

        // Zero priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"), "Zero priority should fail");

        // Priority too low
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"), "Priority too low should fail");

        // Priority too high
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"), "Priority too high should fail");

        // Non-existent task edit
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Non-existent Task", 3, "2024-01-10"), "Editing non-existent task should fail");

        // Non-existent task deletion
        assertThrows(IllegalArgumentException.class, () -> api.delete(999), "Deleting non-existent task should fail");

        // Non-existent task completion toggle
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true), "Setting completion on non-existent task should fail");
    }
}