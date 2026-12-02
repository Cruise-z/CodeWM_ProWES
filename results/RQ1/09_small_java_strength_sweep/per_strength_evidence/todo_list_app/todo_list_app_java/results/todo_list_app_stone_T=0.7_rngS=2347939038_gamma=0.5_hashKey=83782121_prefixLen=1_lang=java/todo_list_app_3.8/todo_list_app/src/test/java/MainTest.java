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
        int id = api.create("Task C", 2, "2023-12-12", "Personal");

        api.edit(id, "Updated Task C", 1, "2023-12-13", "UpdatedTag");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-13", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);
    }

    @Test
    public void testCreateAndDelete() {
        int id = api.create("Task D", 5, "2023-11-11", "Shopping");

        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, "2023-11-11", "Fitness");

        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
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

        Main.TaskView task2 = filteredTasks.get(1);
        assertEquals(3, task2.id);
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 1, "2023-12-12", "Work");
        api.create("Task J", 5, "2023-12-13", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task I|1|2023-12-12|false|work\n" +
                               "2|Task J|5|2023-12-13|false|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 1, "2023-12-12", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task K", 0, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task L", 5, "2023-12-12-12", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}