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
        api.edit(taskId, "Updated Task C", 4, "2024-01-01", "Work");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Updated Task C|4|2024-01-01|false|personal,work", task.toSummary());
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
        api.create("Task F", 3, "2023-12-12", "Shopping");
        api.create("Task G", 2, null, "Errands");
        api.setCompleted(2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, pendingTasks.size());
        assertEquals(1, completedTasks.size());
        assertEquals("1|Task F|3|2023-12-12|false|shopping", pendingTasks.get(0).toSummary());
        assertEquals("2|Task G|2||true|errands", completedTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 1, "2023-09-09", "Travel", "Vacation");
        api.create("Task I", 5, "2023-10-10", "Travel");
        api.create("Task J", 2, "2023-11-11", "Shopping");

        List<Main.TaskView> travelTasks = api.list(null, null, null, "travel", null, null, null);

        assertEquals(2, travelTasks.size());
        assertEquals("1|Task H|1|2023-09-09|false|travel,vacation", travelTasks.get(0).toSummary());
        assertEquals("2|Task I|5|2023-10-10|false|travel", travelTasks.get(1).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task K", 1, "2023-08-08", "Work");
        api.create("Task L", 3, "2023-07-07", "Work");
        api.create("Task M", 5, "2023-06-06", "Work");

        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, priority2To4Tasks.size());
        assertEquals("2|Task L|3|2023-07-07|false|work", priority2To4Tasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task N", 1, "2023-12-12", "Event");
        api.create("Task O", 3, "2023-11-11", "Event");
        api.create("Task P", 5, "2023-10-10", "Event");

        List<Main.TaskView> tasksBetween = api.list(null, null, null, null, "2023-11-12", "2023-11-10", null);

        assertEquals(1, tasksBetween.size());
        assertEquals("2|Task O|3|2023-11-11|false|event", tasksBetween.get(0).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task Q", 1, "2023-12-12", "Event");
        api.create("Task R", 5, "2023-11-11", "Event");
        api.create("Task S", 3, "2023-11-11", "Event");
        api.create("Task T", 1, null, "Event");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("4|Task T|1||false|event", tasks.get(0).toSummary());
        assertEquals("2|Task R|5|2023-11-11|false|event", tasks.get(1).toSummary());
        assertEquals("3|Task S|3|2023-11-11|false|event", tasks.get(2).toSummary());
        assertEquals("1|Task Q|1|2023-12-12|false|event", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task U", 1, "2023-12-12", "Event");
        api.create("Task V", 5, "2023-11-11", "Event");
        api.create("Task W", 3, "2023-11-11", "Event");
        api.create("Task X", 1, null, "Event");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("4|Task X|1||false|event\n2|Task V|5|2023-11-11|false|event\n3|Task W|3|2023-11-11|false|event\n1|Task U|1|2023-12-12|false|event", summary);
    }

    @Test
    public void testValidationErrors() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-12", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Y", 0, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Z", 6, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task AA", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}