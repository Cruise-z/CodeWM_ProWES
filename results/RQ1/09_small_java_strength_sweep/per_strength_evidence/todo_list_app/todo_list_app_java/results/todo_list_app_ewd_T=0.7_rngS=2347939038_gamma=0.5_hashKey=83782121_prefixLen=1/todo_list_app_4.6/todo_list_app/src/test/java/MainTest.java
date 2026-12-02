import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private static final Main.API api = Main.apiInstance;

    @BeforeEach
    public void setUp() {
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        // Create tasks
        final int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        final int id2 = api.create("Task B", 5, null, "Home");

        // List tasks, expect Task A only since Task B has null dueDate
        final List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);

        assertEquals(1, tasks.size(), "Expected 1 task with tag 'work'");
        final Main.TaskView taskA = tasks.get(0);

        assertEquals(1, taskA.id, "Expected task ID 1");
        assertEquals("Task A", taskA.title, "Expected title 'Task A'");
        assertEquals(3, taskA.priority, "Expected priority 3");
        assertEquals("2024-01-10", taskA.dueIso, "Expected dueDate '2024-01-10'");
        assertFalse(taskA.completed, "Expected completed status false");
        assertEquals("urgent,work", taskA.tagsCsv, "Expected tags 'urgent,work'");
    }

    @Test
    public void testCreateAndListCompleted() {
        final int id1 = api.create("Task C", 1, "2023-12-25");
        final int id2 = api.create("Task D", 5, "2023-11-11");

        // Mark Task C as completed
        api.setCompleted(id1, true);

        // List completed tasks, expect Task C only
        final List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size(), "Expected 1 completed task");
        final Main.TaskView taskC = tasks.get(0);

        assertEquals(1, taskC.id, "Expected task ID 1");
        assertTrue(taskC.completed, "Expected completed status true");
    }

    @Test
    public void testValidationErrors() {
        assertThrows(IllegalArgumentException.class, () -> api.create("    ", 1, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "25-Dec-2023"));
        assertThrows(NoSuchElementException.class, () -> api.setCompleted(999, true));
        assertThrows(NoSuchElementException.class, () -> api.delete(999));
        assertThrows(NoSuchElementException.class, () -> api.edit(999, "New Title", 1, "2023-12-25"));
        assertThrows(NoSuchElementException.class, () -> api.list(null, null, null, null, null, null, "invalidSortSpec"));
        assertThrows(NoSuchElementException.class, () -> api.summarize(null));
    }

    @Test
    public void testSummary() {
        final int id1 = api.create("Task X", 1, "2023-12-25");
        final int id2 = api.create("Task Y", 5, null, "Home");

        final List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        final String summary = api.summarize(tasks);
        
        final String expected =
                String.format("%d|Task X|1|2023-12-25|false\n", id1) +
                String.format("%d|Task Y|5|null|false|home", id2);

        assertEquals(expected, summary, "Expected summary did not match");
    }
}