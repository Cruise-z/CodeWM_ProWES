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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 2, "2024-01-01", "reading");
        api.edit(id, "Finish reading book", 1, "2024-01-02", "book");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2024-01-02", taskView.dueIso);
        assertEquals("book", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 4, null, "housework");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Walk dog", 5, "2023-11-30", "pet");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 1, "2024-01-09", "work");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 1, 3, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals(1, tasks.get(0).priority);
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 1, "2024-01-09", "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", tasks.get(0).title); // Highest priority, earliest due date
        assertEquals("Task A", tasks.get(1).title); // Middle priority, middle due date
        assertEquals("Task B", tasks.get(2).title); // Lowest priority, no due date
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|pending|urgent,work\n2|Task B|5||done|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format. Expected ISO 8601 format (yyyy-MM-dd)", exception.getMessage());
    }
}