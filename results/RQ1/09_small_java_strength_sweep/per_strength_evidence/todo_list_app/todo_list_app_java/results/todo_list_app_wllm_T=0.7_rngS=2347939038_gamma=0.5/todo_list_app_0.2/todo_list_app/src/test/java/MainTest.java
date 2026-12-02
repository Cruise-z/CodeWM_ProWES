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
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2023-12-02", "reading");
        api.edit(taskId, "Finish reading book", 4, "2023-12-03", "finished");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Finish reading book", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-03", taskView.dueIso);
        assertEquals("finished", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 1, "2023-12-04", "housework");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Walk dog", 5, "2023-12-05", "pet");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 2, 4, "work", null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|true|home", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "invalid-date", "invalid tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-01");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
}