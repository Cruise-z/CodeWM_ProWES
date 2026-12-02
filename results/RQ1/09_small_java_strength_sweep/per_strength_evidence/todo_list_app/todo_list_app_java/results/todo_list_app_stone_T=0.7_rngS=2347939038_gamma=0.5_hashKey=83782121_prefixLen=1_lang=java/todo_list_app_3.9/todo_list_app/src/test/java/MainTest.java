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
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertFalse(task1.completed);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertFalse(task2.completed);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Original Title", 1, "2023-12-25", "Initial");

        api.edit(id, "Updated Title", 5, "2023-12-26", "Updated");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("updated,title", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task C", 2, "2023-12-26");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        api.setCompleted(id, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task X", 1, "2023-12-25", "Work");
        api.create("Task Y", 5, "2023-12-26", "Home");
        api.create("Task Z", 3, "2023-12-25", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-12-26", "2023-12-25", null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView taskX = filteredTasks.get(0);
        assertEquals("Task X", taskX.title);

        Main.TaskView taskZ = filteredTasks.get(1);
        assertEquals("Task Z", taskZ.title);

        filteredTasks = api.list(null, 5, 5, null, null, null, null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView highPriorityTask = filteredTasks.get(0);
        assertEquals(5, highPriorityTask.priority);
    }

    @Test
    public void testSorting() {
        api.create("Task D", 1, "2023-12-25");
        api.create("Task E", 5, "2023-12-25");
        api.create("Task F", 5, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        Main.TaskView task1 = tasks.get(0); // Should be Task D because its dueDate is earliest
        assertEquals("Task D", task1.title);

        Main.TaskView task2 = tasks.get(1);
        assertEquals("Task E", task2.title);

        Main.TaskView task3 = tasks.get(2);
        assertEquals("Task F", task3.title);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 1, "2023-12-25");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task G", 0, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception dueDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task H", 1, "25-Dec-2023"); // Incorrect date format
        });
        assertTrue(dueDateException.getMessage().startsWith("Invalid date format"));
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 1, "2023-12-25");
        api.create("Task J", 5, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task I|1|2023-12-25|false\n" +
                               "2|Task J|5||false";
        assertEquals(expectedSummary, summary);
    }
}