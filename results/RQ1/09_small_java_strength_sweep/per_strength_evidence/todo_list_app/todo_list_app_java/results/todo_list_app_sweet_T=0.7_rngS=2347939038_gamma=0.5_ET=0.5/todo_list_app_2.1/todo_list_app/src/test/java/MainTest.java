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
            api.create("", 6, "invalid-date", "InvalidTag ");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                 exception.getMessage().contains("Priority must be between 1 and 5") ||
                 exception.getMessage().contains("Invalid date format. Expected yyyy-MM-dd"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-02-15", "Home");
        int id3 = api.create("Task C", 2, "2024-01-15", "Personal", "Urgent");

        // Set completion
        api.setCompleted(id2, true);

        // Validate completion toggle
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id2)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Completed task not found"));
        assertTrue(completedTask.completed);

        // Validate filtering by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // Validate filtering by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).id);

        // Validate filtering by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Validate filtering by due bounds
        List<Main.TaskView> dueBeforeFebTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(2, dueBeforeFebTasks.size());

        // Validate default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id1, sortedTasks.get(0).id); // Due on 2024-01-10
        assertEquals(id3, sortedTasks.get(1).id); // Due on 2024-01-15
        assertEquals(id2, sortedTasks.get(2).id); // Due on 2024-02-15
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-02-15", "Home");
        api.create("Task C", 2, "2024-01-15", "Personal", "Urgent");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Validate deterministic summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                               "3|Task C|2|2024-01-15|false|personal,urgent\n" +
                               "2|Task B|5|2024-02-15|false|home";
        assertEquals(expectedSummary, summary);
    }
}