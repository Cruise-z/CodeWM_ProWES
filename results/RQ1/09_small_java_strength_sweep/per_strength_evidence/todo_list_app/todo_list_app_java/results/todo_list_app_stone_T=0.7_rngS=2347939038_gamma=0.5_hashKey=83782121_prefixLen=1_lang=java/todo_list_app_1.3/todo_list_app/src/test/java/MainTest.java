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
        int taskId = api.create("Task E", 5, "2024-05-25", "Travel");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Task E|5|2024-05-25|true|travel", tasks.get(0).toSummary());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task F", 3, "2024-06-30", "Health");
        int completedTaskId = api.create("Task G", 1, null, "Fitness");
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals("1|Task F|3|2024-06-30|false|health", incompleteTasks.get(0).toSummary());

        assertEquals(1, completedTasks.size());
        assertEquals("2|Task G|1||true|fitness", completedTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task H", 2, "2024-07-15", "Work", "Project");
        api.create("Task I", 4, "2024-08-20", "Work", "Meeting");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);

        assertEquals(2, workTasks.size());
        assertEquals("1|Task H|2|2024-07-15|false|project,work", workTasks.get(0).toSummary());
        assertEquals("2|Task I|4|2024-08-20|false|meeting,work", workTasks.get(1).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task J", 1, "2024-09-10", "Education");
        api.create("Task K", 3, "2024-10-15", "Education");
        api.create("Task L", 5, "2024-11-20", "Education");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("2|Task K|3|2024-10-15|false|education", mediumPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 1, "2024-12-01", "Hobby");
        api.create("Task N", 2, "2025-01-15", "Hobby");
        api.create("Task O", 3, "2025-02-20", "Hobby");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2025-01-15", "2025-02-20", null);

        assertEquals(3, tasksBetweenDates.size());
        assertEquals("1|Task M|1|2024-12-01|false|hobby", tasksBetweenDates.get(0).toSummary());
        assertEquals("2|Task N|2|2025-01-15|false|hobby", tasksBetweenDates.get(1).toSummary());
        assertEquals("3|Task O|3|2025-02-20|false|hobby", tasksBetweenDates.get(2).toSummary());
    }

    @Test
    public void testSorting() {
        api.create("Task P", 5, "2024-12-25", "Event");
        api.create("Task Q", 3, "2024-12-25", "Event");
        api.create("Task R", 1, null, "Event");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("2|Task Q|3|2024-12-25|false|event", tasks.get(0).toSummary());
        assertEquals("1|Task P|5|2024-12-25|false|event", tasks.get(1).toSummary());
        assertEquals("3|Task R|1||false|event", tasks.get(2).toSummary());
    }

    @Test
    public void testSummarize() {
        api.create("Task S", 1, "2025-01-01", "NewYear");
        api.create("Task T", 5, null, "NewYear");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task S|1|2025-01-01|false|newyear\n2|Task T|5||false|newyear", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task U", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task V", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task W", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}