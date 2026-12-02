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
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-31", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Read book", 2, "2024-01-01", "reading");

        api.edit(id, "Finish reading book", 1, "2024-01-02", "book", "review");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Finish reading book", taskView.title);
        assertEquals(1, taskView.priority);
        assertEquals("2024-01-02", taskView.dueIso);
        assertEquals("book,review", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean room", 4, null, "home");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertNull(api.findById(id));
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Walk dog", 5, null, "pet");
        assertFalse(api.findById(id).orElseThrow().isCompleted());

        api.setCompleted(id, true);
        assertTrue(api.findById(id).orElseThrow().isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2024-01-10");
        int id2 = api.create("Task 2", 5, null);
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2024-01-10", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 4, "2024-01-11", "work", "urgent");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(2, workTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2024-01-10");
        api.create("Task 2", 3, null);
        api.create("Task 3", 5, "2024-01-11");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, midPriorityTasks.size());
        assertEquals(3, midPriorityTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2024-01-10");
        api.create("Task 2", 5, "2024-01-15");
        api.create("Task 3", 4, "2024-01-12");

        List<Main.TaskView> tasksInRange = api.list(null, null, null, null, "2024-01-12", "2024-01-14", null);

        assertEquals(1, tasksInRange.size());
        assertEquals(4, tasksInRange.get(0).priority);
    }

    @Test
    public void testSorting() {
        api.create("Task 1", 3, "2024-01-15");
        api.create("Task 2", 5, "2024-01-15");
        api.create("Task 3", 4, "2024-01-10");
        api.create("Task 4", 4, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("2024-01-15", tasks.get(1).dueIso);
        assertEquals("2024-01-15", tasks.get(2).dueIso);
        assertNull(tasks.get(3).dueIso);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(4, tasks.get(2).priority);
        assertEquals(4, tasks.get(3).priority);
        assertEquals(1, tasks.get(1).id);
        assertEquals(3, tasks.get(2).id);
        assertEquals(2, tasks.get(3).id);
    }

    @Test
    public void testSummarize() {
        api.create("Task 1", 3, "2024-01-15", "work");
        api.create("Task 2", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|3|2024-01-15|false|work\n2|Task 2|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 0, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 6, "2024-01-15"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task", 3, "invalid-date"));
    }

    private Main.Task findById(int id) {
        return api.repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
    }
}