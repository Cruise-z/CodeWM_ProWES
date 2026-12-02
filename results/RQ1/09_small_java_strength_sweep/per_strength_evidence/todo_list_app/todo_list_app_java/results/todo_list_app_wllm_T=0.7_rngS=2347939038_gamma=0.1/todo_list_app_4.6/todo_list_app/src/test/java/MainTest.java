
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
        // Create Task
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A not found");
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");

        // Edit Task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A not found");
        assertEquals("Updated Task A", api.findById(id1).orElseThrow().getTitle(), "Title of Task A not updated correctly");
        assertEquals(4, api.findById(id1).orElseThrow().getPriority(), "Priority of Task A not updated correctly");
        assertNotNull(api.findById(id1).orElseThrow().getDueDate(), "Due date of Task A not updated correctly");
        assertTrue(api.findById(id1).orElseThrow().getTags().contains("updated"), "Updated tag not found in Task A");
        assertTrue(api.findById(id1).orElseThrow().getTags().contains("normal"), "Normal tag not found in Task A");

        // Delete Task
        api.delete(id2);
        assertFalse(api.findById(id2).isPresent(), "Task B should be deleted");
    }

    @Test
    public void testValidation() {
        // Invalid Title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid Priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid Due Date
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 4, "invalid-date"));
        assertEquals("Invalid date format, expected yyyy-MM-dd", dateException.getMessage());
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        // Create Tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 4, "2024-02-15", "Personal");
        int id3 = api.create("Task C", 5, null, "Urgent");

        // Toggle Completion
        api.setCompleted(id2, true);
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");
        assertTrue(api.findById(id2).orElseThrow().isCompleted(), "Completion state of Task B not toggled correctly");

        // Filter by Completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size(), "Incorrect number of incomplete tasks");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "Incorrect number of completed tasks");

        // Filter by Tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size(), "Incorrect number of 'Work' tagged tasks");

        // Filter by Priority Range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4Tasks.size(), "Incorrect number of tasks with priority 4");

        // Filter by Due Bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(1, dueBeforeTasks.size(), "Incorrect number of tasks due before 2024-02-01");

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-01", null);
        assertEquals(2, dueAfterTasks.size(), "Incorrect number of tasks due after 2024-02-01");
    }

    @Test
    public void testSorting() {
        // Create Tasks
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Normal");
        api.create("Task C", 4, "2024-02-15", "Normal");
        api.create("Task D", 4, null, "Normal");

        // Verify Sorted Order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size(), "Incorrect number of tasks");

        // Verify sort order: dueDate (nulls last) > priority desc > id asc
        assertEquals("3", tasks.get(0).getIdStr(), "Incorrect order of Task D (id 3)");
        assertEquals("1", tasks.get(1).getIdStr(), "Incorrect order of Task A (id 1)");
        assertEquals("2", tasks.get(2).getIdStr(), "Incorrect order of Task B (id 2)");
        assertEquals("4", tasks.get(3).getIdStr(), "Incorrect order of Task C (id 4)");
    }

    @Test
    public void testSummarize() {
        // Create Tasks
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Task B", 4, null, "Normal");
        api.create("Task C", 4, "2024-02-15", "Normal");

        // Verify Summary
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|4|2024-02-15|false|urgent\n" +
            "2|Task B|4||false|normal\n" +
            "3|Task C|4|2024-02-15|false|normal";
        assertEquals(expectedSummary, summary, "Incorrect summary format or content");
    }

    // Additional utility method to get ID as String for comparison
    private static class TaskViewSummary {
        private final Main.TaskView taskView;

        public TaskViewSummary(Main.TaskView taskView) {
            this.taskView = taskView;
        }

        public String getIdStr() {
            return String.valueOf(taskView.getId());
        }
    }
}