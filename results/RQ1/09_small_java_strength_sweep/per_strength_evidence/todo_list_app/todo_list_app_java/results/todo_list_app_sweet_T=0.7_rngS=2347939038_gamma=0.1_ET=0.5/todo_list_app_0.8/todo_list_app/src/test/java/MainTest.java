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
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-31", task.dueIso);
        assertEquals("shopping,urgent", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");

        api.edit(taskId, "Buy groceries and cook dinner", 5, "2024-01-01", "cooking");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries and cook dinner", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("cooking", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean the house", 2, "2024-01-01", "housework", "weekly");
        api.create("Write report", 5, null, "work", "important");

        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "shopping", "2024-01-01", "2023-12-31", null);
        assertEquals(1, filteredTasks.size());
        Main.TaskView task = filteredTasks.get(0);
        assertEquals("Buy groceries", task.title);
    }

    @Test
    public void testSortTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean the house", 2, "2024-01-01", "housework", "weekly");
        api.create("Write report", 5, null, "work", "important");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Write report", sortedTasks.get(0).title); // null dueDate comes first
        assertEquals("Clean the house", sortedTasks.get(1).title); // higher priority
        assertEquals("Buy groceries", sortedTasks.get(2).title); // lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean the house", 2, "2024-01-01", "housework", "weekly");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-31|pending|shopping,urgent\n2|Clean the house|2|2024-01-01|done|housework,weekly", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", null, null, "shopping", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 6, null, "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 3, "invalid-date", "shopping", "urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));
    }
}