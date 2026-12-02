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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 4, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Attempt to create task with null title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 2, "2024-01-12");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, "work", null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> tasksAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(taskId1, tasksAfterDelete.get(0).id);

        // Attempt to edit non-existent task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 1, "2024-01-13");
        });
        assertEquals("Task not found with id: 999", exception.getMessage());

        // Attempt to delete non-existent task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found with id: 999", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        api.setCompleted(2, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priority2to4Tasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priority2to4Tasks.size());
        assertEquals(1, priority2to4Tasks.get(0).id);
        assertEquals(3, priority2to4Tasks.get(1).id);

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueBeforeTasks.size());
        assertEquals(1, dueBeforeTasks.get(0).id);
        assertEquals(3, dueBeforeTasks.get(1).id);

        List<Main.TaskView> dueAfterTasks = api.list(false, null, null, null, null, "2024-01-09", null);
        assertEquals(1, dueAfterTasks.size());
        assertEquals(1, dueAfterTasks.get(0).id);

        // Default sort order (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // null dueDate last
        assertEquals(1, sortedTasks.get(1).id); // lower priority higher dueDate
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId1, true);
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5||todo|home", summary);

        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|done|urgent,work", summary);
    }
}