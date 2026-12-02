import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Attempt to create invalid task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11", "Home"));

        // Attempt to create invalid task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Home"));

        // Attempt to create invalid task with invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Home"));

        // Edit valid task
        api.edit(taskId1, "Task A Updated", 4, "2024-01-11", "Work", "Important");
        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", taskViews.get(0).title);
        assertEquals(4, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task B", taskViews.get(0).title);

        // Attempt to delete non-existing task
        assertThrows(IllegalArgumentException.class, () -> api.delete(1));
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        int taskId4 = api.create("Task D", 1, "2024-01-11", "Home", "Shopping");

        // Toggle completion
        api.setCompleted(taskId1, true);
        List<Main.API.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task A", taskViews.get(0).title);
        assertEquals(true, taskViews.get(0).completed);

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Filter by tag
        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(1).title);
        assertEquals("Task C", taskViews.get(0).title);

        // Filter by priority range
        taskViews = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task C", taskViews.get(1).title);
        assertEquals("Task A", taskViews.get(0).title);

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(2, taskViews.size());
        assertEquals("Task C", taskViews.get(1).title);
        assertEquals("Task B", taskViews.get(0).title);

        // Default sorting
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task C", taskViews.get(0).title);
        assertEquals("Task B", taskViews.get(1).title);
        assertEquals("Task D", taskViews.get(2).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work", "Personal");
        int taskId4 = api.create("Task D", 1, "2024-01-11", "Home", "Shopping");

        List<Main.API.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("3|Task C|2|2024-01-09|false|personal,work\n2|Task B|5|null|false|home\n4|Task D|1|2024-01-11|false|shopping,home\n1|Task A|3|2024-01-10|false|urgent,work", summary);

        // Toggle completion for Task A
        api.setCompleted(taskId1, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", summary);
    }
}