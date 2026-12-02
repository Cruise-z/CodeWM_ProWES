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
        assertEquals(taskId, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("essential,shopping", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2024-01-15", "reading");
        api.edit(taskId, "Write book review", 4, "2024-01-20", "writing", "review");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Write book review", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-20", taskView.dueIso);
        assertEquals("review,writing", taskView.tagsCsv);
        assertFalse(taskView.completed);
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
        int taskId = api.create("Finish project", 5, null, "work");
        api.setCompleted(taskId, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-11", "home");
        api.setCompleted(2, true);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1", incompleteTasks.get(0).title);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        api.create("Task 2", 4, "2024-01-11", "home", "chores");
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task 1", workTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 5, "2024-01-11", "home");
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task 2", highPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-15", "home");
        List<Main.TaskView> tasksInPeriod = api.list(null, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, tasksInPeriod.size());
        assertEquals("Task 2", tasksInPeriod.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2024-01-15", "work");
        api.create("Task 2", 4, "2024-01-10", "home");
        api.create("Task 3", 4, "2024-01-10", "gym");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 2", tasks.get(0).title);
        assertEquals("Task 3", tasks.get(1).title);
        assertEquals("Task 1", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-15", "home");
        api.setCompleted(2, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task 2|4|2024-01-15|true|home\n1|Task 1|3|2024-01-10|false|work", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date", "work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "2024-01-10", "   ");
        });
        assertEquals("Tag cannot be null or blank", exception.getMessage());
    }
}