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
    public void testCRUDOperations() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 1|Task 1|3|2024-01-10|false|important,work", taskViews.get(0).toString());
        assertEquals("Task 2|Task 2|5||false|home", taskViews.get(1).toString());

        api.edit(taskId1, "Updated Task 1", 2, null, "Work Updated");
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals("Task 1|Updated Task 1|2|2024-01-10|false|important,work,work updated", taskViews.get(0).toString());

        api.delete(taskId1);
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date", "Work"));
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, "2024-01-01", "Home", "Personal");
        int taskId3 = api.create("Task 3", 1, "2024-01-01", "Home", "Personal");
        int taskId4 = api.create("Task 4", 2, null, "Work");

        List<Main.TaskView> taskViews = api.list(false, 1, 3, "home", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 3|Task 3|1|2024-01-01|false|personal|home", taskViews.get(0).toString());
        assertEquals("Task 2|Task 2|5|2024-01-01|false|personal|home", taskViews.get(1).toString());

        taskViews = api.list(false, null, null, null, "2024-01-01", null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 3|Task 3|1|2024-01-01|false|personal|home", taskViews.get(0).toString());
        assertEquals("Task 2|Task 2|5|2024-01-01|false|personal|home", taskViews.get(1).toString());

        taskViews = api.list(false, null, null, null, null, "2024-01-01", null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 3|Task 3|1|2024-01-01|false|personal|home", taskViews.get(0).toString());
        assertEquals("Task 2|Task 2|5|2024-01-01|false|personal|home", taskViews.get(1).toString());

        taskViews = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, taskViews.size());
        assertEquals("Task 1|Task 1|3|2024-01-10|false|important,work", taskViews.get(0).toString());
        assertEquals("Task 4|Task 4|2||false|work", taskViews.get(1).toString());

        taskViews = api.list(true, null, null, null, null, null, null);
        assertEquals(0, taskViews.size());

        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(4, taskViews.size());
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Important");
        int taskId2 = api.create("Task 2", 5, "2024-01-01", "Home", "Personal");
        int taskId3 = api.create("Task 3", 1, "2024-01-01", "Home", "Personal");
        int taskId4 = api.create("Task 4", 2, null, "Work");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        String expectedSummary = String.join("\n",
                "Task 3|Task 3|1|2024-01-01|false|personal|home",
                "Task 2|Task 2|5|2024-01-01|false|personal|home",
                "Task 1|Task 1|3|2024-01-10|false|important|work",
                "Task 4|Task 4|2||false|work"
        );
        assertEquals(expectedSummary, summary);

        api.setCompleted(taskId1, true);

        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals("Task 1|Task 1|3|2024-01-10|true|important|work", summary);

        taskViews = api.list(false, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals(String.join("\n",
                "Task 3|Task 3|1|2024-01-01|false|personal|home",
                "Task 2|Task 2|5|2024-01-01|false|personal|home",
                "Task 4|Task 4|2||false|work"), 
                summary);

        taskViews = api.list(false, 1, 2, null, null, null, null);
        summary = api.summarize(taskViews);
        assertEquals(String.join("\n",
                "Task 3|Task 3|1|2024-01-01|false|personal|home"), 
                summary);

        taskViews = api.list(false, 4, 5, "home", "2024-01-02", null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Task 2|Task 2|5|2024-01-01|false|personal|home", taskViews.get(0).toString());
    }
}