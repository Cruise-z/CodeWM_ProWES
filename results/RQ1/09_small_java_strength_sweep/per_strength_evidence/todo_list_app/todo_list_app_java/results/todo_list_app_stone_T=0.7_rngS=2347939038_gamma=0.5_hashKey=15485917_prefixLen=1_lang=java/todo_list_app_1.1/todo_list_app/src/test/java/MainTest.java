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
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        api.edit(taskId, "Updated Task B", 4, "2024-02-01", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task B", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-01", task.dueIso);
        assertEquals("home,personal", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task C", 2, "2024-03-01", "School");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task D", 3, "2024-04-01", "Project");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSort() {
        api.create("Task E", 3, "2024-05-01", "Work", "Urgent");
        api.create("Task F", 4, "2024-06-01", "Home");
        api.create("Task G", 2, "2024-07-01", "School");

        List<Main.TaskView> tasks = api.list(false, 3, 4, "work", "2024-06-01", "2024-05-01", null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task E", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-05-01", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task H", 3, "2024-08-01", "Work", "Urgent");
        api.create("Task I", 4, "2024-09-01", "Home");
        api.create("Task J", 2, "2024-10-01", "School");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task H|3|2024-08-01|false|urgent,work\n" +
                     "2|Task I|4|2024-09-01|false|home\n" +
                     "3|Task J|2|2024-10-01|false|school", summary);
    }

    @Test
    public void testValidationFailure() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-01", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 6, "2024-01-01", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 3, "invalid-date", "Work"));
    }
}