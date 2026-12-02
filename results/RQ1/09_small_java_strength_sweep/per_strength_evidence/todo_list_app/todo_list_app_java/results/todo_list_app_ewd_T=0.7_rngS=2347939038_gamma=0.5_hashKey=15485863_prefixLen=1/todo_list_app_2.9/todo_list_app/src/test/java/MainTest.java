import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate created tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals(3, taskViews.get(0).priority);
        assertEquals("2024-01-10", taskViews.get(0).dueIso);
        assertEquals("work,urgent", taskViews.get(0).tagsCsv);

        assertEquals("Task B", taskViews.get(1).title);
        assertEquals(5, taskViews.get(1).priority);
        assertEquals(null, taskViews.get(1).dueIso);
        assertEquals("home", taskViews.get(1).tagsCsv);

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-02-15", "Important");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals(2, taskViews.get(0).priority);
        assertEquals("2024-02-15", taskViews.get(0).dueIso);
        assertEquals("important", taskViews.get(0).tagsCsv);

        // Delete tasks
        api.delete(taskId2);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark task as completed
        api.setCompleted(taskId1, true);
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals(true, taskViews.get(0).completed);

        // Unmark task as completed
        api.setCompleted(taskId1, false);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(0, taskViews.size());
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        // Filter by tag
        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by priority range
        taskViews = api.list(false, 1, 3, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task B", taskViews.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-01", "Home");
        int taskId3 = api.create("Task C", 5, null, "Personal");
        int taskId4 = api.create("Task D", 1, "2024-01-01", "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task B", taskViews.get(0).title); // Due date ascending, Task B comes first
        assertEquals("Task D", taskViews.get(1).title); // Same due date, higher priority comes first
        assertEquals("Task A", taskViews.get(2).title); // Same due date and priority, lower ID comes first
        assertEquals("Task C", taskViews.get(3).title); // Null due date comes last
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5||false|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10"));

        // Invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));

        // Invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));

        // Valid tags
        int taskId = api.create("Task A", 3, "2024-01-10", "Work ", " Urgent");
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("work,urgent", taskViews.get(0).tagsCsv);

        // Editing task with invalid values
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-10"));
    }

    @Test
    public void testIdImmutability() {
        int taskId = api.create("Task A", 3, "2024-01-10");
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        int initialId = taskViews.get(0).id;

        api.edit(taskId, "Updated Task A", 2, "2024-02-15");
        taskViews = api.list(false, null, null, null, null, null, null);
        int editedId = taskViews.get(0).id;

        assertEquals(initialId, editedId); // ID remains the same
    }
}