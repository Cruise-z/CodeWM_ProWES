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
    public void testCreateAndDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        api.delete(taskId);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        assertEquals(1, taskId);

        api.edit(taskId, "Updated Task B", 4, "2024-01-15", "Personal");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task B", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-15", tasks.get(0).dueIso);
        assertEquals("home,personal", tasks.get(0).tagsCsv);
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 2, "2024-02-01", "Shopping");
        assertEquals(1, taskId);

        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        api.setCompleted(taskId, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task D", 1, "2024-01-01", "Work");
        api.create("Task E", 3, "2024-01-02", "Home");
        api.create("Task F", 5, null, "Shopping");

        List<Main.TaskView> filteredByPriority = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, filteredByPriority.size());
        assertEquals("Task D", filteredByPriority.get(0).title);

        List<Main.TaskView> filteredByTag = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals("Task E", filteredByTag.get(0).title);

        List<Main.TaskView> filteredByDueDate = api.list(null, null, null, null, "2024-01-02", null, null);
        assertEquals(1, filteredByDueDate.size());
        assertEquals("Task E", filteredByDueDate.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task G", 2, "2024-01-10", "Work");
        api.create("Task H", 3, "2024-01-01", "Home");
        api.create("Task I", 1, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task H", tasks.get(0).title);
        assertEquals("Task G", tasks.get(1).title);
        assertEquals("Task I", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task J", 1, "2024-01-01", "Work");
        api.create("Task K", 5, "2024-01-15", "Home");
        api.create("Task L", 3, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task J|1|2024-01-01|false|work\n2|Task K|5|2024-01-15|false|home\n3|Task L|3||false|shopping", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage().split(": ")[0]);
    }
}