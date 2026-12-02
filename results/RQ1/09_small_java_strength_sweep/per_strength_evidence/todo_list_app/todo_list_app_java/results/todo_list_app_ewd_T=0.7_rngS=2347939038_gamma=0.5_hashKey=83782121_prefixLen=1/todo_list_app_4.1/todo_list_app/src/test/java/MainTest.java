import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private static final Main.API api = new Main.API();

    @BeforeEach
    public void setUp() {
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertFalse(task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertFalse(task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 1, "2023-12-25", "Christmas");

        api.edit(id, "Updated Task C", 2, "2023-12-26", "Party");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("christmas,party", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task D", 5, null, "Work");

        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);

        api.setCompleted(id, true);

        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task E", 1, "2023-11-11", "Shopping", "Personal");
        api.create("Task F", 5, "2023-11-12", "Work", "Important", "Critical");
        api.create("Task G", 3, "2023-11-13", "Travel");
        api.create("Task H", 1, "2023-11-14", "Shopping", "Personal");

        List<Main.TaskView> filteredAndSortedTasks = api.list(false, 1, 5, "shopping", "2023-11-14", "2023-11-11", null);

        assertEquals(2, filteredAndSortedTasks.size());

        Main.TaskView task1 = filteredAndSortedTasks.get(0);
        assertEquals(1, task1.id);
        assertEquals("Task E", task1.title);

        Main.TaskView task2 = filteredAndSortedTasks.get(1);
        assertEquals(2, task2.id);
        assertEquals("Task H", task2.title);

        List<Main.TaskView> allTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(4, allTasks.size());

        Main.TaskView sortedFirstTask = allTasks.get(0);
        assertEquals(1, sortedFirstTask.id);

        Main.TaskView sortedLastTask = allTasks.get(3);
        assertEquals(3, sortedLastTask.id);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception;

        assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("     ", 1, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 0, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 6, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 1, "25-Dec-23"));
        assertThrows(RuntimeException.class, () -> api.edit(1, null, 0, null)); // No task with ID 1 exists

        try {
            api.create("Task I", 1, "25-Dec-23"); // Should fail due to date parsing
        } catch (IllegalArgumentException ex) {
            assertTrue(ex.getMessage().startsWith("Invalid due date"));
        }
    }

    @Test
    public void testDeterministicSummarizer() {
        int idA = api.create("Task K", 1, "2023-11-11");
        int idB = api.create("Task L", 5, null);

        api.setCompleted(idB, true);

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        String expectedSummary = String.format("" +
                "%d|Task K|1|2023-11-11|false|\n" +
                "%d|Task L|5||true|\n", idA, idB);

        assertEquals(expectedSummary, summary.trim());
    }
}