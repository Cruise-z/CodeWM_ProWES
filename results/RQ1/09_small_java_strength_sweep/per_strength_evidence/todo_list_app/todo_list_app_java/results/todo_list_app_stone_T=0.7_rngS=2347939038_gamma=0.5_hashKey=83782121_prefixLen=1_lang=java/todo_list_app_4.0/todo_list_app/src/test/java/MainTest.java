import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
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
        int id = api.create("Task C", 1, "2023-12-12", "Personal");

        api.edit(id, "Updated Task C", 2, "2023-12-13", "UpdatedTag");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null)
                                      .stream()
                                      .findFirst()
                                      .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(2, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testCreateAndDelete() {
        int id = api.create("Task D", 5, "2023-11-11");

        assertNotNull(api.findById(id));

        api.delete(id);

        assertFalse(api.findById(id).isPresent());
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 1, "2023-11-11");

        assertFalse(api.findById(id).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());

        api.setCompleted(id, true);

        assertTrue(api.findById(id).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());
    }

    @Test
    public void testListWithFilters() {
        api.create("Task F", 1, "2023-12-12", "Work");
        api.create("Task G", 5, "2023-12-13", "Home");
        api.create("Task H", 5, "2023-12-14", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-12-14", "2023-12-12", null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView task1 = filteredTasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task F", task1.title);

        Main.TaskView task3 = filteredTasks.get(1);
        assertEquals(3, task3.id);
        assertEquals("Task H", task3.title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task I", 1, "2023-12-12", "Work");
        api.create("Task J", 5, "2023-12-11", "Home");
        api.create("Task K", 5, "2023-12-11", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertEquals(2, tasks.get(0).id);
        assertEquals(3, tasks.get(1).id);
        assertEquals(1, tasks.get(2).id);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task L", 1, "2023-12-12", "Work");
        api.create("Task M", 5, "2023-12-11", "Home");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("2|Task M|5|2023-12-11|false|home\n" +
                     "1|Task L|1|2023-12-12|false|work", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 1, "2023-12-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 0, "2023-12-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 6, "2023-12-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task P", 1, "2023-13-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task Q", 1, "2023-12-12", "   "));
    }

    private Optional<Main.Task> findById(int id) {
        return api.list(null, null, null, null, null, null, null)
                  .stream()
                  .map(tv -> api.findById(tv.id))
                  .flatMap(opt -> opt.stream())
                  .filter(task -> task.getId() == id)
                  .findFirst();
    }
}