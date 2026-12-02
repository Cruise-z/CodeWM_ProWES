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
        int id = api.create("Clean room", 2, null, "chores");
        api.delete(id);
        assertFalse(api.findById(id).isPresent());

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish assignment", 1, "2023-11-15", "school");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Read book", 4, "2023-11-30", "reading", "hobby");
        api.create("Write letter", 3, "2023-11-30", "mail", "personal");
        api.create("Go to gym", 2, "2023-12-01", "fitness", "health");

        List<Main.TaskView> filteredTasks = api.list(null, 3, 4, null, "2023-11-30", null, null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2023-11-30", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2023-11-29", "leisure");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task B", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Pay bills", 4, "2023-12-02", "finance");
        api.create("Visit dentist", 1, "2023-11-28", "health");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Visit dentist|1|2023-11-28|true|health\n2|Pay bills|4|2023-12-02|false|finance", summary);
    }

    @Test
    public void testValidationFailure() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-11-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid task", 6, "2023-11-30"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid task", 3, "invalid-date"));
    }
}