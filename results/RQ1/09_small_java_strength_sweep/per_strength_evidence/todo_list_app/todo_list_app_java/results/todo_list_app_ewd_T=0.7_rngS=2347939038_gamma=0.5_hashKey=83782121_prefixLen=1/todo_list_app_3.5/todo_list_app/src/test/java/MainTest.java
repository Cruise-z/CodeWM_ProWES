import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main mainInstance = new Main();
        Main.Repository repository = new Main.InMemoryRepository(new Main.IdGenerator());
        Main.Validator validator = new Main.Validator();
        Main.Filters filters = new Main.Filters();
        Main.Sorters sorters = new Main.Sorters();
        api = new Main.API(repository, validator, filters, sorters);

        // Reset state before each test
        api.reset();
    }

    @Test
    public void testCreateAndList() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        Main.TaskView taskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElseThrow();

        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertEquals("", taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditAndDelete() {
        // Create tasks
        int id1 = api.create("Task C", 4, "2024-02-15", "Grocery");
        int id2 = api.create("Task D", 1, "2024-02-14", "Shopping", "Personal");

        // Edit task
        api.edit(id1, "Updated Task C", 5, "2024-02-20", "Shopping", "Important");

        // Delete task
        api.delete(id2);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(false, updatedTask.completed);
        assertEquals(5, updatedTask.priority);
        assertEquals("2024-02-20", updatedTask.dueIso);
        assertEquals("grocery,important,shopping", updatedTask.tagsCsv);
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int id1 = api.create("Task E", 2, "2024-03-10", "Project X", "Critical");
        int id2 = api.create("Task F", 1, null, "Personal");
        int id3 = api.create("Task G", 5, "2024-03-11", "Project Y");

        // Mark some tasks as completed
        api.setCompleted(id1, true);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        Main.TaskView completedTask = completedTasks.get(0);

        assertEquals(1, completedTask.id);
        assertEquals(true, completedTask.completed);

        // Filter by tag and priority range
        List<Main.TaskView> filteredTasks = api.list(null, 1, 5, "personal", null, null, null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);

        assertEquals(2, filteredTask.id);
        assertEquals(false, filteredTask.completed);
        assertEquals(1, filteredTask.priority);
        assertEquals("", filteredTask.dueIso);
        assertEquals("personal", filteredTask.tagsCsv);

        // Filter by due bounds
        List<Main.TaskView> boundedTasks = api.list(null, null, null, null, "2024-03-11", "2024-03-11", null);
        assertEquals(1, boundedTasks.size());

        Main.TaskView boundedTask = boundedTasks.get(0);

        assertEquals(3, boundedTask.id);
        assertEquals(false, boundedTask.completed);
        assertEquals(5, boundedTask.priority);
        assertEquals("2024-03-11", boundedTask.dueIso);
        assertEquals("projecty", boundedTask.tagsCsv);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task H", 3, "2024-03-20", "Workshop");
        api.create("Task I", 5, null, "Travel");
        api.create("Task J", 1, "2024-03-19", "Vacation", "Fun");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        String expectedSummary = "3|Task H|3|2024-03-20|false|workshop\n" +
                               "2|Task I|5||false|travel\n" +
                               "1|Task J|1|2024-03-19|false|fun,vacation";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception;

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 0, "2024-03-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 6, "2024-03-25"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("    ", 3, "2024-03-25"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Null title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-03-25"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 3, "25-12-2023"));
        assertEquals("Invalid ISO date format", exception.getMessage());
    }
}