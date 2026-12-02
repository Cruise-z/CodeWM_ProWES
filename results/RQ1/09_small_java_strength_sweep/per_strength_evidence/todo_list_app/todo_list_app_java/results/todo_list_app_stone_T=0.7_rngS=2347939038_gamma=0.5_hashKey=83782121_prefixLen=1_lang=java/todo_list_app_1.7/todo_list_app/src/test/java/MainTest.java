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
        api.create("Task J", 2, "2024-09-10", "Study");
        api.create("Task K", 4, "2024-10-15", "Exercise");
        api.create("Task L", 5, "2024-11-20", "Relax");

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(2, mediumPriorityTasks.size());
        assertEquals("1|Task J|2|2024-09-10|false|study", mediumPriorityTasks.get(0).toSummary());
        assertEquals("2|Task K|4|2024-10-15|false|exercise", mediumPriorityTasks.get(1).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task M", 1, "2024-12-25", "Christmas");
        api.create("Task N", 5, "2025-01-15", "New Year");
        api.create("Task O", 3, "2025-02-20", "Valentine's Day");

        List<Main.TaskView> tasksInJanuary = api.list(null, null, null, null, "2025-01-31", "2025-01-01", null);

        assertEquals(1, tasksInJanuary.size());
        assertEquals("2|Task N|5|2025-01-15|false|new year", tasksInJanuary.get(0).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task P", 5, "2025-03-15", "Spring Cleaning");
        api.create("Task Q", 1, "2025-03-15", "Spring Break");
        api.create("Task R", 3, null, "Spring Planting");
        api.create("Task S", 3, "2025-03-10", "Spring Study");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("4|Task S|3|2025-03-10|false|spring study", tasks.get(0).toSummary());
        assertEquals("1|Task P|5|2025-03-15|false|spring cleaning", tasks.get(1).toSummary());
        assertEquals("2|Task Q|1|2025-03-15|false|spring break", tasks.get(2).toSummary());
        assertEquals("3|Task R|3||false|spring planting", tasks.get(3).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task T", 2, "2025-04-10", "Spring Trip");
        api.create("Task U", 1, "2025-04-15", "Spring Exam");
        api.create("Task V", 5, null, "Spring Holidays");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task T|2|2025-04-10|false|spring trip\n" +
                     "2|Task U|1|2025-04-15|false|spring exam\n" +
                     "3|Task V|5||false|spring holidays", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 1, "2025-05-15", "Vacation");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Summer Camp", 0, "2025-06-20", "Fun");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Summer Camp", 6, "2025-06-20", "Fun");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Summer Camp", 1, "2025-13-20", "Fun");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}