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

        // Validate IDs are unique and sequential
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-12", "Personal", "Important");

        // Delete task
        api.delete(taskId2);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-12", tasks.get(0).dueIso);
        assertEquals("important,personal", tasks.get(0).tagsCsv);
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 4, "2024-02-15", "School");

        // Initially not completed
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set completed
        api.setCompleted(taskId, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);

        // Set not completed
        api.setCompleted(taskId, false);
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task D", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task E", 5, null, "Home");
        api.create("Task F", 1, "2024-01-11", "Personal");
        api.create("Task G", 2, "2024-01-12", "Personal");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Work", workTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-12", null);
        assertEquals(2, dueTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-11", sortedTasks.get(1).dueIso);
        assertEquals("2024-01-12", sortedTasks.get(2).dueIso);
        assertNull(sortedTasks.get(3).dueIso); // Null due date last
    }

    @Test
    public void testSummarization() {
        api.create("Task H", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task I", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task H|3|2024-01-10|false|urgent,work\n2|Task I|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task J", 6, "2024-01-10", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task K", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Valid creation
        int taskId = api.create("Task L", 3, "2024-01-10", "Valid");
        assertNotNull(taskId);
    }
}