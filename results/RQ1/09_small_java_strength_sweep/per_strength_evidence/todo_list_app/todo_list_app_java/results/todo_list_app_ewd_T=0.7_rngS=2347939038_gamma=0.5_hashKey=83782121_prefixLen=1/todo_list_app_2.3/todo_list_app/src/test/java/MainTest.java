import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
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
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.get(0);
        assertEquals(id1, task1.id);
        assertEquals("Task A", task1.title);
        assertFalse(task1.completed);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.get(1);
        assertEquals(id2, task2.id);
        assertEquals("Task B", task2.title);
        assertFalse(task2.completed);
        assertEquals(5, task2.priority);
        assertEquals("", task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create task
        int id = api.create("Initial Title", 2, "2024-02-15", "Initial Tag");

        // Edit task
        api.edit(id, "Updated Title", 1, "2024-03-20", "Updated Tag");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertFalse(updatedTask.completed);
        assertEquals(1, updatedTask.priority);
        assertEquals("2024-03-20", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int id = api.create("Task to Delete", 4, "2024-02-25", "ToDelete");

        // Delete task
        api.delete(id);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertion
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int id = api.create("Complete Me", 5, "2024-03-01", "Complete");

        // Mark as completed
        api.setCompleted(id, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertion
        assertEquals(1, tasks.size());

        Main.TaskView completedTask = tasks.get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testFiltering() {
        // Create tasks
        int id1 = api.create("Task Alpha", 1, "2024-03-10", "Alpha");
        int id2 = api.create("Task Beta", 5, "2024-03-15", "Beta");
        int id3 = api.create("Task Gamma", 3, "2024-03-20", "Gamma");

        // List tasks with filters
        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "beta", "2024-03-16", "2024-03-14", null);

        // Assertion
        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);
        assertEquals(id2, filteredTask.id);
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task X", 1, "2024-03-10", "XTag");
        api.create("Task Y", 5, "2024-03-10", "YTag");
        api.create("Task Z", 1, "2024-03-11", "ZTag");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertion
        assertEquals(3, tasks.size());

        assertEquals(1, tasks.get(0).id); // Lowest priority, earliest date
        assertEquals(3, tasks.get(1).id); // Same date, next lowest priority, next id
        assertEquals(2, tasks.get(2).id); // Highest priority, same date, highest id
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task One", 1, "2024-03-10", "OneTag");
        api.create("Task Two", 5, "2024-03-11", "TwoTag", "ThreeTag");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertion
        String expectedSummary = "1|Task One|1|2024-03-10|false|onetag\n" +
                               "2|Task Two|5|2024-03-11|false|threetag,twotag";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Invalid Priority", 0, "2024-03-12", "Tag")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Invalid Priority", 6, "2024-03-12", "Tag")
        );
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () ->
            api.create("Invalid Date", 1, "2024-13-12", "Tag")
        );
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Task not found
        exception = assertThrows(IllegalArgumentException.class, () ->
            api.edit(999, "Nonexistent Task", 1, "2024-03-12", "Tag")
        );
        assertEquals("Task not found", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () ->
            api.setCompleted(999, true)
        );
        assertEquals("Task not found", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () ->
            api.delete(999)
        );
        assertEquals("Task not found", exception.getMessage());
    }
}