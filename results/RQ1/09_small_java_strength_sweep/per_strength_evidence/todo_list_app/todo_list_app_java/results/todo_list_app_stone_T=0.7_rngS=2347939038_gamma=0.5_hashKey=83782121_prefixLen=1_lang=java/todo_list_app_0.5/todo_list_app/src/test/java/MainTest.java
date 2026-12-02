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
        int taskId = api.create("Read book", 5, null, "learning");
        api.edit(taskId, "Finish reading book", 4, "2024-01-15", "reading", "complete");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Finish reading book", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("complete,reading", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 2, "2023-12-01", "home");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Write report", 1, "2023-11-30", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals(true, task.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task 1", 3, "2023-12-10", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task 1", 3, "2023-12-10", "work", "urgent");
        api.create("Task 2", 5, null, "home", "urgent");
        api.create("Task 3", 2, "2023-12-15", "shopping");

        List<Main.TaskView> urgentTasks = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(2, urgentTasks.size());

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task 1", 1, "2023-12-10", "work");
        api.create("Task 2", 3, null, "home");
        api.create("Task 3", 5, "2023-12-15", "shopping");

        List<Main.TaskView> priority1To3 = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3.size());

        List<Main.TaskView> priority4To5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task 1", 3, "2023-12-10", "work");
        api.create("Task 2", 5, "2023-12-20", "home");
        api.create("Task 3", 2, "2023-12-15", "shopping");

        List<Main.TaskView> dueBetween10And15 = api.list(null, null, null, null, "2023-12-15", "2023-12-10", null);
        assertEquals(2, dueBetween10And15.size());

        List<Main.TaskView> dueOn20 = api.list(null, null, null, null, "2023-12-20", "2023-12-20", null);
        assertEquals(1, dueOn20.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task 1", 3, "2023-12-10", "work");
        api.create("Task 2", 5, "2023-12-10", "home");
        api.create("Task 3", 1, "2023-12-15", "shopping");
        api.create("Task 4", 1, null, "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("2023-12-10", tasks.get(0).dueIso);
        assertEquals(5, tasks.get(0).priority);
        assertEquals(2, tasks.get(0).id);

        assertEquals("2023-12-10", tasks.get(1).dueIso);
        assertEquals(3, tasks.get(1).priority);
        assertEquals(1, tasks.get(1).id);

        assertEquals("2023-12-15", tasks.get(2).dueIso);
        assertEquals(1, tasks.get(2).priority);
        assertEquals(3, tasks.get(2).id);

        assertNull(tasks.get(3).dueIso);
        assertEquals(1, tasks.get(3).priority);
        assertEquals(4, tasks.get(3).id);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-12-10", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(
                "1|Task 1|3|2023-12-10||work\n" +
                "2|Task 2|5||done|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 3, "invalid-date", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 0, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 6, "2023-12-10", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 3, "invalid-date", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Task", 3, "2023-12-10", "work"));
    }
}