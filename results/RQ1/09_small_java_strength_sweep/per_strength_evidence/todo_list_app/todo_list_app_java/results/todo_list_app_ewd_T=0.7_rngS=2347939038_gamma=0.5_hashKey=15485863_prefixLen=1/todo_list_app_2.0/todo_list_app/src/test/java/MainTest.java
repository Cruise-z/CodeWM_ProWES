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
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ids
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|null|5|false|home", api.summarize(taskViews));

        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals("1|Updated Task A|2024-02-10|4|false|important,work", api.summarize(taskViews));

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|null|5|false|home", api.summarize(taskViews));
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 2, "2024-01-15", "Personal");
        assertFalse(api.list(true, null, null, null, null, null, null).isEmpty());

        api.setCompleted(taskId, true);
        assertTrue(api.list(true, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task D", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task E", 5, "2024-01-01", "Home");
        int taskId3 = api.create("Task F", 4, null, "Personal");

        // Filter by completed
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task E|2024-01-01|5|false|home\n1|Task D|2024-01-10|3|false|urgent,work\n3|Task F|null|4|false|personal", api.summarize(taskViews));

        // Filter by tag
        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals("1|Task D|2024-01-10|3|false|urgent,work", api.summarize(taskViews));

        // Filter by priority range
        taskViews = api.list(false, 3, 5, null, null, null, null);
        assertEquals("2|Task E|2024-01-01|5|false|home\n1|Task D|2024-01-10|3|false|urgent,work", api.summarize(taskViews));

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals("2|Task E|2024-01-01|5|false|home", api.summarize(taskViews));

        // Sort by default (dueDate asc, priority desc, id asc)
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task E|2024-01-01|5|false|home\n1|Task D|2024-01-10|3|false|urgent,work\n3|Task F|null|4|false|personal", api.summarize(taskViews));
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "invalid-date", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task G", 0, "2024-01-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task H", 6, "2024-01-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task J", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task K", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task K|null|5|false|home\n1|Task J|2024-01-10|3|false|urgent,work", api.summarize(taskViews));

        api.setCompleted(taskId1, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task J|2024-01-10|3|true|urgent,work", api.summarize(taskViews));
    }
}