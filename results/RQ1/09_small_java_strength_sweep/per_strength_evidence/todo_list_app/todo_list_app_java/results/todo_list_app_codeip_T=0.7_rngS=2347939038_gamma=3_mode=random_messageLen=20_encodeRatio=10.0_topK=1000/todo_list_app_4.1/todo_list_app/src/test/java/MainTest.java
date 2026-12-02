import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    // Initialize the application before each test
    @BeforeEach
    public void setUp() {
        Main.API.reset();
        Main.main(new String[0]);
    }

    // Test basic runtime entry behavior
    @Test
    public void testRuntimeEntryPoint() {
        // Since the main method is just a no-op, we're checking that no exception is thrown and setup works.
        Main.main(new String[0]);
    }

    // CRUD and validation tests
    @Test
    public void testCrudAndValidation() {
        // Create tasks with valid data
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1, "Task ID should start at 1 and be sequential.");

        // Attempt to create with invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, "2024-01-11", "Invalid");
        }, "Should throw IllegalArgumentException for invalid priority.");

        // Attempt to create with invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 2, "notADate");
        }, "Should throw IllegalArgumentException for invalid due date.");

        // Attempt to create with invalid tags (null tag)
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Tags Task", 2, null, null);
        }, "Should throw IllegalArgumentException for null tag.");

        // Edit task to change some fields
        Main.API.edit(taskId1, "Updated Task A Title", 5, "2024-05-10", "Workshop", "Important");
        Main.TaskView updatedTask = getTaskById(taskId1);
        assertEquals("Updated Task A Title", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2024-05-10", updatedTask.dueIso);
        assertEquals("important,workshop", updatedTask.tagsCsv);

        // Delete task and verify it's no longer present
        Main.API.delete(taskId1);
        assertTrue(findTasks().isEmpty(), "Task should have been deleted.");
    }

    // Completion state and filtering/sorting tests
    @Test
    public void testCompletionFilteringSorting() {
        // Create sample tasks for testing
        Main.API.create("Task X", 1, "2024-12-12", "Fun");
        Main.API.create("Task Y", 5, "2024-11-11", "Workshop");
        Main.API.setCompleted(1, true);

        // List all incomplete tasks with no filtering
        List<Main.TaskView> incompleteTasks = findTasks(null, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task Y", incompleteTasks.get(0).title);
        assertEquals(false, incompleteTasks.get(0).completed);

        // List all completed tasks with no filtering
        List<Main.TaskView> completedTasks = findTasks(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task X", completedTasks.get(0).title);
        assertEquals(true, completedTasks.get(0).completed);

        // List all high priority tasks with no filtering
        List<Main.TaskView> highPriorityTasks = findTasks(null, null, 4, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task Y", highPriorityTasks.get(0).title);
        assertEquals(false, highPriorityTasks.get(0).completed);

        // List all workshop tagged tasks with no filtering
        List<Main.TaskView> workshopTasks = findTasks(null, null, null, "Workshop", null, null, null);
        assertEquals(1, workshopTasks.size());
        assertEquals("Task Y", workshopTasks.get(0).title);
        assertEquals(false, workshopTasks.get(0).completed);

        // List all tasks with due between two dates
        List<Main.TaskView> dueTasksBetween = findTasks(null, null, null, null, "2024-12-12", "2024-11-11", null);
        assertEquals(1, dueTasksBetween.size());
        assertEquals("Task Y", dueTasksBetween.get(0).title);
        assertEquals(false, dueTasksBetween.get(0).completed);

        // List all tasks sorted by default comparator
        Main.TaskView firstTask = findTasks().get(0);
        assertEquals("Task X", firstTask.title);
        assertEquals(true, firstTask.completed);
    }

    // Deterministic summarizer tests
    @Test
    public void testDeterministicSummarize() {
        // Create sample tasks for testing
        Main.API.create("SumTask1", 1, "2024-12-12");
        Main.API.create("SumTask2", 5, "2024-11-11", "Workshop");

        // List all tasks and summarize them
        List<Main.TaskView> allTasks = findTasks();
        assertEquals(2, allTasks.size());
        String summary = Main.API.summarize(allTasks);
        assertEquals("1|SumTask1|1|2024-12-12|false|", summary.split("\n")[0]);
        assertEquals("2|SumTask2|5|2024-11-11|false|workshop", summary.split("\n")[1]);
    }

    // Helper function to retrieve all task views matching given criteria
    private List<Main.TaskView> findTasks(Boolean completed, Integer minPriority, Integer maxPriority,
                                           String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
        return Main.API.list(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso, sortSpec);
    }

    // Helper function to retrieve task view by id
    private Main.TaskView getTaskById(int id) {
        return Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Task with given id does not exist"));
    }
}