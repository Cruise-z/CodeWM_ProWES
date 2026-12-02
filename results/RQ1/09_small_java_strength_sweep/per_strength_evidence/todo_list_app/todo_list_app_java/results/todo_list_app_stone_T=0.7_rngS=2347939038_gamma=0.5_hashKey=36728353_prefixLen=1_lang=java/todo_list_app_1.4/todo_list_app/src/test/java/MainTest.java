import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset the API to a clean state before each test
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(taskId, "Updated Task A", 4, "2024-01-11", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertTrue(tasks.get(0).tagsCsv.contains("personal"));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-09", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertNull(tasks.get(2).dueIso);
    }

    @Test
    public void testTagNormalization() {
        int taskId = api.create("Task A", 3, "2024-01-10", " Work ", " Urgent ");
        List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).tagsCsv.contains("work"));
        assertTrue(tasks.get(0).tagsCsv.contains("urgent"));
    }

    private void assertNull(String dueIso) {
        assertTrue(dueIso == null, "Expected due date to be null");
    }
}