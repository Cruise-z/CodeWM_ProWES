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

        List<Main.TaskView> filteredByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals("Task D", filteredByTag.get(0).title);

        List<Main.TaskView> filteredByPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, filteredByPriorityRange.size());
        assertEquals("Task E", filteredByPriorityRange.get(0).title);

        List<Main.TaskView> filteredByDueBounds = api.list(null, null, null, null, "2024-01-02", "2024-01-02", null);
        assertEquals(1, filteredByDueBounds.size());
        assertEquals("Task E", filteredByDueBounds.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task G", 5, "2024-01-01", "Work");
        api.create("Task H", 3, null, "Home");
        api.create("Task I", 2, "2024-01-02", "Shopping");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task H", sortedTasks.get(0).title); // null due date first
        assertEquals("Task G", sortedTasks.get(1).title); // lower priority second
        assertEquals("Task I", sortedTasks.get(2).title); // higher priority last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task J", 1, "2024-01-01", "Work");
        api.create("Task K", 5, "2024-01-02", "Home");
        api.create("Task L", 3, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task J|1|2024-01-01|false|work\n" +
                "2|Task K|5|2024-01-02|false|home\n" +
                "3|Task L|3|null|false|shopping",
                summary
        );
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 3, "2024-01-10", "   ", "Urgent");
        });
        assertEquals("Tag cannot be null or blank", exception.getMessage());
    }
}