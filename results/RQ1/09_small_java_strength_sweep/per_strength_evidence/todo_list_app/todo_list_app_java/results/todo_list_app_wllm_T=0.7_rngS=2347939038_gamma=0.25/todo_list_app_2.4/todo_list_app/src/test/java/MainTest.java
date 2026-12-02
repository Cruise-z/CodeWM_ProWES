import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-10", "Updated", "Workshop");
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-10", editedTask.dueIso);
        assertEquals("updated,workshop,work", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify deletion
        assertFalse(api.findById(id2).isPresent());
    }

    @Test
    void testCompletionToggle() {
        int id = api.create("Task C", 2, "2024-03-15", "Personal");
        assertFalse(api.findById(id).orElseThrow().isCompleted());

        // Set task as completed
        api.setCompleted(id, true);
        assertTrue(api.findById(id).orElseThrow().isCompleted());

        // Set task as incomplete
        api.setCompleted(id, false);
        assertFalse(api.findById(id).orElseThrow().isCompleted());
    }

    @Test
    void testFiltering() {
        api.create("Task D", 1, "2024-04-01", "Work");
        api.create("Task E", 4, "2024-04-02", "Home");
        api.create("Task F", 3, null, "Play");
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeMay2 = api.list(null, null, null, null, "2024-05-02", null, null);
        assertEquals(2, dueBeforeMay2.size());

        List<Main.TaskView> dueAfterApril1 = api.list(null, null, null, null, null, "2024-04-01", null);
        assertEquals(2, dueAfterApril1.size());

        // Complex filter
        List<Main.TaskView> filteredTasks = api.list(false, 1, 4, "home", "2024-04-02", "2024-04-02", null);
        assertEquals(1, filteredTasks.size());
    }

    @Test
    void testSorting() {
        api.create("Task G", 3, "2024-01-01", "Tag1");
        api.create("Task H", 2, "2024-01-02", "Tag1");
        api.create("Task I", 4, null, "Tag1");
        api.create("Task J", 4, "2024-01-02", "Tag1");

        // Default sort order: due asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());

        // Check sorting criteria
        assertEquals("Task G", sortedTasks.get(0).title); // earliest due date
        assertEquals("Task H", sortedTasks.get(1).title); // same due date, lower priority
        assertEquals("Task J", sortedTasks.get(2).title); // same due date, lower priority, lower id
        assertEquals("Task I", sortedTasks.get(3).title); // no due date (last)
    }

    @Test
    void testSummarization() {
        api.create("Task K", 3, "2024-06-01", "TagA");
        api.create("Task L", 1, "2024-06-02", "TagB", "TagC");
        api.setCompleted(2, true);

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task K|3|2024-06-01|false|taga\n2|Task L|1|2024-06-02|true|tagb,tagc";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-01"));
        assertEquals("Invalid priority", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Valid task creation
        api.create("Valid Task", 5, "2024-01-01", "Tag1");
    }

    private java.util.Optional<Main.Task> findById(int id) {
        return api.list(null, null, null, null, null, null, null).stream()
                .filter(taskView -> taskView.id == id)
                .map(taskView -> new Main.Task(taskView.id, taskView.title, taskView.completed,
                        taskView.priority, taskView.dueIso != null ? java.time.LocalDate.parse(taskView.dueIso) : null,
                        Arrays.stream(taskView.tagsCsv.split(","))
                                .map(String::trim)
                                .collect(java.util.stream.Collectors.toSet())))
                .findFirst();
    }
}