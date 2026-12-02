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
        int taskId = api.create("Task C", 2, "2024-02-20", "Personal");
        api.edit(taskId, "Updated Task C", 4, "2024-03-20", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Updated Task C|4|2024-03-20|false|personal,work", tasks.get(0).toSummary());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-04-15", "Shopping");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-05-10", "Fitness");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Task E|5|2024-05-10|true|fitness", tasks.get(0).toSummary());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task F", 3, "2024-06-12", "Travel");
        int completedTaskId = api.create("Task G", 5, null, "Holiday");
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals("1|Task F|3|2024-06-12|false|travel", incompleteTasks.get(0).toSummary());

        assertEquals(1, completedTasks.size());
        assertEquals("2|Task G|5||true|holiday", completedTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 2, "2024-07-15", "Work", "Important");
        api.create("Task I", 4, null, "Home", "Personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals("1|Task H|2|2024-07-15|false|important,work", workTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task J", 1, "2024-08-20", "Shopping");
        api.create("Task K", 3, "2024-09-25", "Travel");
        api.create("Task L", 5, null, "Fitness");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("2|Task K|3|2024-09-25|false|travel", mediumPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 5, "2024-10-10", "Home");
        api.create("Task N", 3, "2024-11-15", "Work");
        api.create("Task O", 1, "2024-12-20", "Fitness");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-11-15", "2024-12-20", null);

        assertEquals(2, tasksBetweenDates.size());
        assertEquals("2|Task N|3|2024-11-15|false|work", tasksBetweenDates.get(0).toSummary());
        assertEquals("3|Task O|1|2024-12-20|false|fitness", tasksBetweenDates.get(1).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task P", 3, "2024-02-10", "Work");
        api.create("Task Q", 5, null, "Home");
        api.create("Task R", 2, "2024-02-10", "Travel");
        api.create("Task S", 1, "2024-02-10", "Fitness");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("3|Task R|2|2024-02-10|false|travel", tasks.get(0).toSummary());
        assertEquals("4|Task S|1|2024-02-10|false|fitness", tasks.get(1).toSummary());
        assertEquals("1|Task P|3|2024-02-10|false|work", tasks.get(2).toSummary());
        assertEquals("2|Task Q|5||false|home", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task T", 3, "2024-03-15", "Work");
        api.create("Task U", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task T|3|2024-03-15|false|work\n2|Task U|5||false|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task V", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task W", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 0, null, "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 6, null, "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 3, null, "Work", " "));
    }
}