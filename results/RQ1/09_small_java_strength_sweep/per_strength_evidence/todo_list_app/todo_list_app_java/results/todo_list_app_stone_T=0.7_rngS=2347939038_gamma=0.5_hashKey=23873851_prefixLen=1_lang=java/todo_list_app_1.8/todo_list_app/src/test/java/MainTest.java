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

        // Validate creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 1, "2024-02-15", "Personal");

        // Mark task as completed
        api.setCompleted(taskId, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Mark task as not completed
        api.setCompleted(taskId, false);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFiltering() {
        api.create("Task D", 3, "2024-01-20", "Work");
        api.create("Task E", 2, "2024-01-15", "Home");
        api.create("Task F", 5, null, "Work", "Urgent");

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date before and after
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-16", "2024-01-19", null);
        assertEquals(1, dueDateTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task G", 3, "2024-01-25", "Work");
        api.create("Task H", 2, "2024-01-20", "Home");
        api.create("Task I", 2, "2024-01-20", "Work");
        api.create("Task J", 5, null, "Urgent");

        // Default sorting: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("2024-01-20", sortedTasks.get(0).dueIso);
        assertEquals(2, sortedTasks.get(0).priority);
        assertEquals(2, sortedTasks.get(0).id);
        assertEquals("2024-01-20", sortedTasks.get(1).dueIso);
        assertEquals(2, sortedTasks.get(1).priority);
        assertEquals(3, sortedTasks.get(1).id);
        assertEquals("2024-01-25", sortedTasks.get(2).dueIso);
        assertEquals(3, sortedTasks.get(2).priority);
        assertEquals(1, sortedTasks.get(2).id);
        assertNull(sortedTasks.get(3).dueIso);
        assertEquals(5, sortedTasks.get(3).priority);
        assertEquals(4, sortedTasks.get(3).id);
    }

    @Test
    public void testSummarize() {
        api.create("Task K", 3, "2024-01-25", "Work");
        api.create("Task L", 2, "2024-01-20", "Home");
        api.create("Task M", 2, "2024-01-20", "Work");
        api.create("Task N", 5, null, "Urgent");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary =
                "2|Task L|2|2024-01-20||\n" +
                "3|Task M|2|2024-01-20||\n" +
                "1|Task K|3|2024-01-25||\n" +
                "4|Task N|5|||urgent";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-25", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 6, "2024-01-25", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().contains("Invalid date format"));

        // Valid creation
        api.create("Task Q", 3, "2024-01-25", "Work");
    }
}