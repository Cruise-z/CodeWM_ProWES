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
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals(false, taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(taskId, "Task A Edited", 5, "2024-01-15", "Personal");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A Edited", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("personal", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);

        api.setCompleted(taskId, false);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        taskView = tasks.get(0);
        assertFalse(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId1, true);
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work", workTasks.get(0).tagsCsv);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("chores,home", homeTasks.get(0).tagsCsv);

        List<Main.TaskView> noMatchTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(0, noMatchTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-15", "Chores");

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority1Task = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, priority1Task.size());
        assertEquals(1, priority1Task.get(0).id);

        List<Main.TaskView> noPriorityTasks = api.list(null, 6, 10, null, null, null, null);
        assertEquals(0, noPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");
        api.create("Task C", 1, "2024-01-20", "Chores");

        List<Main.TaskView> dueBefore15Tasks = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore15Tasks.size());

        List<Main.TaskView> dueAfter15Tasks = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, dueAfter15Tasks.size());

        List<Main.TaskView> dueBetween10And15Tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueBetween10And15Tasks.size());

        List<Main.TaskView> dueOn15Tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, dueOn15Tasks.size());
        assertEquals(2, dueOn15Tasks.get(0).id);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-20", "Chores");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(1, tasks.get(0).id); // Task A (2024-01-10)
        assertEquals(2, tasks.get(1).id); // Task B (null, highest priority)
        assertEquals(3, tasks.get(2).id); // Task C (2024-01-20)

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(1, sortedTasks.get(0).id); // Task A (2024-01-10)
        assertEquals(2, sortedTasks.get(1).id); // Task B (null, highest priority)
        assertEquals(3, sortedTasks.get(2).id); // Task C (2024-01-20)
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId1, true);
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2024-01-10", "Work", "Urgent"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 3, "invalid-date", "Work", "Urgent"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());
    }
}