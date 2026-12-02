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
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", api.summarize(tasks));
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 2, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Updated Task A|2|2024-01-15|false|personal", api.summarize(tasks));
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

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", api.summarize(tasks));
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(1, completeTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", api.summarize(incompleteTasks));
        assertEquals("2|Task B|5|null|true|home", api.summarize(completeTasks));
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work", api.summarize(workTasks));
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 3, 5, null, null, null, null);

        assertEquals(2, highPriorityTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|false|home", api.summarize(highPriorityTasks));
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);

        assertEquals(2, tasksBetweenDates.size());
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|2024-01-15|false|home", api.summarize(tasksBetweenDates));
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-15", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-10", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("3|Task C|3|2024-01-10|false|personal\n1|Task A|3|2024-01-15|false|urgent,work\n2|Task B|5|null|false|home", api.summarize(tasks));
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work", "Urgent"));
    }
}