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

        api.edit(id, "Finish reading book", 1, "2024-01-02", "book", "completed");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2024-01-02", taskView.dueIso);
        assertEquals("book,completed", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 4, null, "home");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertNull(api.findById(id));
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Write report", 5, "2024-02-01", "work");
        assertFalse(api.findById(id).get().isCompleted());

        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted());
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 1, 4, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
    }

    @Test
    public void testListWithSorting() {
        api.create("Task C", 1, "2024-01-15", "low");
        api.create("Task D", 5, "2024-01-10", "high");
        api.create("Task E", 3, null, "medium");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task D", tasks.get(0).title);
        assertEquals("Task E", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task F", 2, "2024-01-15", "meeting");
        api.create("Task G", 4, null, "report");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task F|2|2024-01-15|false|meeting\n2|Task G|4|null|false|report", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-31");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    private Main.Task findById(int id) {
        return api.repository.all().stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }
}