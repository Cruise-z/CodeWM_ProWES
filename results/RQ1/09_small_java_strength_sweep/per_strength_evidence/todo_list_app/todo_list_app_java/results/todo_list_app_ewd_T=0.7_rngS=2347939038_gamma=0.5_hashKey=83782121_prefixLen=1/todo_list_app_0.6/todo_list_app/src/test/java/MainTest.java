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
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "essential");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2023-12-15", "reading");
        api.edit(taskId, "Finish reading book", 1, "2023-12-20", "reading", "done");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2023-12-20", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("done,reading", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 4, "2023-12-10", "housework");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Write report", 5, "2023-12-25", "work");
        api.setCompleted(taskId, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-15", "Work", "Personal");

        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 1, 3, "work", null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-15", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task C", tasks.get(0).title); // Highest priority, earliest due date
        assertEquals("Task A", tasks.get(1).title); // Next highest priority, next earliest due date
        assertEquals("Task B", tasks.get(2).title); // No due date, lowest priority
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}