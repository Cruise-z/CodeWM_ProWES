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
        Main.Repository repository = new Main.InMemoryRepository(new Main.IdGenerator());
        Main.Validator validator = new Main.Validator();
        this.api = new Main.API(repository, validator);
    }

    @Test
    public void testBasicCrud() {
        // Reset repository
        api.reset();

        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve and verify created tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElseThrow();
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("home,urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(t -> t.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);

        // Edit task
        api.edit(id1, "Updated Task A", 1, "2025-01-10", "UpdatedTag");
        tasks = api.list(null, null, null, null, null, null, null);

        taskA = tasks.stream().filter(t -> t.id == id1).findFirst().orElseThrow();
        assertEquals("Updated Task A", taskA.title);
        assertEquals(1, taskA.priority);
        assertEquals("2025-01-10", taskA.dueIso);
        assertEquals("updatedtag", taskA.tagsCsv);

        // Delete task
        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        taskB = tasks.stream().filter(t -> t.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", taskB.title);

        // Delete non-existent task (should not throw)
        assertDoesNotThrow(() -> api.delete(99));
    }

    @Test
    public void testCompletionAndFiltersSorting() {
        // Reset repository
        api.reset();

        // Create tasks
        api.create("Task C", 3, "2023-12-25", "Work");
        api.create("Task D", 5, "2023-12-25", "Home");
        api.create("Task E", 1, null, "Personal");

        // Mark some tasks completed
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertEquals(2, completedTask.id);

        // Filter by tag and priority range
        tasks = api.list(false, 1, 5, "Work", null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taggedTask = tasks.get(0);
        assertEquals(1, taggedTask.id);

        tasks = api.list(false, 1, 1, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView highPriorityTask = tasks.get(0);
        assertEquals(3, highPriorityTask.id);

        // Filter by due bounds (inclusive)
        tasks = api.list(false, null, null, null, "2023-12-25", "2023-12-25", null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, "2023-12-26", "2023-12-26", null);
        assertEquals(0, tasks.size());

        tasks = api.list(false, null, null, null, "2023-12-26", "2023-12-25", null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);

        // Sort tasks (default comparator: dueDate ascending (nulls last), priority descending, id ascending)
        assertEquals(3, tasks.size());

        assertEquals(3, tasks.get(0).id); // null dueDate last
        assertEquals(1, tasks.get(1).priority); // highest priority first
        assertEquals(2, tasks.get(2).priority); // next priority

        assertEquals(1, tasks.get(1).id); // same dueDate and priority, sort by id
        assertEquals(2, tasks.get(2).id);
    }

    @Test
    public void testValidationFailureScenarios() {
        // Reset repository
        api.reset();

        // Title cannot be null
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            api.create(null, 1, null, "Tag")
        );
        assertEquals("Title cannot be null", exception.getMessage());

        // Title cannot be blank
        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("    ", 1, null, "Tag")
        );
        assertEquals("Title cannot be blank after trimming", exception.getMessage());

        // Priority must be between 1 and 5
        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task G", 0, null, "Tag")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task G", 6, null, "Tag")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Task G", 1, "2023-13-13", "Tag")
        );
        assertEquals("Invalid due date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testDeterministicSummaries() {
        // Reset repository
        api.reset();

        // Create tasks
        api.create("Task H", 1, "2023-12-25", "Work");
        api.create("Task I", 5, "2023-12-25", "Home");
        api.create("Task J", 1, null, "Personal");

        // Mark some tasks completed
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("3|Task H|1|2023-12-25|false|work" +
                     "\n2|Task I|5|2023-12-25|true|home" +
                     "\n1|Task J|1||false|personal", summary);
    }
}