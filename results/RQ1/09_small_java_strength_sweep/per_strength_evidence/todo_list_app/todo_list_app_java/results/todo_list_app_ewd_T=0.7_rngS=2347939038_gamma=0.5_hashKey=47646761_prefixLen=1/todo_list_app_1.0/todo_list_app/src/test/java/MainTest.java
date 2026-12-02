import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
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
        assertEquals("urgent,work", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Task A Edited", 5, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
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

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task A", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(0, priority4Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> dueBefore15Tasks = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore15Tasks.size());

        List<Main.TaskView> dueAfter10Tasks = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter10Tasks.size());

        List<Main.TaskView> dueBetween10And15Tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueBetween10And15Tasks.size());

        List<Main.TaskView> noDueDateTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, noDueDateTasks.size());
    }

    @Test
    public void testSortByDefaultComparator() {
        api.create("Task C", 3, "2024-01-15", "Work", "Urgent");
        api.create("Task A", 5, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task A", tasks.get(1).title); // Higher priority comes next
        assertEquals("Task C", tasks.get(2).title); // Lower id comes last
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|2024-01-15|false|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work", "Urgent"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());

        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", null, null));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 6, null));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.edit(99, "Task A", 3, "2024-01-10"));
        assertEquals("Task with id 99 not found.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.setCompleted(99, true));
        assertEquals("Task with id 99 not found.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.delete(99));
        assertEquals("Task with id 99 not found.", exception.getMessage());
    }
}