import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateValidTask() {
        int id = api.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("essential,shopping", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 6, "2024-01-15", "invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-02-01", "initial");
        api.edit(id, "Updated Title", 4, "2024-02-02", "updated");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-02", taskView.dueIso);
        assertEquals("updated", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("To Be Deleted", 1, "2024-02-03", "delete");
        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Complete Me", 5, "2024-02-04", "complete");
        api.setCompleted(id, true);
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    void testListWithFiltersAndSorting() {
        api.create("Task 1", 3, "2024-01-10", "work", "urgent");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 2, "2024-01-15", "work");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, 2, 5, "work", "2024-01-15", "2024-01-01", null);
        assertEquals(2, filteredTasks.size());
        assertEquals("Task 3", filteredTasks.get(0).title);
        assertEquals("Task 1", filteredTasks.get(1).title);

        String summary = api.summarize(filteredTasks);
        assertEquals("3|Task 3|2|2024-01-15|false|work\n1|Task 1|3|2024-01-10|false|urgent", summary);
    }

    @Test
    void testSummarize() {
        api.create("Summary Task 1", 4, "2024-02-05", "summary", "important");
        api.create("Summary Task 2", 1, null, "summary");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Summary Task 1|4|2024-02-05|false|important\n2|Summary Task 2|1||true|summary", summary);
    }
}