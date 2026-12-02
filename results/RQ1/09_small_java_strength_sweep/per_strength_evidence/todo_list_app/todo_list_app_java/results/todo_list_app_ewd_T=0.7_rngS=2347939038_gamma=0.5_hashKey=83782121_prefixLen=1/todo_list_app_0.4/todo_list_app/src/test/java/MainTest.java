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
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-01", task.dueIso);
        assertEquals("shopping,urgent", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");

        api.edit(taskId, "Buy groceries and cook dinner", 5, "2023-12-02", "shopping", "cooking");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries and cook dinner", task.title);
        assertEquals(5, task.priority);
        assertEquals("2023-12-02", task.dueIso);
        assertEquals("cooking,shopping", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListWithFilters() {
        int task1Id = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        int task2Id = api.create("Read book", 5, null, "leisure");
        api.setCompleted(task2Id, true);

        List<Main.TaskView> tasks = api.list(false, 2, 5, "shopping", "2023-12-31", "2023-11-01", null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(task1Id, task.id);
        assertEquals("Buy groceries", task.title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        api.create("Read book", 5, null, "leisure");
        api.create("Clean room", 2, "2023-11-30", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-01||shopping,urgent\n" +
                     "2|Read book|5|||leisure\n" +
                     "3|Clean room|2|2023-11-30||home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "shopping", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-01", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "urgent");
        });
        assertEquals("Invalid date format. Expected yyyy-MM-dd", exception.getMessage());
    }
}