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
        api.create("Task I", 4, "2024-08-20", "Home", "Important", "Chores");

        List<Main.TaskView> importantTasks = api.list(null, null, null, "important", null, null, null);

        assertEquals(2, importantTasks.size());
        assertEquals("1|Task H|1|2024-07-15|false|important,work", importantTasks.get(0).toSummary());
        assertEquals("2|Task I|4|2024-08-20|false|chores,important", importantTasks.get(1).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task J", 1, "2024-09-10", "Study");
        api.create("Task K", 3, "2024-10-15", "Exercise");
        api.create("Task L", 5, "2024-11-20", "Relax");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("2|Task K|3|2024-10-15|false|exercise", mediumPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 2, "2024-12-10", "Event");
        api.create("Task N", 5, "2025-01-15", "Meeting");
        api.create("Task O", 3, "2025-02-20", "Vacation");

        List<Main.TaskView> tasksInJanuary = api.list(null, null, null, null, "2025-01-31", "2025-01-01", null);

        assertEquals(1, tasksInJanuary.size());
        assertEquals("2|Task N|5|2025-01-15|false|meeting", tasksInJanuary.get(0).toSummary());
    }

    @Test
    public void testSorting() {
        api.create("Task P", 3, "2025-03-10", "Project");
        api.create("Task Q", 1, null, "Research");
        api.create("Task R", 5, "2025-02-20", "Experiment");
        api.create("Task S", 3, "2025-03-10", "Prototype");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("4|Task R|5|2025-02-20|false|experiment", tasks.get(0).toSummary());
        assertEquals("1|Task P|3|2025-03-10|false|project", tasks.get(1).toSummary());
        assertEquals("4|Task S|3|2025-03-10|false|prototype", tasks.get(2).toSummary());
        assertEquals("2|Task Q|1||false|research", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarize() {
        api.create("Task T", 5, "2025-04-10", "Finalize");
        api.create("Task U", 1, "2025-05-15", "Review");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task T|5|2025-04-10|false|finalize\n2|Task U|1|2025-05-15|false|review", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 0, "invalid-date", "Invalid Tag");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
        assertTrue(exception.getMessage().contains("Invalid date format"));
        assertTrue(exception.getMessage().contains("Invalid tag format"));
    }
}