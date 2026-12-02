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
    public void testCreateAndEdit() {
        int id = api.create("Task C", 2, "2023-12-12", "Personal");

        api.edit(id, "Updated Task C", 1, "2023-12-13", "UpdatedTag");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testCreateAndDelete() {
        int id = api.create("Task D", 4, "2023-11-11", "Shopping");

        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, null, "Travel");

        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task F", 1, "2023-11-11", "Work");
        api.create("Task G", 5, "2023-12-12", "Personal");
        api.create("Task H", 3, "2023-11-11", "Shopping", "Home");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-12-12", "2023-11-11", null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);
        assertEquals(1, filteredTask.id);
        assertEquals("Task F", filteredTask.title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task I", 5, "2023-12-12", "Work");
        api.create("Task J", 1, "2023-11-11", "Personal");
        api.create("Task K", 5, "2023-11-11", "Shopping", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task K", tasks.get(0).title); // Same date, highest priority, lowest id
        assertEquals("Task I", tasks.get(1).title); // Higher date
        assertEquals("Task J", tasks.get(2).title); // Lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task L", 1, "2023-11-11", "Work");
        api.create("Task M", 5, "2023-12-12", "Personal");
        api.create("Task N", 5, "2023-11-11", "Shopping", "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("2|Task L|1|2023-11-11|false|work\n" +
                     "3|Task N|5|2023-11-11|false|home,shopping\n" +
                     "1|Task M|5|2023-12-12|false|personal", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 1, "2023-11-11");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 0, "2023-11-11");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 1, "2023-11-11-123");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format"));
    }
}