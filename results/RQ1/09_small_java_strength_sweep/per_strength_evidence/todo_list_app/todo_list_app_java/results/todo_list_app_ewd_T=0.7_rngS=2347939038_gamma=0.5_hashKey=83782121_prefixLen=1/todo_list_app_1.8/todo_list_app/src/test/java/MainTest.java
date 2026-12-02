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
    public void testCreateAndList() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(id1, task1.id);
        assertEquals("Task A", task1.title);
        assertEquals(false, task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(id2, task2.id);
        assertEquals("Task B", task2.title);
        assertEquals(false, task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        int id = api.create("Task C", 2, "2024-02-15", "Project");

        api.edit(id, "Updated Task C", 4, "2024-02-20", "UpdatedTag");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-20", updatedTask.dueIso);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCompletionAndFilters() {
        int id1 = api.create("Task D", 1, "2024-03-01", "Personal");
        int id2 = api.create("Task E", 5, "2024-03-02", "Work");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(false, 1, 5, "work", null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);

        tasks = api.list(true, 1, 5, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task F", 3, "2024-04-10", "Gardening", "Spring");
        int id2 = api.create("Task G", 2, "2024-04-11", "Chores");

        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.join("\n",
                id2 + "|Task G|2|2024-04-11|false|chores",
                id1 + "|Task F|3|2024-04-10|true|gardening,spring"
        );

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-05-01", "Home");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task H", 0, "2024-05-02", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task I", 6, "2024-05-03", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task J", 3, "invalid-date", "Home");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}