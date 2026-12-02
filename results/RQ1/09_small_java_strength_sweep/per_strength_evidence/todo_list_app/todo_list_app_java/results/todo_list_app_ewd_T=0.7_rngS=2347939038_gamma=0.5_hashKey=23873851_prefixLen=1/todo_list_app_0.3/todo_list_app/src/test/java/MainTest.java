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
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.edit(taskId, "Buy groceries and cook dinner", 4, "2023-12-02", "cooking");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Buy groceries and cook dinner", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("cooking", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.setCompleted(taskId1, true);
        int taskId2 = api.create("Clean house", 2, "2023-12-02", "chores");
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        int taskId2 = api.create("Clean house", 2, "2023-12-02", "chores");
        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals(taskId1, shoppingTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        int taskId2 = api.create("Clean house", 2, "2023-12-02", "chores");
        int taskId3 = api.create("Walk dog", 4, "2023-12-03", "pet care");
        List<Main.TaskView> priority2to3Tasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priority2to3Tasks.size());
        assertTrue(priority2to3Tasks.stream().anyMatch(task -> task.id == taskId1));
        assertTrue(priority2to3Tasks.stream().anyMatch(task -> task.id == taskId2));
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        int taskId2 = api.create("Clean house", 2, "2023-12-02", "chores");
        int taskId3 = api.create("Walk dog", 4, "2023-12-03", "pet care");
        List<Main.TaskView> dueBetweenTasks = api.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, dueBetweenTasks.size());
        assertEquals(taskId2, dueBetweenTasks.get(0).id);
    }

    @Test
    public void testSortTasks() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean house", 2, "2023-12-02", "chores");
        api.create("Walk dog", 4, null, "pet care");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("2023-12-01", tasks.get(0).dueIso);
        assertEquals("2023-12-02", tasks.get(1).dueIso);
        assertNull(tasks.get(2).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean house", 2, "2023-12-02", "chores");
        api.create("Walk dog", 4, null, "pet care");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Buy groceries|3|2023-12-01|false|errand,shopping\n" +
                                 "2|Clean house|2|2023-12-02|false|chores\n" +
                                 "3|Walk dog|4|null|false|pet care";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-01", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "errand");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "2023-12-01", "   ", "errand");
        });
        assertEquals("Tag cannot be null or blank after normalization.", exception.getMessage());
    }
}