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
        int taskId = api.create("Task B", 5, null, "Home");
        api.edit(taskId, "Task B Updated", 4, "2024-02-15", "Home", "Updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task B Updated", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertEquals(false, taskView.completed);
        assertEquals("home,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-03-20", "Personal");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 1, "2024-04-25", "Shopping");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task D", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2024-04-25", taskView.dueIso);
        assertEquals(true, taskView.completed);
        assertEquals("shopping", taskView.tagsCsv);
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task E", 3, "2024-05-30", "Errands");
        int taskId = api.create("Task F", 5, null, "Vacation");
        api.setCompleted(taskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task E", incompleteTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task F", completedTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task G", 2, "2024-06-05", "Work", "Meeting");
        api.create("Task H", 4, "2024-06-10", "Home", "Cooking");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task G", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task H", homeTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task I", 1, "2024-07-15", "Personal");
        api.create("Task J", 3, "2024-07-20", "Shopping");
        api.create("Task K", 5, "2024-07-25", "Travel");

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());
        assertEquals("Task I", priority1To3Tasks.get(0).title);
        assertEquals("Task J", priority1To3Tasks.get(1).title);

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5Tasks.size());
        assertEquals("Task K", priority4To5Tasks.get(0).title);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task L", 2, "2024-08-01", "Work");
        api.create("Task M", 4, "2024-08-05", "Shopping");
        api.create("Task N", 3, "2024-08-10", "Travel");

        List<Main.TaskView> tasksBetweenAug1AndAug5 = api.list(null, null, null, null, "2024-08-05", "2024-08-01", null);
        assertEquals(2, tasksBetweenAug1AndAug5.size());
        assertEquals("Task L", tasksBetweenAug1AndAug5.get(0).title);
        assertEquals("Task M", tasksBetweenAug1AndAug5.get(1).title);

        List<Main.TaskView> tasksOnAug10 = api.list(null, null, null, null, "2024-08-10", "2024-08-10", null);
        assertEquals(1, tasksOnAug10.size());
        assertEquals("Task N", tasksOnAug10.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task O", 3, null, "Work");
        api.create("Task P", 5, "2024-09-01", "Shopping");
        api.create("Task Q", 2, "2024-09-01", "Travel");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task Q", tasks.get(0).title); // Same due date, higher priority
        assertEquals("Task P", tasks.get(1).title); // Same due date, lower priority
        assertEquals("Task O", tasks.get(2).title); // No due date, lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task R", 1, "2024-10-01", "Work");
        api.create("Task S", 5, "2024-10-05", "Shopping");
        api.create("Task T", 3, null, "Travel");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("3|Task R|1|2024-10-01|false|work\n" +
                     "4|Task S|5|2024-10-05|false|shopping\n" +
                     "5|Task T|3||false|travel", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-11-01", "Work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task U", 6, "2024-11-01", "Work");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task V", 2, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
}