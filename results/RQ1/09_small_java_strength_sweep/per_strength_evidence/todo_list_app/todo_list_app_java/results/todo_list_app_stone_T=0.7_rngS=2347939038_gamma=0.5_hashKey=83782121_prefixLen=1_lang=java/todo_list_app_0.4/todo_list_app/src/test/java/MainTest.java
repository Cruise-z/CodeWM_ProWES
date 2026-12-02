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
        assertEquals(false, task.completed);
        assertEquals("shopping,urgent", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2024-01-15", "reading");
        api.edit(taskId, "Finish reading book", 4, "2024-01-20", "reading", "done");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Finish reading book", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-20", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("done,reading", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Go to gym", 1, "2023-12-25", "fitness");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Pay bills", 5, null, "finance");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals(true, task.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        Main.TaskView task = filteredTasks.get(0);
        assertEquals("Task A", task.title);

        filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        task = filteredTasks.get(0);
        assertEquals("Task B", task.title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 1, "2024-01-12", "task");
        api.create("Task B", 5, "2024-01-11", "task");
        api.create("Task A", 3, null, "task");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task B", sortedTasks.get(0).title);
        assertEquals("Task C", sortedTasks.get(1).title);
        assertEquals("Task A", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task X", 2, "2023-12-31", "test");
        api.create("Task Y", 4, null, "test");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task X|2|2023-12-31||test\n2|Task Y|4||done|test", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "invalid");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2023-12-31", "valid");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-31", "valid");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "valid");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
}