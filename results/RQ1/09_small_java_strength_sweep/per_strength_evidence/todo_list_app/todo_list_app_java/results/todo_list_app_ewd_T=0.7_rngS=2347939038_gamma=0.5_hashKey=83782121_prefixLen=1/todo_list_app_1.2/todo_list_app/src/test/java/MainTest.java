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
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");

        api.edit(taskId, "Updated Task A", 5, "2024-02-15", "Updated Tag");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Updated Task A|5|2024-02-15|false|updated tag", api.summarize(List.of(task)));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");

        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");

        api.setCompleted(taskId, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("1|Task A|3|2024-01-10|true|work", api.summarize(List.of(task)));
    }

    @Test
    public void testFilterByCompleted() {
        int task1Id = api.create("Task A", 3, "2024-01-10", "Work");
        int task2Id = api.create("Task B", 5, null, "Home");

        api.setCompleted(task2Id, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertEquals("2|Task B|5||true|home", api.summarize(completedTasks));
        assertEquals("1|Task A|3|2024-01-10|false|work", api.summarize(pendingTasks));
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Personal");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, workTasks.size());
        assertEquals("1|Task A|3|2024-01-10|false|personal,work", api.summarize(workTasks));
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3to5 = api.list(null, 3, 5, null, null, null, null);

        assertEquals(2, priority3to5.size());
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5||false|home", api.summarize(priority3to5));

        List<Main.TaskView> priority5 = api.list(null, 5, 5, null, null, null, null);

        assertEquals(1, priority5.size());
        assertEquals("2|Task B|5||false|home", api.summarize(priority5));
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-02-15", "Home");

        List<Main.TaskView> dueBetween = api.list(null, null, null, null, "2024-01-31", "2024-02-15", null);

        assertEquals(1, dueBetween.size());
        assertEquals("2|Task B|5|2024-02-15|false|home", api.summarize(dueBetween));
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 5, "2024-02-15", "Home");
        api.create("Task B", 3, "2024-01-10", "Work");
        api.create("Task A", 3, "2024-01-10", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("2|Task B|3|2024-01-10|false|work\n3|Task A|3|2024-01-10|false|personal\n1|Task C|5|2024-02-15|false|home", api.summarize(tasks));
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}