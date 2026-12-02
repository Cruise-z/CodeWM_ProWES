import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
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
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A should exist");
        assertNotNull(api.findById(id2).orElse(null), "Task B should exist");

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated");
        Main.Task taskA = api.findById(id1).orElse(null);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.getTitle(), "Task A title should be updated");
        assertEquals(4, taskA.getPriority(), "Task A priority should be updated");
        assertEquals(LocalDate.parse("2024-02-15"), taskA.getDueDate(), "Task A due date should be updated");
        assertTrue(taskA.getTags().contains("updated"), "Task A should have updated tag");

        // Delete task
        api.delete(id2);
        assertFalse(api.findById(id2).isPresent(), "Task B should be deleted");

        // Verify list after delete
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size(), "Only one task should remain");
        assertEquals(id1, tasks.get(0).id, "Remaining task should be Task A");
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, null, "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null, "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        int id3 = api.create("Task C", 4, "2024-01-15", "Work");
        int id4 = api.create("Task D", 4, "2024-02-01", "Personal");

        // Complete tasks
        api.setCompleted(id2, true);

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size(), "Should have 3 incomplete tasks");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size(), "Should have 2 tasks with tag Work");

        // Filter by priority range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(2, priority4Tasks.size(), "Should have 2 tasks with priority 4");

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(3, dueBeforeTasks.size(), "Should have 3 tasks due before 2024-02-01");

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id1, sortedTasks.get(0).id, "First task should be Task A");
        assertEquals(id3, sortedTasks.get(1).id, "Second task should be Task C");
        assertEquals(id4, sortedTasks.get(2).id, "Third task should be Task D");
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Complete task
        api.setCompleted(id2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Task B|5||true|home";
        assertEquals(expectedSummary, summary, "Summary should match expected output");
    }

    private Main.Task findById(int id) {
        return api.findById(id).orElse(null);
    }
}