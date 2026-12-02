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
    public void testCrudOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, null, "Work", "Important");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals(4, taskViews.get(0).priority);
        assertEquals("work,important", taskViews.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionAndFilters() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Set task completed
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task B", taskViews.get(0).title);

        // Filter by tag
        taskViews = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by priority range
        taskViews = api.list(null, 1, 4, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by due bounds
        taskViews = api.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 3, "2024-01-09", "Work", "Urgent");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", taskViews.get(0).title);
        assertEquals("Task A", taskViews.get(1).title);
        assertEquals("Task B", taskViews.get(2).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        assertEquals("1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||true|home", summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO 8601 (yyyy-MM-dd)", exception.getMessage());

        // Edit with invalid title
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Edit with invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Edit with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO 8601 (yyyy-MM-dd)", exception.getMessage());
    }
}