import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
        Main.TaskView task2 = tasks.get(1);

        assertEquals(1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        assertEquals(2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id1 = api.create("Task C", 1, "2023-12-25", "Christmas");
        api.edit(id1, "Christmas Shopping", 2, "2023-12-25", "Shopping", "Errands");

        Main.TaskView updatedTask = api.list(null, null, null, "shopping", null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Christmas Shopping", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(2, updatedTask.priority);
        assertEquals("2023-12-25", updatedTask.dueIso);
        assertEquals("christmas,errands,shopping", updatedTask.tagsCsv);

        api.delete(id1);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCompletionAndFilters() {
        int id1 = api.create("Task D", 1, "2023-11-11", "Work");
        int id2 = api.create("Task E", 5, "2023-11-12", "Personal");
        int id3 = api.create("Task F", 3, "2023-11-13", "Work");

        api.setCompleted(id1, true);

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-11-13", "2023-11-13", null);

        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);

        assertEquals(3, filteredTask.id);
        assertEquals(false, filteredTask.completed);
    }

    @Test
    public void testSortingAndSummarizer() {
        int id1 = api.create("Task G", 1, "2023-11-11", "Work");
        int id2 = api.create("Task H", 5, "2023-11-12", "Personal");
        int id3 = api.create("Task I", 5, "2023-11-12", "Work");

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        String expectedSummary = String.join("\n",
                "1|Task G|1|2023-11-11|false|work",
                "2|Task H|5|2023-11-12|false|personal",
                "3|Task I|5|2023-11-12|false|work"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("    ", 1, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "2023-13-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 1, "2023-11-11"));
        assertDoesNotThrow(() -> api.create("Task", 1, null));

        int id = api.create("Task", 1, "2023-11-11");
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 0, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "   ", 1, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task", 0, "2023-11-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task", 1, "2023-13-11"));
        assertDoesNotThrow(() -> api.edit(id, "Updated Task", 1, null));

        LocalDate validDate = LocalDate.now().plusDays(1);
        assertDoesNotThrow(() -> api.create("Task", 1, DateTimeFormatter.ISO_LOCAL_DATE.format(validDate)));
    }
}