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
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 4, "2024-02-10", "Updated", "Tag");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Updated Task A|4|2024-02-10|false|tag,updated,urgent,work", task.toSummary());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", task.toSummary());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals("2|Task B|5||true|home", completedTasks.get(0).toSummary());

        assertEquals(1, pendingTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", pendingTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", workTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);

        assertEquals(1, highPriorityTasks.size());
        assertEquals("2|Task B|5||false|home", highPriorityTasks.get(0).toSummary());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-15", "Home");

        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-02-15", "2024-01-10", null);

        assertEquals(2, filteredTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", filteredTasks.get(0).toSummary());
        assertEquals("2|Task B|5|2024-02-15|false|home", filteredTasks.get(1).toSummary());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-10", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("3|Task C|2|2024-01-10|false|home", tasks.get(0).toSummary());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", tasks.get(1).toSummary());
        assertEquals("2|Task B|5||false|home", tasks.get(2).toSummary());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}