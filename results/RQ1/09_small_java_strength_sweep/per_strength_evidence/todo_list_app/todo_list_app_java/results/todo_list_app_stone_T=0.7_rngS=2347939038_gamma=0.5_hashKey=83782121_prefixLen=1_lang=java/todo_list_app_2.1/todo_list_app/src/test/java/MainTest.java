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
    public void testCreateAndListTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", tasks.get(0).toSummary());
        assertEquals("2|Task B|5||false|home", tasks.get(1).toSummary());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 2, "2023-12-25", "Personal");

        api.edit(taskId, "Updated Task C", 4, "2023-12-26", "Work");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Updated Task C|4|2023-12-26|false|personal,work", task.toSummary());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2023-11-11", "Misc");

        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2023-10-10", "Important");

        api.setCompleted(taskId, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task F", 3, "2023-09-09", "Work");
        api.create("Task G", 2, null, "Home");
        api.setCompleted(1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals("1|Task F|3|2023-09-09|true|work", completedTasks.get(0).toSummary());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, pendingTasks.size());
        assertEquals("2|Task G|2||false|home", pendingTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 1, "2023-08-08", "Work");
        api.create("Task I", 5, "2023-07-07", "Home", "Work");

        List<Main.TaskView> tasksWithTagWork = api.list(null, null, null, "Work", null, null, null);

        assertEquals(2, tasksWithTagWork.size());
        assertEquals("1|Task H|1|2023-08-08|false|work", tasksWithTagWork.get(0).toSummary());
        assertEquals("2|Task I|5|2023-07-07|false|home,work", tasksWithTagWork.get(1).toSummary());

        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "Home", null, null, null);

        assertEquals(1, tasksWithTagHome.size());
        assertEquals("2|Task I|5|2023-07-07|false|home,work", tasksWithTagHome.get(0).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task J", 1, "2023-06-06", "Work");
        api.create("Task K", 3, "2023-05-05", "Home");
        api.create("Task L", 5, "2023-04-04", "Personal");

        List<Main.TaskView> tasksWithPriority1To3 = api.list(null, 1, 3, null, null, null, null);

        assertEquals(2, tasksWithPriority1To3.size());
        assertEquals("1|Task J|1|2023-06-06|false|work", tasksWithPriority1To3.get(0).toSummary());
        assertEquals("2|Task K|3|2023-05-05|false|home", tasksWithPriority1To3.get(1).toSummary());

        List<Main.TaskView> tasksWithPriority4To5 = api.list(null, 4, 5, null, null, null, null);

        assertEquals(1, tasksWithPriority4To5.size());
        assertEquals("3|Task L|5|2023-04-04|false|personal", tasksWithPriority4To5.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 1, "2023-03-03", "Work");
        api.create("Task N", 3, "2023-02-02", "Home");
        api.create("Task O", 5, "2023-01-01", "Personal");

        List<Main.TaskView> tasksBeforeMarch = api.list(null, null, null, null, "2023-02-28", null, null);

        assertEquals(2, tasksBeforeMarch.size());
        assertEquals("2|Task N|3|2023-02-02|false|home", tasksBeforeMarch.get(0).toSummary());
        assertEquals("3|Task O|5|2023-01-01|false|personal", tasksBeforeMarch.get(1).toSummary());

        List<Main.TaskView> tasksAfterFebruary = api.list(null, null, null, null, null, "2023-03-01", null);

        assertEquals(2, tasksAfterFebruary.size());
        assertEquals("1|Task M|1|2023-03-03|false|work", tasksAfterFebruary.get(0).toSummary());
        assertEquals("2|Task N|3|2023-02-02|false|home", tasksAfterFebruary.get(1).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task P", 1, "2023-12-12", "Work");
        api.create("Task Q", 5, null, "Home");
        api.create("Task R", 3, "2023-11-11", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("2|Task Q|5||false|home", tasks.get(0).toSummary()); // null dueDate comes first
        assertEquals("3|Task R|3|2023-11-11|false|personal", tasks.get(1).toSummary());
        assertEquals("1|Task P|1|2023-12-12|false|work", tasks.get(2).toSummary());
    }

    @Test
    public void testSummarize() {
        api.create("Task S", 1, "2023-10-10", "Work");
        api.create("Task T", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task S|1|2023-10-10|false|work\n2|Task T|5||false|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2023-12-12", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task U", 0, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task V", 6, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task W", 1, "2023-13-12", "Work");
        });
        assertEquals("Invalid date format. Expected yyyy-MM-dd", exception.getMessage());
    }
}