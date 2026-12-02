
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create Task
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A not found");
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");

        // Edit Task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A not found");
        assertEquals("Updated Task A", api.findById(id1).get().getTitle(), "Title of Task A not updated correctly");
        assertEquals(LocalDate.parse("2024-02-15"), api.findById(id1).get().getDueDate(), "Due date of Task A not updated correctly");
        assertTrue(api.findById(id1).get().getTags().contains("updated"));
        assertTrue(api.findById(id1).get().getTags().contains("normal"));

        // Delete Task
        api.delete(id2);
        assertNull(api.findById(id2).orElse(null), "Task B should be deleted");
    }

    @Test
    public void testCompletionToggle() {
        int id = api.create("Task C", 2, "2024-02-01", "Study");

        // Verify creation
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertFalse(api.findById(id).get().isCompleted(), "Task C completed initially");

        // Set to completed
        api.setCompleted(id, true);
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertTrue(api.findById(id).get().isCompleted(), "Task C not marked as completed");

        // Set to incomplete
        api.setCompleted(id, false);
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertFalse(api.findById(id).get().isCompleted(), "Task C not marked as incomplete");
    }

    @Test
    public void testFilteringAndSorting() {
        int id1 = api.create("Task A", 4, "2024-02-15", "Urgent", "Study");
        int id2 = api.create("Task B", 2, "2024-02-20", "Normal", "Study");
        int id3 = api.create("Task C", 4, null, "Urgent", "Travel");

        api.setCompleted(id3, true);

        // Verify creation and completed status
        assertNotNull(api.findById(id1).orElse(null), "Task A not found");
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");
        assertNotNull(api.findById(id3).orElse(null), "Task C not found");
        assertTrue(api.findById(id3).get().isCompleted(), "Task C completed initially");

        // Filter completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "There should be 1 completed task");

        // Filter by tag and completed status
        List<Main.TaskView> filteredTasks = api.list(null, null, null, "Study", null, null, null);
        assertEquals(2, filteredTasks.size(), "There should be 2 tasks with tag Study");

        // Filter by priority range
        List<Main.TaskView> priorityFilteredTasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(2, priorityFilteredTasks.size(), "There should be 2 tasks with priority in range 4");

        // Filter by due date bounds
        List<Main.TaskView> dateFilteredTasks = api.list(null, null, null, null, "2024-02-19", "2024-02-15", null);
        assertEquals(2, dateFilteredTasks.size(), "There should be 2 tasks within due date bounds");

        // Verify sort order: due asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertNotNull(sortedTasks.get(0).getTitle().equals("Task A"), "Sorting order incorrect");
        assertNotNull(sortedTasks.get(1).getTitle().equals("Task B"), "Sorting order incorrect");
        assertNotNull(sortedTasks.get(2).getTitle().equals("Task C"), "Sorting order incorrect");
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 4, "2024-02-15", "Urgent", "Study");
        int id2 = api.create("Task B", 2, "2024-02-20", "Normal", "Study");
        int id3 = api.create("Task C", 4, null, "Urgent", "Travel");

        api.setCompleted(id3, true);

        // Verify creation and completed status
        assertNotNull(api.findById(id1).orElse(null), "Task A not found");
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");
        assertNotNull(api.findById(id3).orElse(null), "Task C not found");
        assertTrue(api.findById(id3).get().isCompleted(), "Task C completed initially");

        // Generate summary
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary format and content
        assertNotNull(summary, "Summary string should not be null");
        assertEquals(
                "1|Task A|4|2024-02-15|false|study\n" +
                "2|Task B|2|2024-02-20|false|study\n" +
                "3|Task C|4||true|travel",
                summary, "Summary string does not match expected output"
        );
    }

    @Test
    public void testValidation() {
        // Invalid Title
        Exception exception = assertThrows(
                IllegalArgumentException.class, () -> api.create("", 4, "2024-02-15", "Urgent")
        );
        assertNotNull(exception.getMessage(), "Error message missing");
        assertTrue(exception.getMessage().contains("Title cannot be blank"), "Error message incorrect");

        // Invalid Due Date
        exception = assertThrows(
                IllegalArgumentException.class, () -> api.create("Task D", 4, "invalid-date")
        );
        assertNotNull(exception.getMessage(), "Error message missing");
        assertTrue(exception.getMessage().contains("Invalid date format"), "Error message incorrect");

        // Invalid Priority
        exception = assertThrows(
                IllegalArgumentException.class, () -> api.create("Task E", 6, "2024-02-15", "Urgent")
        );
        assertNotNull(exception.getMessage(), "Error message missing");
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"), "Error message incorrect");

        // Tag Normalization
        int id = api.create("Task F", 4, "2024-02-31", "Urgent", "Study   ", "Travel   ");
        assertNotNull(api.findById(id).orElse(null), "Task F not found");
        assertTrue(api.findById(id).get().getTags().contains("urgent"), "Urgent tag not found");
        assertTrue(api.findById(id).get().getTags().contains("study"), "Study tag not found");
        assertTrue(api.findById(id).get().getTags().contains("travel"), "Travel tag not found");
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}