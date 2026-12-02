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
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "essential");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2024-01-15", "reading");
        api.edit(taskId, "Read book thoroughly", 4, "2024-01-20", "reading", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, taskView.id);
        assertEquals("Read book thoroughly", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-20", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("reading,urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 1, "2023-12-25", "housework");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Write report", 5, "2024-02-01", "work");
        api.setCompleted(taskId, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2024-01-01", "task");
        int taskId2 = api.create("Task 2", 4, "2024-01-02", "task");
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
        int taskId1 = api.create("Task 1", 3, "2024-01-01", "work");
        int taskId2 = api.create("Task 2", 4, "2024-01-02", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals(1, homeTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
        assertEquals(taskId2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        int taskId1 = api.create("Task 1", 1, "2024-01-01", "low");
        int taskId2 = api.create("Task 2", 3, "2024-01-02", "medium");
        int taskId3 = api.create("Task 3", 5, "2024-01-03", "high");

        List<Main.TaskView> mediumToHighTasks = api.list(null, 2, 5, null, null, null, null);
        List<Main.TaskView> lowTasks = api.list(null, 1, 1, null, null, null, null);

        assertEquals(2, mediumToHighTasks.size());
        assertEquals(1, lowTasks.size());
        assertEquals(taskId2, mediumToHighTasks.get(0).id);
        assertEquals(taskId3, mediumToHighTasks.get(1).id);
        assertEquals(taskId1, lowTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        int taskId1 = api.create("Task 1", 3, "2024-01-01", "task");
        int taskId2 = api.create("Task 2", 4, "2024-01-02", "task");
        int taskId3 = api.create("Task 3", 5, "2024-01-03", "task");

        List<Main.TaskView> tasksInRange = api.list(null, null, null, null, "2024-01-02", "2024-01-02", null);
        List<Main.TaskView> tasksAfter = api.list(null, null, null, null, null, "2024-01-02", null);
        List<Main.TaskView> tasksBefore = api.list(null, null, null, null, "2024-01-02", null, null);

        assertEquals(1, tasksInRange.size());
        assertEquals(taskId2, tasksInRange.get(0).id);
        assertEquals(2, tasksAfter.size());
        assertEquals(2, tasksBefore.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task C", 2, "2024-01-03", "task");
        api.create("Task A", 5, "2024-01-01", "task");
        api.create("Task B", 5, "2024-01-01", "task");
        api.create("Task D", 3, null, "task");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2024-01-01", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|3|2024-01-01|false|work\n2|Task 2|5||true|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "task");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-01", "task");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-01", "task");
        });
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "task");
        });
        assertTrue(exception4.getMessage().startsWith("Invalid date format"));

        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "2024-01-01", "");
        });
        assertEquals("Invalid date format", exception5.getMessage());
    }
}