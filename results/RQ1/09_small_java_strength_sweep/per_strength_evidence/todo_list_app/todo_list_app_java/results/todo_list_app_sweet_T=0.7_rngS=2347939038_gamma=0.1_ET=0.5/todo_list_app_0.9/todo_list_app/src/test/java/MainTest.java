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
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        assertEquals(1, id);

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
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");

        api.edit(id, "Buy groceries and cook dinner", 4, "2024-01-01", "shopping", "cooking");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries and cook dinner", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("cooking,shopping", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int id2 = api.create("Read book", 5, null, "leisure");
        api.setCompleted(id2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Buy groceries", pendingTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Read book", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Read book", 5, null, "leisure");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals("Buy groceries", shoppingTasks.get(0).title);

        List<Main.TaskView> leisureTasks = api.list(null, null, null, "leisure", null, null, null);
        assertEquals(1, leisureTasks.size());
        assertEquals("Read book", leisureTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Read book", 5, null, "leisure");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Read book", highPriorityTasks.get(0).title);

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("Buy groceries", mediumPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Read book", 5, "2024-01-01", "leisure");

        List<Main.TaskView> tasksBefore2024 = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, tasksBefore2024.size());
        assertEquals("Buy groceries", tasksBefore2024.get(0).title);

        List<Main.TaskView> tasksAfter2023 = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(1, tasksAfter2023.size());
        assertEquals("Read book", tasksAfter2023.get(0).title);
    }

    @Test
    public void testSortDefault() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Read book", 5, "2024-01-01", "leisure");
        api.create("Clean room", 4, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Clean room", tasks.get(0).title); // null due date comes first
        assertEquals("Buy groceries", tasks.get(1).title); // earlier due date
        assertEquals("Read book", tasks.get(2).title); // later due date
    }

    @Test
    public void testSummarize() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int id2 = api.create("Read book", 5, null, "leisure");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-31|pending|shopping,urgent\n2|Read book|5||done|leisure", summary);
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
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}