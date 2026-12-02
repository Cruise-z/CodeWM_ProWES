import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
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
        assertEquals("", taskViews.get(1).dueIso);
        assertEquals("home", taskViews.get(1).tagsCsv);

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Important");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals(2, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);
        assertEquals("important", taskViews.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionToggle() {
        int taskId = api.create("Task C", 4, "2024-01-12", "Personal");
        List<Main.TaskView> taskViews;

        // Initial state: not completed
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(false, taskViews.get(0).completed);

        // Toggle to completed
        api.setCompleted(taskId, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(true, taskViews.get(0).completed);

        // Toggle back to not completed
        api.setCompleted(taskId, false);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(false, taskViews.get(0).completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-11", "Home", "Personal");
        int taskId3 = api.create("Task 3", 1, null, "Work");

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Filter by tag
        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);
        assertEquals("Task 3", taskViews.get(1).title);

        // Filter by priority range
        taskViews = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task 1", taskViews.get(0).title);

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-10", "Home", "Personal");
        int taskId3 = api.create("Task 3", 1, null, "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title); // 2024-01-10
        assertEquals("Task 1", taskViews.get(1).title); // 2024-01-11
        assertEquals("Task 3", taskViews.get(2).title); // null, lower priority

        taskViews = api.list(false, null, null, null, null, null, "priority desc");
        assertEquals(3, taskViews.size());
        assertEquals("Task 2", taskViews.get(0).title); // highest priority
        assertEquals("Task 1", taskViews.get(1).title);
        assertEquals("Task 3", taskViews.get(2).title); // lowest priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-10", "Home", "Personal");
        int taskId3 = api.create("Task 3", 1, null, "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5|2024-01-10|false|home,personal\n1|Task 1|3|2024-01-11|false|work\n3|Task 3|1||false|work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 4", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 5", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 6", 3, "invalid-date", "Work"));
    }
}