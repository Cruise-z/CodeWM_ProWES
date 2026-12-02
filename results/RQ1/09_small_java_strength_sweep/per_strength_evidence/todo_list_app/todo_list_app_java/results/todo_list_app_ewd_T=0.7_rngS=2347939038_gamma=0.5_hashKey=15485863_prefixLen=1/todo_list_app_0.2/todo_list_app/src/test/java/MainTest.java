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
    public void testFilterByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int taskId2 = api.create("Clean house", 2, "2024-01-01", "housework");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId1, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, "2024-01-01", "housework");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals("shopping,urgent", shoppingTasks.get(0).tagsCsv);

        List<Main.TaskView> houseworkTasks = api.list(null, null, null, "housework", null, null, null);
        assertEquals(1, houseworkTasks.size());
        assertEquals("housework", houseworkTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, "2024-01-01", "housework");
        api.create("Call mom", 4, "2024-01-02", "personal");

        List<Main.TaskView> priority2to3Tasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priority2to3Tasks.size());

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, "2024-01-01", "housework");
        api.create("Call mom", 4, "2024-01-02", "personal");

        List<Main.TaskView> tasksBefore20240101 = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, tasksBefore20240101.size());

        List<Main.TaskView> tasksAfter20240101 = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(2, tasksAfter20240101.size());
    }

    @Test
    public void testSorting() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, "2024-01-01", "housework");
        api.create("Call mom", 4, null, "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Call mom", tasks.get(0).title); // Null due date comes first
        assertEquals("Buy groceries", tasks.get(1).title); // Due date 2023-12-31
        assertEquals("Clean house", tasks.get(2).title); // Due date 2024-01-01

        List<Main.TaskView> sortedByPriority = api.list(null, null, null, null, null, null, "priority");
        assertEquals(3, sortedByPriority.size());
        assertEquals("Call mom", sortedByPriority.get(0).title); // Priority 4
        assertEquals("Buy groceries", sortedByPriority.get(1).title); // Priority 3
        assertEquals("Clean house", sortedByPriority.get(2).title); // Priority 2

        List<Main.TaskView> sortedById = api.list(null, null, null, null, null, null, "id");
        assertEquals(3, sortedById.size());
        assertEquals("Buy groceries", sortedById.get(0).title); // ID 1
        assertEquals("Clean house", sortedById.get(1).title); // ID 2
        assertEquals("Call mom", sortedById.get(2).title); // ID 3
    }

    @Test
    public void testSummarize() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, "2024-01-01", "housework");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-31|false|shopping,urgent\n2|Clean house|2|2024-01-01|false|housework", summary);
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

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "2023-12-31", "   ", "urgent");
        });
        assertEquals("Tag cannot be null or blank", exception.getMessage());
    }
}