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
        int taskId = api.create("Buy groceries", 2, "2023-12-31", "shopping", "essential");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(2, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 4, "2024-01-15", "reading");
        api.edit(taskId, "Read book thoroughly", 5, "2024-01-20", "reading", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Read book thoroughly", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2024-01-20", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("reading,urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 3, "2023-12-25", "housework");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Write report", 1, "2024-02-01", "work");
        api.setCompleted(taskId, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int taskId1 = api.create("Task 1", 1, "2024-02-01", "work");
        int taskId2 = api.create("Task 2", 2, "2024-02-02", "work");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        int taskId1 = api.create("Task 1", 1, "2024-02-01", "work");
        int taskId2 = api.create("Task 2", 2, "2024-02-02", "work", "urgent");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        List<Main.TaskView> urgentTasks = api.list(null, null, null, "urgent", null, null, null);

        assertEquals(2, workTasks.size());
        assertEquals(1, urgentTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
        assertEquals(taskId2, workTasks.get(1).id);
        assertEquals(taskId2, urgentTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        int taskId1 = api.create("Task 1", 1, "2024-02-01", "work");
        int taskId2 = api.create("Task 2", 3, "2024-02-02", "work");
        int taskId3 = api.create("Task 3", 5, "2024-02-03", "work");

        List<Main.TaskView> priority2to4Tasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, priority2to4Tasks.size());
        assertEquals(taskId2, priority2to4Tasks.get(0).id);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        int taskId1 = api.create("Task 1", 1, "2024-02-01", "work");
        int taskId2 = api.create("Task 2", 2, "2024-02-02", "work");
        int taskId3 = api.create("Task 3", 3, "2024-02-03", "work");

        List<Main.TaskView> dueBetweenTasks = api.list(null, null, null, null, "2024-02-02", "2024-02-02", null);

        assertEquals(1, dueBetweenTasks.size());
        assertEquals(taskId2, dueBetweenTasks.get(0).id);
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 3, "2024-02-03", "work");
        api.create("Task B", 5, "2024-02-02", "work");
        api.create("Task A", 1, "2024-02-01", "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 1, "2024-02-01", "work");
        api.create("Task 2", 2, "2024-02-02", "work");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|1|2024-02-01|false|work\n2|Task 2|2|2024-02-02|true|work", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2024-02-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2024-02-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 1, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 1, "2024-02-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }
}