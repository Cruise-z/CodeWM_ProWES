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
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 1, "2023-12-25", "Personal");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task C", task.title);

        api.edit(id, "Updated Task C", 2, "2023-12-26", "Updated");
        task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task C", task.title);
        assertEquals(2, task.priority);
        assertEquals("2023-12-26", task.dueIso);
        assertEquals("personal,updated", task.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task D", 1, null, "Work");

        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        api.setCompleted(id, true);

        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testValidationErrors() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2023-12-25"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2023-12-25"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "25-Dec-2023"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());
    }

    @Test
    public void testSummarize() {
        api.create("Task E", 1, "2023-12-25", "Work");
        api.create("Task F", 5, null, "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("1|Task E|1|2023-12-25|false|work\n2|Task F|5||false|home", summary);
    }

    @Test
    public void testFilters() {
        api.create("Task G", 1, "2023-12-25", "Work");
        api.create("Task H", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", null, null, null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView task = filteredTasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task G", task.title);
    }

    @Test
    public void testSorting() {
        api.create("Task I", 1, "2023-12-25", "Work");
        api.create("Task J", 5, "2023-12-26", "Home");
        api.create("Task K", 5, "2023-12-26", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertEquals(1, tasks.get(0).id);
        assertEquals(3, tasks.get(1).id);
        assertEquals(2, tasks.get(2).id);
    }
}