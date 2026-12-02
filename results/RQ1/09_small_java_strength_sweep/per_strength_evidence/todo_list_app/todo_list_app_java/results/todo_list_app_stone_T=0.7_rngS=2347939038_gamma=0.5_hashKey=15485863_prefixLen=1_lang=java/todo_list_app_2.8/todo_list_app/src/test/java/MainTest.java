import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCrudOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task B", tasks.get(1).title);

        api.edit(taskId1, "Task A Updated", 2, "2024-01-11");
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);

        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 4, "2024-02-01", "Personal");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        api.setCompleted(taskId, true);
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testFiltering() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 1", filteredTasks.get(0).title);

        filteredTasks = api.list(false, 1, 2, "home", null, null, null);
        assertEquals(0, filteredTasks.size());

        filteredTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 1", filteredTasks.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-01", "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
    }

    @Test
    public void testSummarization() {
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task 2|5|null|false|home\n1|Task 1|3|2024-01-10|false|urgent", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));

        int taskId = api.create("Task 1", 3, "2024-01-10");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1", 0, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1", 6, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task 1", 3, "invalid-date"));

        assertThrows(IllegalArgumentException.class, () -> api.delete(-1));
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(-1, true));
    }
}