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
        int id = api.create("Finish assignment", 4, "2023-11-30", "school");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Read book", 4, "2023-11-30", "reading", "hobby");
        api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.create("Walk cat", 5, "2023-12-02", "petcare", "urgent");

        List<Main.TaskView> filteredTasks = api.list(null, 4, 4, "petcare", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Walk dog", filteredTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Walk cat", 5, "2023-12-02", "petcare", "urgent");
        api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.create("Read book", 4, "2023-11-30", "reading", "hobby");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Read book", sortedTasks.get(0).title);
        assertEquals("Walk dog", sortedTasks.get(1).title);
        assertEquals("Walk cat", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Walk cat", 5, "2023-12-02", "petcare", "urgent");
        api.create("Walk dog", 4, "2023-12-01", "petcare");
        api.create("Read book", 4, "2023-11-30", "reading", "hobby");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "3|Read book|4|2023-11-30|false|hobby\n" +
                "4|Walk dog|4|2023-12-01|false|petcare\n" +
                "5|Walk cat|5|2023-12-02|false|petcare,urgent",
                summary
        );
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }
}