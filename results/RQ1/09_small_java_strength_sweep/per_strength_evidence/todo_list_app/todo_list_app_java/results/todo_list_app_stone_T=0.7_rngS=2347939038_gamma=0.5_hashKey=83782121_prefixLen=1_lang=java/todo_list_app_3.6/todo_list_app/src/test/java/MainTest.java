import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testCreateAndEdit() {
        int id = api.create("Task C", 4, "2023-12-25", "Shopping", "Christmas");

        api.edit(id, "Updated Task C", 5, "2023-12-26", "Festive", "Gifts");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null)
                                      .stream()
                                      .filter(task -> task.id == id)
                                      .findFirst()
                                      .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("christmas,festive,gifts", updatedTask.tagsCsv);
    }

    @Test
    public void testCreateAndDelete() {
        int id = api.create("Task D", 1, "2023-11-11");

        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 2, "2023-11-11");

        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null)
                                        .stream()
                                        .filter(task -> task.id == id)
                                        .findFirst()
                                        .orElseThrow(() -> new AssertionError("Task not found"));

        assertTrue(completedTask.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task F", 1, "2023-12-25", "Home");
        api.create("Task G", 5, "2023-12-26", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "home", "2023-12-26", "2023-12-25", null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);
        assertEquals("Task F", filteredTask.title);
    }

    @Test
    public void testListWithSorting() {
        api.create("Task H", 1, "2023-12-25");
        api.create("Task I", 5, "2023-12-25");
        api.create("Task J", 5, null);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, "dueasc,nullslast,prioritydesc,idasc");

        assertEquals(3, tasks.size());

        assertEquals(3, tasks.get(0).priority); // nulls last
        assertEquals(5, tasks.get(1).priority); // highest priority
        assertEquals(5, tasks.get(2).priority); // highest priority, smallest id
    }

    @Test
    public void testSummarize() {
        api.create("Task K", 1, "2023-12-25");
        api.create("Task L", 5, "2023-12-26");
        api.setCompleted(2, true);

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        String expectedSummary = "1|Task K|1|2023-12-25|false|\n2|Task L|5|2023-12-26|true|";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, null, "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, null, "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, null, "Tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "2023-13-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "2023-12-25", "Tag 1")); // space in tag
    }
}