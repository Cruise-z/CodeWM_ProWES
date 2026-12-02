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
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11")); // invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-11")); // invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11")); // invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date")); // invalid date

        api.edit(taskId1, "Task A Updated", 4, null, "Work", "Personal");
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("1|Task A Updated|4|2024-01-10|false|personal,work", api.summarize(taskViews));

        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId1, "", 4)); // invalid title

        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2||Task B|5||home", api.summarize(taskViews));

        assertThrows(IllegalArgumentException.class, () -> api.delete(taskId1)); // task already deleted
    }

    @Test
    public void testCompletionToggleFilterSort() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-10", "Home", "Important");
        int taskId3 = api.create("Task 3", 2, null, "Work");

        api.setCompleted(taskId1, true);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2||Task 2|5|2024-01-10|false|important,home\n3||Task 3|2||false|work", api.summarize(taskViews));

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task 1|3|2024-01-11|true|work", api.summarize(taskViews));

        taskViews = api.list(false, 2, 5, "Work", null, null, null);
        assertEquals("2||Task 2|5|2024-01-10|false|important,home\n3||Task 3|2||false|work", api.summarize(taskViews));

        taskViews = api.list(false, null, null, null, "2024-01-11", "2024-01-01", null);
        assertEquals("2||Task 2|5|2024-01-10|false|important,home\n3||Task 3|2||false|work", api.summarize(taskViews));

        taskViews = api.list(false, null, null, null, null, null, "dueasc,priodesc");
        assertEquals("2||Task 2|5|2024-01-10|false|important,home\n3||Task 3|2||false|work\n1|Task 1|3|2024-01-11|true|work", api.summarize(taskViews));
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-10", "Home", "Important");
        int taskId3 = api.create("Task 3", 2, null, "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("2||Task 2|5|2024-01-10|false|important,home\n3||Task 3|2||false|work\n1|Task 1|3|2024-01-11|false|work", api.summarize(taskViews));

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("", api.summarize(taskViews));

        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task 1|3|2024-01-11|true|work", api.summarize(taskViews));
    }
}