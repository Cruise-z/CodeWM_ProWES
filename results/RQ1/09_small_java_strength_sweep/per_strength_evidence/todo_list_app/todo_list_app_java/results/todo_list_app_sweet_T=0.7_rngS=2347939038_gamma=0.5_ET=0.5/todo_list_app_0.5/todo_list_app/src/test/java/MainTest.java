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
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 2, "2024-01-09", "leisure");
        api.create("Task 4", 4, "2024-01-10", "shopping");
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task 3", sortedTasks.get(0).title); // earliest due date
        assertEquals("Task 1", sortedTasks.get(1).title); // same due date, higher priority
        assertEquals("Task 4", sortedTasks.get(2).title); // same due date, lower priority
        assertEquals("Task 2", sortedTasks.get(3).title); // no due date, last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, null, "home");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2024-01-10|false|work\n2|Task 2|4||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 0, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "invalid-date", "work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}