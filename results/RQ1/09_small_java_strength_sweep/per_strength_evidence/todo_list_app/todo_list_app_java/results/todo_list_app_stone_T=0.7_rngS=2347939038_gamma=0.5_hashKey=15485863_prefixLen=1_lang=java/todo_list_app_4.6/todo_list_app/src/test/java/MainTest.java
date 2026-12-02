import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        this.api = new Main.API(); // Get a new instance of the API
        api.reset(); // Reset the repository to start fresh
    }

    @Test
    public void testCRUDOperations() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task 1|3|2024-01-10|false|Work,urgent", createTaskSummaryString(tasks.get(0)));
        assertEquals("Task 2|5|null|false|home", createTaskSummaryString(tasks.get(1)));

        assertThrows(IllegalArgumentException.class, () -> api.delete(1234)); // Attempting to delete a non-existing task

        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 2|5|null|false|home", createTaskSummaryString(tasks.get(0)));
    }

    @Test
    public void testSetCompletion() {
        int taskId = api.create("Task 1", 3, "2024-01-10");
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1|3|2024-01-10|false", createTaskSummaryString(incompleteTasks.get(0)).split("\\|")[0] + "|" + 
                     createTaskSummaryString(incompleteTasks.get(0)).split("\\|")[1] + "|" +
                     createTaskSummaryString(incompleteTasks.get(0)).split("\\|")[2] + "|" +
                     createTaskSummaryString(incompleteTasks.get(0)).split("\\|")[4]);

        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 1|3|2024-01-10|true", createTaskSummaryString(completedTasks.get(0)).split("\\|")[0] + "|" + 
                     createTaskSummaryString(completedTasks.get(0)).split("\\|")[1] + "|" +
                     createTaskSummaryString(completedTasks.get(0)).split("\\|")[2] + "|" +
                     createTaskSummaryString(completedTasks.get(0)).split("\\|")[4]);

        List<Main.TaskView> noIncompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, noIncompleteTasks.size());
    }

    @Test
    public void testFilterByCriteria() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-11", "Home");

        List<Main.TaskView> filteredByDate = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(1, filteredByDate.size());
        assertEquals("Task 2|5|2024-01-11|false|home", createTaskSummaryString(filteredByDate.get(0)));

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals("Task 1|3|2024-01-10|false|work", createTaskSummaryString(filteredByTag.get(0)));

        List<Main.TaskView> filteredByPriority = api.list(false, 3, 3, null, null, null, null);
        assertEquals(1, filteredByPriority.size());
        assertEquals("Task 1|3|2024-01-10|false|work", createTaskSummaryString(filteredByPriority.get(0)));
    }

    @Test
    public void testSortingTasks() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task 2", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task 3", 3, "2024-01-11");

        List<Main.TaskView> defaultSorted = api.list(false, null, null, null, null, null, null);
        assertEquals(createTaskSummaryString(defaultSorted.get(0)), "Task 2|5|2024-01-11|false|home");
        assertEquals(createTaskSummaryString(defaultSorted.get(1)), "Task 1|3|2024-01-11|false|work");
        assertEquals(createTaskSummaryString(defaultSorted.get(2)), "Task 3|3|2024-01-11|false||");

        List<Main.TaskView> customSorted = api.list(false, null, null, null, null, null, "priority,id");
        assertEquals(createTaskSummaryString(customSorted.get(0)), "Task 2|5|2024-01-11|false|home");
        assertEquals(createTaskSummaryString(customSorted.get(1)), "Task 1|3|2024-01-11|false|work");
        assertEquals(createTaskSummaryString(customSorted.get(2)), "Task 3|3|2024-01-11|false||");
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task 1", 3, "2024-01-11", "Work", "Home");
        int taskId2 = api.create("Task 2", 5, "2024-01-11");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(createTaskSummaryString(tasks.get(0)), "Task 1|3|2024-01-11|false|Work,home");
        assertEquals(createTaskSummaryString(tasks.get(1)), "Task 2|5|2024-01-11|false||");
    }

    @Test
    public void testValidationErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11")); // Title cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2024-01-11")); // Priority out of range
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date")); // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "2024-01-11", "")); // Tag cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "2024-01-11", null, "")); // Tag cannot be blank
        assertThrows(IllegalArgumentException.class, () -> api.parseSortSpec("unknownField"));
    }

    private String createTaskSummaryString(Main.TaskView tv) {
        return String.format("%d|%s|%d|%s|%b|%s",
                tv.id, tv.title, tv.priority, tv.dueIso, tv.completed, tv.tagsCsv == null ? "" : tv.tagsCsv.toLowerCase().replace(' ', '-'));
    }
}