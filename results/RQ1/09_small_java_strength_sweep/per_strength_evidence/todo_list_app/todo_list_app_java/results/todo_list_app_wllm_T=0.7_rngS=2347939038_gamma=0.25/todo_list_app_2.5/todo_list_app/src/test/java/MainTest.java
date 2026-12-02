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
        // Create task
        int id = api.create("Complete Me", 2, "2024-03-15", "Pending");

        // Set task as completed
        api.setCompleted(id, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Set task as not completed
        api.setCompleted(id, false);
        Main.TaskView notCompletedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertFalse(notCompletedTask.completed);
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-02-15", "Work");
        api.create("Task D", 1, null, "Personal");

        // Filter by completed
        List<Main.TaskView> filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(4, filteredByCompleted.size());

        // Filter by tag
        List<Main.TaskView> filteredByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, filteredByTag.size());

        // Filter by priority range
        List<Main.TaskView> filteredByPriorityRange = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, filteredByPriorityRange.size());

        // Filter by due bounds
        List<Main.TaskView> filteredByDueBounds = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(2, filteredByDueBounds.size());

        // Default sort order (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-02-15", sortedTasks.get(1).dueIso);
        assertEquals("2024-02-15", sortedTasks.get(2).dueIso);
        assertNull(sortedTasks.get(3).dueIso);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-02-15", "Work");
        api.create("Task D", 1, null, "Personal");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|4|2024-02-15|false|home\n" +
                               "3|Task C|4|2024-02-15|false|work\n" +
                               "4|Task D|1||false|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-01"));
        assertEquals("Invalid priority", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());
    }
}