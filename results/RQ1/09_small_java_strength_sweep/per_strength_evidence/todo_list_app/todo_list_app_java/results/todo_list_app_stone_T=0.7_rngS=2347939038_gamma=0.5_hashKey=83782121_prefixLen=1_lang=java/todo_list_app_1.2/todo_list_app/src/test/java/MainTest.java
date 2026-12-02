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
        api.create("Task J", 1, "2024-09-10", "Study");
        api.create("Task K", 3, "2024-10-15", "Exercise");
        api.create("Task L", 5, "2024-11-20", "Entertainment");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, mediumPriorityTasks.size());
        assertEquals("2|Task K|3|2024-10-15|false|exercise", mediumPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 1, "2024-12-10", "Holiday");
        api.create("Task N", 2, "2025-01-15", "Vacation");
        api.create("Task O", 3, "2025-02-20", "Shopping");

        List<Main.TaskView> tasksInJanuary = api.list(null, null, null, null, "2025-01-31", "2025-01-01", null);

        assertEquals(1, tasksInJanuary.size());
        assertEquals("2|Task N|2|2025-01-15|false|vacation", tasksInJanuary.get(0).toSummary());
    }

    @Test
    public void testSorting() {
        api.create("Task P", 3, "2025-03-10", "Gardening");
        api.create("Task Q", 5, "2025-03-10", "Cooking");
        api.create("Task R", 5, "2025-03-10", "Reading");
        api.create("Task S", 1, null, "Cleaning");
        api.create("Task T", 1, null, "Laundry");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(5, tasks.size());
        assertEquals("5|Task T|1||false|cleaning,laundry", tasks.get(0).toSummary());
        assertEquals("4|Task S|1||false|cleaning,laundry", tasks.get(1).toSummary());
        assertEquals("1|Task P|3|2025-03-10|false|gardening", tasks.get(2).toSummary());
        assertEquals("3|Task R|5|2025-03-10|false|reading", tasks.get(3).toSummary());
        assertEquals("2|Task Q|5|2025-03-10|false|cooking", tasks.get(4).toSummary());
    }

    @Test
    public void testSummarize() {
        api.create("Task U", 2, "2025-04-10", "Learning");
        api.create("Task V", 5, null, "Hobby");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task U|2|2025-04-10|false|hobby,learning\n2|Task V|5||false|hobby", summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2025-05-10", "Travel");
        });
        assertEquals("Title cannot be blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task W", 0, "2025-05-10", "Travel");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task X", 6, "2025-05-10", "Travel");
        });
        assertEquals("Priority must be between 1 and 5", exception3.getMessage());

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Y", 3, "invalid-date", "Travel");
        });
        assertEquals("Invalid date format", exception4.getMessage());
    }
}