import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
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

        // Attempt to create invalid task with wrong priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11", "Home"));

        // Attempt to create invalid task with wrong due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "   ", "Home"));

        // Attempt to create invalid task with wrong title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-11", "Home"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11", "Home"));

        // Edit valid task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Personal");
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5||home\n1|Updated Task A|false|4|2024-01-11|personal,work", api.summarize(taskViews));

        // Delete task
        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5||home", api.summarize(taskViews));
    }

    @Test
    public void testCompletionAndFilters() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");

        // Toggle completion
        api.setCompleted(taskId1, true);
        List<Main.TaskView> taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task A|true|3|2024-01-10|work", api.summarize(taskViews));

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5|2024-01-11|home", api.summarize(taskViews));

        // Filter by completed
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task A|true|3|2024-01-10|work", api.summarize(taskViews));

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5|2024-01-11|home", api.summarize(taskViews));

        // Filter by tag
        taskViews = api.list(false, null, null, "home", null, null, null);
        assertEquals("2|Task B|false|5|2024-01-11|home", api.summarize(taskViews));

        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals("", api.summarize(taskViews));

        // Filter by priority range
        taskViews = api.list(false, 3, 5, null, null, null, null);
        assertEquals("2|Task B|false|5|2024-01-11|home", api.summarize(taskViews));

        taskViews = api.list(false, 1, 2, null, null, null, null);
        assertEquals("", api.summarize(taskViews));

        // Filter by due bounds
        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals("2|Task B|false|5|2024-01-11|home", api.summarize(taskViews));

        taskViews = api.list(false, null, null, null, "2024-01-09", "2024-01-09", null);
        assertEquals("", api.summarize(taskViews));
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 5, "2024-01-11", "Personal");
        int taskId4 = api.create("Task D", 4, null, "School");
        int taskId5 = api.create("Task E", 4, null, "School");

        // Default sort order: due asc (nulls last), priority desc, id asc
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5|2024-01-11|home\n3|Task C|false|5|2024-01-11|personal\n1|Task A|false|3|2024-01-10|work\n4|Task D|false|4||school\n5|Task E|false|4||school", api.summarize(taskViews));

        // Custom sort order: priority desc
        taskViews = api.list(false, null, null, null, null, null, "priodesc");
        assertEquals("2|Task B|false|5|2024-01-11|home\n3|Task C|false|5|2024-01-11|personal\n4|Task D|false|4||school\n5|Task E|false|4||school\n1|Task A|false|3|2024-01-10|work", api.summarize(taskViews));

        // Custom sort order: id asc
        taskViews = api.list(false, null, null, null, null, null, "idasc");
        assertEquals("1|Task A|false|3|2024-01-10|work\n2|Task B|false|5|2024-01-11|home\n3|Task C|false|5|2024-01-11|personal\n4|Task D|false|4||school\n5|Task E|false|4||school", api.summarize(taskViews));

        // Unknown sort specifier
        assertThrows(IllegalArgumentException.class, () -> api.list(false, null, null, null, null, null, "unknownspec"));
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2|Task B|false|5||home\n1|Task A|false|3|2024-01-10|work", api.summarize(taskViews));

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("", api.summarize(taskViews));

        api.setCompleted(taskId1, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task A|true|3|2024-01-10|work", api.summarize(taskViews));
    }
}