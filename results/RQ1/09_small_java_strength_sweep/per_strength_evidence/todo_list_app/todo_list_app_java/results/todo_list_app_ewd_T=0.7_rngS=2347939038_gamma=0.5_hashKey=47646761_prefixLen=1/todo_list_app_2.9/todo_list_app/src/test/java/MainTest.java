import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        // Create another valid task
        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Edit existing task
        api.edit(taskId1, "Task A (Updated)", 5, "2024-01-20", "Work", "Important");
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A (Updated)", taskViews.get(0).title);
        assertEquals(5, taskViews.get(0).priority);
        assertEquals("2024-01-20", taskViews.get(0).dueIso);
        assertEquals("important,work", taskViews.get(0).tagsCsv);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format. Expected ISO 8601 (yyyy-MM-dd).", exception.getMessage());

        // Delete task
        api.delete(taskId2);
        taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    void testCompletionAndFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home");
        api.create("Task C", 2, "2024-01-15", "Work", "Personal");

        // Toggle completion
        api.setCompleted(1, true);

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by tag
        taskViews = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals("Task C", taskViews.get(1).title);

        // Filter by priority range
        taskViews = api.list(null, 2, 5, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task C", taskViews.get(0).title);
        assertEquals("Task B", taskViews.get(1).title);

        // Filter by due bounds
        taskViews = api.list(null, null, null, null, "2024-01-15", "2024-01-20", null);
        assertEquals(2, taskViews.size());
        assertEquals("Task C", taskViews.get(0).title);
        assertEquals("Task B", taskViews.get(1).title);
    }

    @Test
    void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-15", "Work", "Personal");

        // Default sorting
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals("Task C", taskViews.get(1).title);
        assertEquals("Task B", taskViews.get(2).title);

        // Sort by title
        taskViews = api.list(null, null, null, null, null, null, "title:asc");
        assertEquals(3, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals("Task B", taskViews.get(1).title);
        assertEquals("Task C", taskViews.get(2).title);

        // Sort by priority
        taskViews = api.list(null, null, null, null, null, null, "priority:desc");
        assertEquals(3, taskViews.size());
        assertEquals("Task B", taskViews.get(0).title);
        assertEquals("Task A", taskViews.get(1).title);
        assertEquals("Task C", taskViews.get(2).title);

        // Sort by id
        taskViews = api.list(null, null, null, null, null, null, "id:asc");
        assertEquals(3, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals("Task B", taskViews.get(1).title);
        assertEquals("Task C", taskViews.get(2).title);
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home");
        api.create("Task C", 2, "2024-01-15", "Work", "Personal");

        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|2024-01-20|false|home\n3|Task C|2|2024-01-15|false|personal,work", summary);
    }
}