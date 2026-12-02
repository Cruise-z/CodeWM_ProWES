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
        assertFalse(taskView.completed);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Write report", 4, "2023-11-20", "work");
        api.edit(id, "Review report", 5, "2023-11-22", "review");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Review report", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-11-22", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("review", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Walk dog", 2, null, "pet");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertTrue(api.findById(id).isEmpty());

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Finish assignment", 1, "2023-11-18", "study");
        assertFalse(api.findById(id).get().isCompleted());

        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted());

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 4, "2023-11-20", "work");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, 4, 5, "work", "2023-11-30", "2023-11-10", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 3", filteredTasks.get(0).title);

        filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 2", filteredTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 4, "2023-11-20", "work");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 2", sortedTasks.get(0).title); // Null due date comes first
        assertEquals("Task 1", sortedTasks.get(1).title); // Lower priority comes next
        assertEquals("Task 3", sortedTasks.get(2).title); // Higher priority comes last

        sortedTasks = api.list(null, null, null, null, null, null, "dueDate,priority,id");
        assertEquals("Task 2", sortedTasks.get(0).title); // Null due date comes first
        assertEquals("Task 1", sortedTasks.get(1).title); // Lower priority comes next
        assertEquals("Task 3", sortedTasks.get(2).title); // Higher priority comes last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-11-15", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task 2|5||done|home\n1|Task 1|3|2023-11-15|open|work", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-11-15", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-11-15", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-11-15", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "work"));
    }
}