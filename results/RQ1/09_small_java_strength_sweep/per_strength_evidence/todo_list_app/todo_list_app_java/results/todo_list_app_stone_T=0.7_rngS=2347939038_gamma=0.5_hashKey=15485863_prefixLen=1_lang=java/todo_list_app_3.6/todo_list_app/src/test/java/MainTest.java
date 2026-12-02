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
        api.reset(); // Reset the repository and id generator
    }

    @Test
    public void testCrudOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        api.edit(taskId1, "Task A Updated", 4, "2024-01-11", "Work", "Important");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", taskViews.get(0).getTitle());
        assertEquals(4, taskViews.get(0).getPriority());

        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "Work");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task A", taskViews.get(0).getTitle());
        assertEquals("Task C", taskViews.get(1).getTitle());

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task B", taskViews.get(0).getTitle());

        taskViews = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task C", taskViews.get(0).getTitle());
        assertEquals("Task A", taskViews.get(1).getTitle());
    }

    @Test
    public void testSummarizer() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", summary);

        api.setCompleted(1, true);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("2|Task B|5|null|false|home", api.summarize(taskViews));

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", api.summarize(taskViews));
    }
}