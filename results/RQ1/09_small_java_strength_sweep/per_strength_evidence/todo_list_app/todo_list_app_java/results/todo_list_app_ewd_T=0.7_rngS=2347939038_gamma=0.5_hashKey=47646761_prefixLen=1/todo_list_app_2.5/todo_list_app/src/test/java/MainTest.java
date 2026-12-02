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
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Personal");
        api.create("Task D", 1, "2024-01-01", "Work", "Urgent");
        api.create("Task E", 4, "2024-01-09", "Home", "Chore");
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // Ensure that Main.main does not cause any exceptions
    }

    @Test
    public void testCrudOperations() {
        int taskId = api.create("Task F", 5, "2024-01-15", "Shopping");
        assertEquals(6, taskId);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(6, allTasks.size());

        api.edit(taskId, "Task F Updated", 4, "2024-01-16", "Shopping");
        List<Main.TaskView> updatedTask = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, updatedTask.size());
        assertEquals("Task F Updated", updatedTask.get(0).title);
        assertEquals("2024-01-16", updatedTask.get(0).dueIso);

        api.delete(taskId);
        List<Main.TaskView> deletedTask = api.list(null, null, null, null, null, null, null);
        assertEquals(5, deletedTask.size());
    }

    @Test
    public void testCompletionAndFilters() {
        api.setCompleted(2, true);
        api.setCompleted(4, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(4, workTasks.size());

        List<Main.TaskView> priorityTasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(3, priorityTasks.size());

        List<Main.TaskView> dueDateTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-01", null);
        assertEquals(4, dueDateTasks.size());
    }

    @Test
    public void testSorting() {
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(5, sortedTasks.size());
        assertEquals("Task C", sortedTasks.get(0).title);
        assertEquals("Task D", sortedTasks.get(1).title);
        assertEquals("Task A", sortedTasks.get(2).title);
        assertEquals("Task E", sortedTasks.get(3).title);
        assertEquals("Task B", sortedTasks.get(4).title);
    }

    @Test
    public void testSummarize() {
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|||personal,urgent\n2|Task B|5||done|home\n3|Task C|2|2024-01-01|||personal,work\n4|Task D|1|2024-01-01|done|urgent,work\n5|Task E|4|2024-01-09|||chore,home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task H", 5, "invalid-date"));
        assertEquals("Invalid ISO date format.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(99, "Task X", 5, "2024-01-10"));
        assertEquals("Task with id 99 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 5, "invalid-date"));
        assertEquals("Invalid ISO date format.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(99, null, 5, "2024-01-10"));
        assertEquals("Task with id 99 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(99, null, null, null));
        assertEquals("Task with id 99 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.setCompleted(99, true));
        assertEquals("Task with id 99 does not exist.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.delete(99));
        assertEquals("Task with id 99 does not exist.", exception.getMessage());
    }
}