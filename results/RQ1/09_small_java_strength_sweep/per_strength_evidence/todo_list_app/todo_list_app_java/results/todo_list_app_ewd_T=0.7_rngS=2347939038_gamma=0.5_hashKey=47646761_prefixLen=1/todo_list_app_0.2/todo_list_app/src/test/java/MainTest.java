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
        api.edit(taskId, "Updated Task B", 4, "2024-02-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task B", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("home,personal", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-03-20", "Misc");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 1, "2024-04-25", "Important");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task E", 3, "2024-05-01", "Work");
        api.create("Task F", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task G", 2, "2024-06-01", "Work", "Project");
        api.create("Task H", 4, null, "Home", "Chores");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task I", 1, "2024-07-01", "Work");
        api.create("Task J", 3, null, "Home");
        api.create("Task K", 5, "2024-08-01", "Personal");

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task L", 2, "2024-09-01", "Work");
        api.create("Task M", 4, "2024-10-01", "Home");
        api.create("Task N", 5, "2024-11-01", "Personal");

        List<Main.TaskView> dueBeforeOct = api.list(null, null, null, null, "2024-09-30", null, null);
        assertEquals(1, dueBeforeOct.size());

        List<Main.TaskView> dueAfterSep = api.list(null, null, null, null, null, "2024-10-01", null);
        assertEquals(2, dueAfterSep.size());
    }

    @Test
    public void testSorting() {
        api.create("Task O", 3, "2024-12-01", "Work");
        api.create("Task P", 5, null, "Home");
        api.create("Task Q", 2, "2024-11-01", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("P", tasks.get(0).title); // Priority 5, due null
        assertEquals("Q", tasks.get(1).title); // Priority 2, due 2024-11-01
        assertEquals("O", tasks.get(2).title); // Priority 3, due 2024-12-01
    }

    @Test
    public void testSummarize() {
        api.create("Task R", 3, "2024-01-01", "Work", "Project");
        api.create("Task S", 5, null, "Home", "Chores");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task R|3|2024-01-01|false|project\n2|Task S|5|null|true|chores", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task T", 6, "2024-01-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task U", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception3.getMessage());
    }
}