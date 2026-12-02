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
        int taskId2 = api.create("Wash car", 2, "2024-01-01", "chores");
        api.setCompleted(taskId1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int taskId2 = api.create("Wash car", 2, "2024-01-01", "chores");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals(taskId1, shoppingTasks.get(0).id);

        List<Main.TaskView> choresTasks = api.list(null, null, null, "chores", null, null, null);
        assertEquals(1, choresTasks.size());
        assertEquals(taskId2, choresTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int taskId2 = api.create("Wash car", 2, "2024-01-01", "chores");
        int taskId3 = api.create("Call plumber", 5, "2024-01-15", "home");

        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());
        assertTrue(priority2To4Tasks.stream().anyMatch(task -> task.id == taskId1));
        assertTrue(priority2To4Tasks.stream().anyMatch(task -> task.id == taskId2));

        List<Main.TaskView> priority5Tasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
        assertEquals(taskId3, priority5Tasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int taskId2 = api.create("Wash car", 2, "2024-01-01", "chores");
        int taskId3 = api.create("Call plumber", 5, "2024-01-15", "home");

        List<Main.TaskView> dueBeforeJan15 = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBeforeJan15.size());
        assertTrue(dueBeforeJan15.stream().anyMatch(task -> task.id == taskId1));
        assertTrue(dueBeforeJan15.stream().anyMatch(task -> task.id == taskId2));

        List<Main.TaskView> dueAfterJan1 = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(2, dueAfterJan1.size());
        assertTrue(dueAfterJan1.stream().anyMatch(task -> task.id == taskId2));
        assertTrue(dueAfterJan1.stream().anyMatch(task -> task.id == taskId3));
    }

    @Test
    public void testDefaultSorting() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Wash car", 2, "2024-01-01", "chores");
        api.create("Call plumber", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id); // Buy groceries, 2023-12-31
        assertEquals(2, tasks.get(1).id); // Wash car, 2024-01-01
        assertEquals(3, tasks.get(2).id); // Call plumber, null due date
    }

    @Test
    public void testSummarize() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Wash car", 2, "2024-01-01", "chores");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-31|false|shopping,urgent\n2|Wash car|2|2024-01-01|false|chores", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 0, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 0, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 6, "2023-12-31", "shopping", "urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Buy groceries", 3, "invalid-date", "shopping", "urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}