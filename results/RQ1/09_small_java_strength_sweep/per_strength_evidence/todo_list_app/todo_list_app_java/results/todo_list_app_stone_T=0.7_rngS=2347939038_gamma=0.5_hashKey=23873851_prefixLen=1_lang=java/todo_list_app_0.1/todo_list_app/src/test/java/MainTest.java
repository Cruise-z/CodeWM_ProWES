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
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");

        api.edit(taskId, "Buy groceries and cook dinner", 4, "2023-12-02", "shopping", "cooking");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Buy groceries and cook dinner", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("cooking,shopping", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Walk dog", 2, "2023-12-02", "pet");
        api.create("Finish report", 5, null, "work");

        List<Main.TaskView> tasksByPriority = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, tasksByPriority.size());

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, tasksByTag.size());

        List<Main.TaskView> tasksByDueDate = api.list(null, null, null, null, "2023-12-01", null, null);
        assertEquals(1, tasksByDueDate.size());

        List<Main.TaskView> tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasksByCompleted.size());
    }

    @Test
    public void testSummarize() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Walk dog", 2, "2023-12-02", "pet");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-01|false|errand,shopping\n2|Walk dog|2|2023-12-02|false|pet", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 0, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "errand");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format for due date: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 0, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 6, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 3, "invalid-date", "shopping", "errand");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format for due date: invalid-date"));
    }
}