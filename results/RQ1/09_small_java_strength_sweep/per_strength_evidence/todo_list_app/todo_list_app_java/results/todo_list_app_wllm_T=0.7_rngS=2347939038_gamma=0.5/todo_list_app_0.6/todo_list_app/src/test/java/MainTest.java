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
        api.edit(taskId, "Read book thoroughly", 4, "2024-01-20", "reading", "urgent");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Read book thoroughly", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-20", taskView.dueIso);
        assertEquals("reading,urgent", taskView.tagsCsv);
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
        int taskId = api.create("Write report", 5, null, "work");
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
        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-15", "home");
        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-12", "2024-01-14", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals("Task 2", tasksBetweenDates.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-10", "home");
        api.create("Task 3", 2, "2024-01-10", "leisure");
        api.create("Task 4", 2, null, "misc");
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 4", sortedTasks.get(0).title); // null dueDate first
        assertEquals("Task 3", sortedTasks.get(1).title); // lower priority
        assertEquals("Task 1", sortedTasks.get(2).title); // higher priority
        assertEquals("Task 2", sortedTasks.get(3).title); // higher priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 4, "2024-01-11", "home");
        api.setCompleted(2, true);
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("1|Task 1|3|2024-01-10|todo|work\n2|Task 2|4|2024-01-11|done|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 0, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 6, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}