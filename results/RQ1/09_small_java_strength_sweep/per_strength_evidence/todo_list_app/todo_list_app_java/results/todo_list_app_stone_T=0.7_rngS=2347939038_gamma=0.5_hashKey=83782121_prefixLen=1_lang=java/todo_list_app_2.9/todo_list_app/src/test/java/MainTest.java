import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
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
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2023-12-12", "Personal");

        api.edit(id, "Updated Task C", 1, "2023-12-13", "UpdatedTag");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCompletionAndFilters() {
        api.create("Task D", 1, "2023-12-12", "Work");
        api.create("Task E", 5, "2023-12-13", "Work");

        api.setCompleted(1, true);

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-12-13", "2023-12-12", null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView task = filteredTasks.get(0);
        assertEquals("Task E", task.title);
    }

    @Test
    public void testSorting() {
        api.create("Task F", 1, "2023-12-12", "Work");
        api.create("Task G", 5, "2023-12-13", "Home");
        api.create("Task H", 1, "2023-12-12", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertEquals("Task H", tasks.get(0).title); // Same date, priority, and id
        assertEquals("Task F", tasks.get(1).title); // Same date, lower priority
        assertEquals("Task G", tasks.get(2).title); // Higher date
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 1, "2023-12-12", "Work");
        api.create("Task J", 5, "2023-12-13", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task I|1|2023-12-12|false|work\n2|Task J|5|2023-12-13|false|home", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-12-12", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task K", 6, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 1, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}