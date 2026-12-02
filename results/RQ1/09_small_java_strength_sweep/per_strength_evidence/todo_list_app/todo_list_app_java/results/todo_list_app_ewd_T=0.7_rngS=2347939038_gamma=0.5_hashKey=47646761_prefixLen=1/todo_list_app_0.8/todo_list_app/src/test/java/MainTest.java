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
        assertEquals("urgent,work", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Task A", taskView.title);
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
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3to5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(0, priority4Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> dueBefore20240115 = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore20240115.size());

        List<Main.TaskView> dueAfter20240110 = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter20240110.size());

        List<Main.TaskView> dueBetween20240110And20240115 = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueBetween20240110And20240115.size());
    }

    @Test
    public void testSortDefaultOrder() {
        api.create("Task C", 3, "2024-01-12", "Work");
        api.create("Task A", 5, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO format yyyy-MM-dd.", exception4.getMessage());
    }
}