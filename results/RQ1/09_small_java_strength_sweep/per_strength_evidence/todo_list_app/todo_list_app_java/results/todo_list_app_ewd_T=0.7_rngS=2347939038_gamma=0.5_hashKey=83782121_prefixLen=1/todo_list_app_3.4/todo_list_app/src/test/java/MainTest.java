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
        api.setCompleted(id3, true);

        // Filter and list tasks by completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());

        Main.TaskView pendingTask = pendingTasks.get(0);
        assertEquals(2, pendingTask.id);
        assertEquals(false, pendingTask.completed);

        // Filter by tag and priority
        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "personal", null, null, null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView filteredTask = filteredTasks.get(0);
        assertEquals(2, filteredTask.id);
        assertEquals(1, filteredTask.priority);
        assertEquals("personal", filteredTask.tagsCsv);

        // Filter by due date range
        List<Main.TaskView> dateFilteredTasks = api.list(false, 1, 5, null, "2024-03-12", "2024-03-11", null);
        assertEquals(1, dateFilteredTasks.size());

        Main.TaskView dateFilteredTask = dateFilteredTasks.get(0);
        assertEquals(2, dateFilteredTask.id);

        // Filter by priority range
        List<Main.TaskView> priorityRangeTasks = api.list(false, 1, 3, null, null, null, null);
        assertEquals(1, priorityRangeTasks.size());

        Main.TaskView priorityRangeTask = priorityRangeTasks.get(0);
        assertEquals(2, priorityRangeTask.id);
    }

    @Test
    public void testValidationAndSummarize() {
        // Valid task creation
        int id1 = api.create("Task H", 3, "2024-03-25", "Work");

        // Invalid task creation
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> api.create(" ", 1, "2024-03-26"));
        assertEquals("Title cannot be null or blank", exceptionTitle.getMessage());

        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 0, "2024-03-26"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 6, "2024-03-26"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());

        Exception exceptionInvalidDate = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 1, "2024-13-26"));
        assertEquals("Invalid ISO date format", exceptionInvalidDate.getMessage());

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task H|3|2024-03-25|false|work", summary);
    }
}