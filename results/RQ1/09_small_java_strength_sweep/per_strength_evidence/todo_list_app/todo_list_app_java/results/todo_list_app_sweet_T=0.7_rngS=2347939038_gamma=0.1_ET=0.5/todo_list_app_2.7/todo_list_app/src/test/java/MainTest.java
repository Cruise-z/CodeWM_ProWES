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
        int id = api.create("Buy groceries", 3, "2023-11-15", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-11-15", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, "2023-11-16", "petcare");
        api.edit(id, "Walk cat", 5, "2023-11-17", "petcare", "urgent");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Walk cat", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-11-17", taskView.dueIso);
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
        api.create("Read book", 4, "2023-11-15", "reading", "hobby");
        api.create("Write report", 3, "2023-11-16", "work", "urgent");
        api.create("Go to gym", 2, "2023-11-15", "fitness", "personal");

        List<Main.TaskView> filteredTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());

        filteredTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Write report", filteredTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 2, "2023-11-15", "a");
        api.create("Task 2", 3, "2023-11-15", "b");
        api.create("Task 3", 4, null, "c");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 3", tasks.get(0).title); // null due date should be last
        assertEquals("Task 2", tasks.get(1).title); // higher priority
        assertEquals("Task 1", tasks.get(2).title); // lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-11-15", "invalid"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid task", 6, "2023-11-15"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid task", 0, "2023-11-15"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid task", 3, "invalid-date"));
    }
}