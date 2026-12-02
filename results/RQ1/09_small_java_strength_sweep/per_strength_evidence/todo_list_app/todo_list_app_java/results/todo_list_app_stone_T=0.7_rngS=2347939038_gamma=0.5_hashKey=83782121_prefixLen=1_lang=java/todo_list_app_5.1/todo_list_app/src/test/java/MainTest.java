import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private static final int DEFAULT_PRIORITY = 1;
    private static final String DEFAULT_DUE_DATE = "2023-12-25";
    private static final String DEFAULT_TAG = "test";

    @BeforeEach
    public void setup() {
        Main.API api = new Main.API();
        api.reset();
    }

    @Test
    public void testBasicCrud() {
        Main.API api = new Main.API();

        // Create tasks
        int id1 = api.create("Task 1", DEFAULT_PRIORITY, DEFAULT_DUE_DATE, DEFAULT_TAG);
        int id2 = api.create("Task 2", 5, null, "urgent");

        assertNotNull(id1);
        assertNotNull(id2);

        // Retrieve and verify created task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertNotNull(task1);
        assertEquals("Task 1", task1.title);
        assertEquals(DEFAULT_PRIORITY, task1.priority);
        assertEquals(DEFAULT_DUE_DATE, task1.dueIso);
        assertEquals("test", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(t -> t.id == id2).findFirst().orElse(null);
        assertNotNull(task2);
        assertEquals("Task 2", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("urgent", task2.tagsCsv);

        // Update a task
        api.edit(id1, "Updated Task 1", 3, "2023-12-26", "updatedTag");
        tasks = api.list(null, null, null, null, null, null, null);

        task1 = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertNotNull(task1);
        assertEquals("Updated Task 1", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2023-12-26", task1.dueIso);
        assertEquals("updatedtag", task1.tagsCsv);

        // Delete a task
        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        task1 = tasks.stream().filter(t -> t.id == id1).findFirst().orElse(null);
        assertNull(task1);
    }

    @Test
    public void testCompletionAndFilters() {
        Main.API api = new Main.API();

        // Create tasks
        api.create("Task 1", 1, "2023-12-25", "work");
        api.create("Task 2", 5, null, "personal", "urgent");
        api.create("Task 3", 3, "2023-12-26", "work", "urgent");

        // Mark some as completed
        api.setCompleted(1, true);

        // List incomplete tasks with tag "urgent" or priority 5
        List<Main.TaskView> tasks = api.list(false, 5, null, "urgent", null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView urgentOrHigh = tasks.get(0);
        assertEquals(2, urgentOrHigh.id);

        tasks = api.list(false, null, null, "urgent", null, null, null);

        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, "urgent", "2023-12-26", "2023-12-26", null);

        assertEquals(1, tasks.size());

        Main.TaskView urgentWithinDateRange = tasks.get(0);
        assertEquals(3, urgentWithinDateRange.id);

        tasks = api.list(false, null, null, "personal", "2023-12-26", "2023-12-26", null);

        assertEquals(0, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, null, null, "dueDate ASC,priority DESC,id ASC");

        assertEquals(2, tasks.size());

        assertEquals(3, tasks.get(1).priority);

    }

    @Test
    public void testValidationFailureScenarios() {
        Main.API api = new Main.API();

        assertThrows(IllegalArgumentException.class, () -> api.create("    ", DEFAULT_PRIORITY, DEFAULT_DUE_DATE, DEFAULT_TAG));

        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 0, DEFAULT_DUE_DATE, DEFAULT_TAG));

        assertThrows(IllegalArgumentException.class, () -> api.create("Task", 6, DEFAULT_DUE_DATE, DEFAULT_TAG));

        assertThrows(IllegalArgumentException.class, () -> api.create("Task", DEFAULT_PRIORITY, "25-12-2023", DEFAULT_TAG));

        assertThrows(NullPointerException.class, () -> api.setCompleted(-1, true));

        assertThrows(NullPointerException.class, () -> api.delete(-1));

        assertThrows(NullPointerException.class, () -> api.updateTask(-1, "NewTitle", DEFAULT_PRIORITY, DEFAULT_DUE_DATE, DEFAULT_TAG));

    }

    @Test
    public void testDeterministicSummarizer() {
        Main.API api = new Main.API();

        api.create("Task 1", 1, "2023-12-25", "test");
        api.create("Task 2", 5, "2023-12-26", "urgent");
        api.create("Task 3", 5, "2023-12-26", "personal", "urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        
        String expectedSummary = 
            "1|Task 1|1|2023-12-25|false|test\n" +
            "2|Task 2|5|2023-12-26|false|urgent\n" +
            "3|Task 3|5|2023-12-26|false|personal,urgent";

        assertEquals(expectedSummary, summary.trim());
    }
}