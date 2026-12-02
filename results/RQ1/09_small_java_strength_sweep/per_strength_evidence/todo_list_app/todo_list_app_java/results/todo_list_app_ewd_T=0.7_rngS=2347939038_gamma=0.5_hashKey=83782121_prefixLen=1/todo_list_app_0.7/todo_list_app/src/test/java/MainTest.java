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
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        assertNotNull(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-25", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Clean house", 2, "2023-12-30", "home", "chores");
        assertNotNull(taskId);

        api.edit(taskId, "Clean kitchen", 1, "2023-12-29", "kitchen", "cleaning");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Clean kitchen", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2023-12-29", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("cleaning,kitchen", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Read book", 4, "2024-01-01", "reading");
        assertNotNull(taskId);

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Finish project", 5, "2023-12-15", "work", "urgent");
        assertNotNull(taskId);

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int taskId1 = api.create("Task 1", 1, "2023-12-10", "work");
        int taskId2 = api.create("Task 2", 2, "2023-12-11", "shopping");
        api.setCompleted(taskId1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task 1", 1, "2023-12-10", "work", "urgent");
        api.create("Task 2", 2, "2023-12-11", "shopping", "essential");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task 1", 1, "2023-12-10", "low");
        api.create("Task 2", 3, "2023-12-11", "medium");
        api.create("Task 3", 5, "2023-12-12", "high");

        List<Main.TaskView> mediumHighTasks = api.list(null, 2, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());

        List<Main.TaskView> lowTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowTasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task 1", 1, "2023-12-10", "early");
        api.create("Task 2", 2, "2023-12-15", "mid");
        api.create("Task 3", 3, "2023-12-20", "late");

        List<Main.TaskView> midLateTasks = api.list(null, null, null, null, "2023-12-20", "2023-12-15", null);
        assertEquals(2, midLateTasks.size());

        List<Main.TaskView> earlyTasks = api.list(null, null, null, null, "2023-12-11", null, null);
        assertEquals(1, earlyTasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 1, "2023-12-15", "work");
        api.create("Task 2", 3, "2023-12-15", "shopping");
        api.create("Task 3", 2, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).title); // Null due date comes first
        assertEquals("Task 2", tasks.get(1).title); // Higher priority
        assertEquals("Task 1", tasks.get(2).title); // Lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 1, "2023-12-10", "work");
        api.create("Task 2", 2, "2023-12-11", "shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|1|2023-12-10|false|work\n2|Task 2|2|2023-12-11|false|shopping", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2023-12-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2023-12-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 3, "invalid-date"));
    }
}