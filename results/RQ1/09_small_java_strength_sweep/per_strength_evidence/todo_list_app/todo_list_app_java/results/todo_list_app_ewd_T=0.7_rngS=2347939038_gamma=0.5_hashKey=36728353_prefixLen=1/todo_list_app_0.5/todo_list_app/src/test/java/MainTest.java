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
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-10", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);

        // Attempt to delete non-existent task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task with ID 999 not found", exception.getMessage());
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Home");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Home");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Normalized tags
        int taskId = api.create("Task E", 3, "2024-01-20", "  Work ", "  Urgent  ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        api.create("Task F", 3, "2024-01-10", "Work");
        api.create("Task G", 5, "2024-01-20", "Home");
        api.create("Task H", 2, "2024-01-15", "Work");
        api.create("Task I", 4, "2024-01-25", "Personal");

        // Set completion status
        api.setCompleted(2, true);
        api.setCompleted(4, true);

        // Filter by completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
        assertEquals(4, completedTasks.get(1).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(3, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).id);

        // Filter by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-16", "2024-01-20", null);
        assertEquals(1, dueDateTasks.size());
        assertEquals(2, dueDateTasks.get(0).id);

        // Combine filters
        List<Main.TaskView> combinedTasks = api.list(false, 2, 5, "work", "2024-01-11", "2024-01-19", null);
        assertEquals(1, combinedTasks.size());
        assertEquals(3, combinedTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        // Create tasks with various attributes
        api.create("Task J", 3, "2024-01-10", "Work");
        api.create("Task K", 5, "2024-01-20", "Home");
        api.create("Task L", 2, "2024-01-15", "Work");
        api.create("Task M", 4, null, "Personal");

        // Default sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(3, tasks.get(0).id); // Due 2024-01-15
        assertEquals(1, tasks.get(1).id); // Due 2024-01-10
        assertEquals(2, tasks.get(2).id); // Due 2024-01-20
        assertEquals(4, tasks.get(3).id); // Due null

        // Sort by priority descending
        List<Main.TaskView> prioritySortedTasks = api.list(null, null, null, null, null, null, "priority");
        assertEquals(4, prioritySortedTasks.size());
        assertEquals(2, prioritySortedTasks.get(0).id); // Priority 5
        assertEquals(4, prioritySortedTasks.get(1).id); // Priority 4
        assertEquals(3, prioritySortedTasks.get(2).id); // Priority 3
        assertEquals(1, prioritySortedTasks.get(3).id); // Priority 2
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task N", 3, "2024-01-10", "Work");
        api.create("Task O", 5, null, "Home");

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task N|3|2024-01-10|false|work\n2|Task O|5|null|false|home";
        assertEquals(expectedSummary, summary);
    }
}