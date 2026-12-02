import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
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
    public void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Home", "Updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("home,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-05", "Home");
        api.create("Task C", 2, "2024-02-01", "Work");

        List<Main.TaskView> tasks = api.list(false, 2, 4, "work", "2024-01-15", "2023-12-31", null);

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("work,urgent", taskView.tagsCsv);
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                                 "2|Task B|5|null|true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
    }
}