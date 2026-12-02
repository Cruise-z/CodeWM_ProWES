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

        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 2, "2023-11-30", "pet");
        api.edit(id, "Feed dog", 4, "2023-11-30", "pet", "routine");

        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertEquals(id, taskView.id);
        assertEquals("Feed dog", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-11-30", taskView.dueIso);
        assertEquals("pet,routine", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 1, null, "home");
        api.delete(id);
        assertFalse(api.findById(id).isPresent());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Read book", 5, null, "leisure");
        api.setCompleted(id, true);

        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 4, "2024-01-15", "work", "urgent");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, 3, 5, "work", "2024-01-31", "2024-01-09", null);
        assertEquals(2, tasks.size());

        assertEquals(1, tasks.get(0).id);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);
        assertFalse(tasks.get(0).completed);

        assertEquals(3, tasks.get(1).id);
        assertEquals(4, tasks.get(1).priority);
        assertEquals("2024-01-15", tasks.get(1).dueIso);
        assertEquals("urgent,work", tasks.get(1).tagsCsv);
        assertFalse(tasks.get(1).completed);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task A|3|2024-01-10|open|urgent,work\n" +
                "2|Task B|5||done|home", 
                summary
        );
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}