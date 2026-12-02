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
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.edit(id, "Walk cat", 5, "2023-12-02", "petcare", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Walk cat", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("petcare,urgent", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Schedule meeting", 2, "2023-11-30");
        api.delete(id);

        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish assignment", 4, "2023-11-30");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2023-11-30", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 4, "2023-11-30", "work", "urgent");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task X", 4, "2023-11-30", "review");
        api.create("Task Y", 2, "2023-11-30", "review", "final");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task X|4|2023-11-30|false|review\n2|Task Y|2|2023-11-30|true|final", summary);
    }

    @Test
    public void testValidationErrors() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Schedule meeting", 6, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Schedule meeting", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());
    }
}