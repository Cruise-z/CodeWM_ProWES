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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Buy groceries", 3, "2023-11-30", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, null, "pet");

        api.edit(id, "Feed dog", 4, null, "petcare");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(id, taskView.id);
        assertEquals("Feed dog", taskView.title);
        assertEquals(4, taskView.priority);
        assertNull(taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("petcare", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Schedule meeting", 2, "2023-12-01", "work");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Read book", 1, "2023-11-30", "leisure");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 4, "2023-12-31", "Home");
        api.create("Task C", 4, "2024-01-10", "Study");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 4, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10||\n2|Task B|4||done|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30", "shopping");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Walk dog", 6, "2023-11-30", "pet");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Walk dog", 4, "invalid-date", "pet");
        });
        assertEquals("Invalid date format, expected isoLocalDate. Provided: invalid-date", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}