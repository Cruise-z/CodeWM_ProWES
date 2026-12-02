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
        int taskId = api.create("Task C", 2, "2024-02-15", "Personal");
        api.edit(taskId, "Updated Task C", 4, "2024-03-15", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Updated Task C|4|2024-03-15|false|personal,work", tasks.get(0).toSummary());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-04-20", "Shopping");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-05-25", "Fitness");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Task E|5|2024-05-25|true|fitness", tasks.get(0).toSummary());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task F", 3, "2024-06-30", "Travel");
        int completedTaskId = api.create("Task G", 5, null, "Holiday");
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals("1|Task F|3|2024-06-30|false|travel", incompleteTasks.get(0).toSummary());

        assertEquals(1, completedTasks.size());
        assertEquals("2|Task G|5||true|holiday", completedTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 1, "2024-07-15", "Work", "Important");
        api.create("Task I", 4, "2024-08-20", "Home", "Important", "Personal");
        api.create("Task J", 5, null, "Travel");

        List<Main.TaskView> importantTasks = api.list(null, null, null, "Important", null, null, null);

        assertEquals(2, importantTasks.size());
        assertEquals("1|Task H|1|2024-07-15|false|important,work", importantTasks.get(0).toSummary());
        assertEquals("2|Task I|4|2024-08-20|false|important,personal", importantTasks.get(1).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task K", 1, "2024-09-10", "Shopping");
        api.create("Task L", 3, "2024-10-15", "Work");
        api.create("Task M", 5, "2024-11-20", "Travel");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("2|Task L|3|2024-10-15|false|work", mediumPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task N", 1, "2024-12-10", "Shopping");
        api.create("Task O", 3, "2025-01-15", "Work");
        api.create("Task P", 5, "2025-02-20", "Travel");

        List<Main.TaskView> tasksInBounds = api.list(null, null, null, null, "2025-01-15", "2025-02-15", null);

        assertEquals(1, tasksInBounds.size());
        assertEquals("2|Task O|3|2025-01-15|false|work", tasksInBounds.get(0).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task Q", 3, "2025-03-10", "Work");
        api.create("Task R", 1, "2025-03-10", "Home");
        api.create("Task S", 5, "2025-03-10", "Travel");
        api.create("Task T", 5, null, "Fitness");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("4|Task T|5||false|fitness", tasks.get(0).toSummary());
        assertEquals("2|Task R|1|2025-03-10|false|home", tasks.get(1).toSummary());
        assertEquals("1|Task Q|3|2025-03-10|false|work", tasks.get(2).toSummary());
        assertEquals("3|Task S|5|2025-03-10|false|travel", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task U", 2, "2025-04-10", "Work");
        api.create("Task V", 4, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task U|2|2025-04-10|false|work\n2|Task V|4||false|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2025-05-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task W", 0, "2025-05-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task X", 6, "2025-05-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Y", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Nonexistent Task", 3, "2025-05-10", "Work"));
    }
}