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

        api.edit(taskId, "Buy groceries and cook dinner", 4, "2023-12-02", "cooking");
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
        assertTrue(tasks.isEmpty());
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
    public void testFilterByCompleted() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        int completedTaskId = api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Clean the house", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Buy groceries", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals("Buy groceries", shoppingTasks.get(0).title);

        List<Main.TaskView> cleaningTasks = api.list(null, null, null, "cleaning", null, null, null);
        assertEquals(1, cleaningTasks.size());
        assertEquals("Clean the house", cleaningTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");
        api.create("Pay bills", 1, "2023-12-03", "finance", "bills");

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Buy groceries", highPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");
        api.create("Pay bills", 1, "2023-12-03", "finance", "bills");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-02", "2023-12-03", null);
        assertEquals(2, tasksBetweenDates.size());

        List<Main.TaskView> tasksBeforeDate = api.list(null, null, null, null, "2023-12-02", null, null);
        assertEquals(2, tasksBeforeDate.size());

        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2023-12-02", null);
        assertEquals(2, tasksAfterDate.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");
        api.create("Pay bills", 1, null, "finance", "bills");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Pay bills", sortedTasks.get(0).title); // Null dueDate first
        assertEquals("Buy groceries", sortedTasks.get(1).title); // Lower priority
        assertEquals("Clean the house", sortedTasks.get(2).title); // Higher priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        api.create("Clean the house", 2, "2023-12-02", "cleaning", "housework");
        api.create("Pay bills", 1, null, "finance", "bills");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Buy groceries|3|2023-12-01|false|errand,shopping\n" +
                               "2|Clean the house|2|2023-12-02|false|cleaning,housework\n" +
                               "1|Pay bills|1||false|bills,finance";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-01", "shopping", "errand"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 0, "2023-12-01", "shopping", "errand"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 6, "2023-12-01", "shopping", "errand"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 3, "invalid-date", "shopping", "errand"));
    }
}