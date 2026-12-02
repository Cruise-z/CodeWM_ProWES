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
        assertFalse(taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        api.edit(taskId, "Updated Task B", 4, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task B", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("home,personal", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-01-20", "Misc");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 1, "2024-01-25", "Shopping");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task E", 3, "2024-02-01", "Work");
        api.create("Task F", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task G", 2, "2024-02-05", "Shopping");
        api.create("Task H", 4, "2024-02-10", "Travel", "Vacation");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());

        List<Main.TaskView> travelTasks = api.list(null, null, null, "travel", null, null, null);
        assertEquals(1, travelTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task I", 1, "2024-02-15", "Personal");
        api.create("Task J", 5, "2024-02-20", "Work");

        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priority1to3Tasks.size());

        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4to5Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task K", 3, "2024-03-01", "Work");
        api.create("Task L", 2, "2024-03-15", "Home");
        api.create("Task M", 5, null, "Shopping");

        List<Main.TaskView> dueBeforeMarch10 = api.list(null, null, null, null, "2024-03-10", null, null);
        assertEquals(1, dueBeforeMarch10.size());

        List<Main.TaskView> dueAfterMarch10 = api.list(null, null, null, null, null, "2024-03-10", null);
        assertEquals(2, dueAfterMarch10.size());
    }

    @Test
    public void testSorting() {
        api.create("Task N", 3, "2024-04-01", "Work");
        api.create("Task O", 5, "2024-04-01", "Home");
        api.create("Task P", 2, "2024-04-02", "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task P", tasks.get(0).title); // Higher priority
        assertEquals("Task N", tasks.get(1).title); // Same priority, earlier due date
        assertEquals("Task O", tasks.get(2).title); // Same priority, later due date
    }

    @Test
    public void testSummarize() {
        api.create("Task Q", 4, "2024-05-01", "Work");
        api.create("Task R", 2, "2024-05-02", "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task Q|4|2024-05-01|false|work\n2|Task R|2|2024-05-02|true|home", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-06-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task S", 6, "2024-06-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task T", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}