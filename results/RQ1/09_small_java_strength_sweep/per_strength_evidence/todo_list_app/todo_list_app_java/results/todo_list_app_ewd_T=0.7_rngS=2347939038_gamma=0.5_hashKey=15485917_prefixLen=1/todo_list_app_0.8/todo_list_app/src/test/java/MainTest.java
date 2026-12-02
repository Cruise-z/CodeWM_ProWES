import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCRUDOperationsAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and sequential
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15", "Personal");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 4, "invalid-date", "Personal");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Personal");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-01", "Work", "Updated Tag");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-01", taskView.dueIso);
        assertEquals("updated tag,work", taskView.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == taskId2));

        // Attempt to edit deleted task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId2, "Should Fail", 3, "2024-01-15", "Personal");
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.create("Task D", 1, "2024-01-11", "Home", "Urgent");

        // Set completion states
        api.setCompleted(1, true);
        api.setCompleted(3, true);

        // Filter by completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(task -> task.completed));

        // Filter by tag
        List<Main.TaskView> workTagTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTagTasks.size());
        assertEquals("Task C", workTagTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priorityRangeTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityRangeTasks.size());
        assertEquals("Task A", priorityRangeTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals("Task A", dueBoundTasks.get(0).title);

        // Default sorting (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task B", sortedTasks.get(2).title);
        assertEquals("Task D", sortedTasks.get(3).title);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.create("Task D", 1, "2024-01-11", "Home", "Urgent");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task C|2|2024-01-09|false|personal,work\n" +
                               "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|5||false|home\n" +
                               "4|Task D|1|2024-01-11|false|home,urgent";
        assertEquals(expectedSummary, summary);
    }
}