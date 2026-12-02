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
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
        assertEquals("important,personal", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(id1, tasksAfterDelete.get(0).id);

        // Validate invalid creation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 6, "invalid-date", "Invalid Tag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format. Expected ISO format (yyyy-MM-dd)"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-03-20", "Shopping");
        api.create("Task D", 5, "2024-03-15", "Shopping", "Urgent");
        api.create("Task E", 1, null, "Travel");

        // Set completion state
        api.setCompleted(2, true);

        // List tasks with filters
        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "shopping", "2024-03-31", "2024-03-01", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task C", filteredTasks.get(0).title);

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task E", sortedTasks.get(0).title);
        assertEquals("Task C", sortedTasks.get(1).title);
        assertEquals("Task D", sortedTasks.get(2).title);
        assertFalse(sortedTasks.get(0).completed);
        assertFalse(sortedTasks.get(1).completed);
        assertTrue(sortedTasks.get(2).completed);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 2, "2024-04-10", "Health");
        api.create("Task G", 4, "2024-04-15", "Fitness");
        api.setCompleted(2, true);

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task F|2|2024-04-10|false|health\n2|Task G|4|2024-04-15|true|fitness";
        assertEquals(expectedSummary, summary);
    }
}