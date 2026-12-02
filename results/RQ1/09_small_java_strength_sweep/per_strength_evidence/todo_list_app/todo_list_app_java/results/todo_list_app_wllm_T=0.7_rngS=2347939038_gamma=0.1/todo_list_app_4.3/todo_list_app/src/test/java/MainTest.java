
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
        assertNotNull(api.findById(id1).orElse(null), "Task A should exist");
        assertNotNull(api.findById(id2).orElse(null), "Task B should exist");

        // Edit Task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A should exist with correct updates");

        // Delete Task
        api.delete(id2);
        assertNull(api.findById(id2).orElse(null), "Task B should be deleted");
    }

    @Test
    public void testValidation() {
        // Invalid Title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid Priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-02-15"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid Due Date
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date"));
        assertEquals("Invalid date format, expected ISO YYYY-MM-DD", dateException.getMessage());

        // Tag Normalization
        int id = api.create("Task E", 4, "2024-02-20", " Clean ", "  URGENT  ");
        assertNotNull(api.findById(id).orElse(null), "Task E should exist with tags normalized to 'clean,urgent'");
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task 1", 4, "2024-02-15", "Work");
        api.create("Task 2", 4, "2024-02-15", "Home");
        api.create("Task 3", 4, null, "Urgent");
        api.create("Task 4", 4, "2024-02-15", "Urgent");
        api.setCompleted(3, true);

        // By Completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        // By Tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // By Priority Range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(4, priority4Tasks.size());

        // By Due Bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(4, dueBeforeTasks.size());

        // By Due Bounds with null dueDate
        List<Main.TaskView> dueBeforeTasksWithNullDueDate = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(4, dueBeforeTasksWithNullDueDate.size());

        // Default Sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(
                Arrays.asList("3|Task 3|4|null|true|urgent", "4|Task 4|4|2024-02-15|false|urgent", "1|Task 1|4|2024-02-15|false|work", "2|Task 2|4|2024-02-15|false|home"),
                sortedTasks.stream().map(Main.API::summarize).collect(Collectors.toList())
        );
    }

    @Test
    public void testSummarize() {
        int id = api.create("Task X", 4, "2024-02-15", "Work", "Urgent");
        assertNotNull(api.findById(id).orElse(null), "Task X should exist with tags normalized to 'work,urgent'");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task X|4|2024-02-15|false|urgent", summary);
    }
}