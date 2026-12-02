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
        api.create("Task E", 3, "2024-01-02", "Home", "Chores");
        api.create("Task F", 5, null, "Leisure");

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksByTag.size());
        assertEquals("Task E", tasksByTag.get(0).title);

        List<Main.TaskView> tasksByPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasksByPriorityRange.size());
        assertEquals("Task E", tasksByPriorityRange.get(0).title);

        List<Main.TaskView> tasksByDueBounds = api.list(null, null, null, null, "2024-01-02", "2024-01-02", null);
        assertEquals(1, tasksByDueBounds.size());
        assertEquals("Task E", tasksByDueBounds.get(0).title);

        List<Main.TaskView> tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasksByCompleted.size());

        api.setCompleted(1, true);
        tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasksByCompleted.size());
    }

    @Test
    public void testSortingTasks() {
        api.create("Task G", 3, "2024-01-01", "Work");
        api.create("Task H", 1, null, "Home");
        api.create("Task I", 2, "2024-01-01", "Leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task H", tasks.get(0).title); // Null due date first
        assertEquals("Task I", tasks.get(1).title); // Same due date, lower priority
        assertEquals("Task G", tasks.get(2).title); // Same due date and priority, lower id
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task J", 5, "2024-01-10", "Work", "Important");
        api.create("Task K", 1, "2024-01-11", "Home", "Chores");
        api.setCompleted(1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task J|5|2024-01-10|true|important,work\n2|Task K|1|2024-01-11|false|chores,home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }
}