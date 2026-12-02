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
        this.api = new Main.API(); // Get a new instance of the API
        api.reset(); // Reset the repository to start fresh
    }

    @Test
    public void testCrudAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        assertEquals(1, taskId1);

        // Attempt to create invalid task with wrong priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 0, "2024-01-11", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 6, "2024-01-11", "Work"));

        // Attempt to create invalid task with wrong due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, "   ", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 2", 3, null, "Work"));

        // Attempt to create invalid task with empty/bad title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Work"));

        // Create another task
        int taskId2 = api.create("Task 2", 5, null, "Home", "Personal");
        assertEquals(2, taskId2);

        // Validate ID immutability
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "Task 1 Edited", 3, "2024-01-11", new String[]{"Work"}));

        // Edit valid task
        api.edit(taskId1, "Task 1 Edited", 4, "2024-01-11", new String[]{"Work", "Important"});
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 1 Edited", taskViews.get(0).title);
        assertEquals(4, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testCompletionToggleFilterSort() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, null, "Home", "Personal");
        int taskId3 = api.create("Task 3", 2, "2024-01-01", "Work", "Personal");
        int taskId4 = api.create("Task 4", 1, "2024-01-01", "Home", "Work");

        // Toggle completion
        api.setCompleted(taskId1, true);

        // Filter and validate
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task 1 Edited", taskViews.get(0).title);
        assertEquals(4, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);

        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 3", taskViews.get(1).title);
        assertEquals("Task 4", taskViews.get(0).title); // Higher priority comes first due to descending priority order

        taskViews = api.list(false, 3, 3, "work", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task 3", taskViews.get(0).title);
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, null, "Home", "Personal");
        api.setCompleted(taskId1, true);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|personal|home\n3|Task 3|3|2024-01-01|false|personal|work\n4|Task 4|1|2024-01-01|false|work|personal\n2|Task 2|5||false|personal|home", summary);

        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("1|Task 1 Edited|4|2024-01-11|true|important|work", summary);

        taskViews = api.list(false, 1, 5, "work", "2024-01-31", "2024-01-01", null);
        summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|personal|home\n3|Task 3|3|2024-01-01|false|personal|work\n4|Task 4|1|2024-01-01|false|work|personal\n2|Task 2|5||false|personal|home", summary);

        taskViews = api.list(false, 1, 5, "work", null, null, "dueDate,priority,title,id");
        summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|personal|home\n3|Task 3|3|2024-01-01|false|personal|work\n4|Task 4|1|2024-01-01|false|work|personal\n2|Task 2|5||false|personal|home", summary);

        taskViews = api.list(false, 1, 5, "work", null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("2|Task 2|5||false|personal|home\n3|Task 3|3|2024-01-01|false|personal|work\n4|Task 4|1|2024-01-01|false|work|personal\n2|Task 2|5||false|personal|home", summary);
    }
}