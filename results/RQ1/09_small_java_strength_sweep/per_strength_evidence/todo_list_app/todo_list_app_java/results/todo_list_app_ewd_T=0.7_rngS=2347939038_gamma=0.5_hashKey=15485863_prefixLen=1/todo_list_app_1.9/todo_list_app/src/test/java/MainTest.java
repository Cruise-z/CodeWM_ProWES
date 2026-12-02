import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ids
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Personal");
        Main.TaskView updatedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-10", updatedTaskA.dueIso);
        assertEquals("personal,work", updatedTaskA.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).id);
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 2, "2024-01-15", "School");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set completed
        api.setCompleted(taskId, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set incomplete
        api.setCompleted(taskId, false);
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task D", 1, "2024-01-01", "Work");
        int taskId2 = api.create("Task E", 5, "2024-01-02", "Home");
        int taskId3 = api.create("Task F", 3, "2024-01-03", "Work");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Task D", workTasks.get(0).title);
        assertEquals("Task F", workTasks.get(1).title);

        // Filter by priority range
        List<Main.TaskView> priority2to4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priority2to4Tasks.size());
        assertEquals("Task D", priority2to4Tasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBefore20240102Tasks = api.list(null, null, null, null, "2024-01-02", null, null);
        assertEquals(2, dueBefore20240102Tasks.size());
        assertEquals("Task D", dueBefore20240102Tasks.get(0).title);
        assertEquals("Task E", dueBefore20240102Tasks.get(1).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task G", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task H", 5, null, "Home");
        int taskId3 = api.create("Task I", 3, "2024-01-09", "School");
        int taskId4 = api.create("Task J", 3, "2024-01-09", "Personal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task I", sortedTasks.get(0).title); // Due 2024-01-09, Priority 3
        assertEquals("Task J", sortedTasks.get(1).title); // Due 2024-01-09, Priority 3
        assertEquals("Task G", sortedTasks.get(2).title); // Due 2024-01-10, Priority 3
        assertEquals("Task H", sortedTasks.get(3).title); // Null due date, Priority 5
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task K", 1, "2024-01-11", "Work");
        int taskId2 = api.create("Task L", 2, "2024-01-12", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task K|1|2024-01-11|false|work\n2|Task L|2|2024-01-12|false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-13", "Work"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 0, "2024-01-13", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 6, "2024-01-13", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 3, "invalid-date", "Work"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}