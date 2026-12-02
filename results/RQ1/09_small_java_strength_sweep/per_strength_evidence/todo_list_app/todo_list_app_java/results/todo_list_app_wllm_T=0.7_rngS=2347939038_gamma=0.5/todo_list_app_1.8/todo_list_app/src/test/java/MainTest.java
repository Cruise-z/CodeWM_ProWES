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
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // Verify edit
        Main.TaskView updatedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("important", updatedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);

        // Verify deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDeletion.size());
        assertEquals(id1, tasksAfterDeletion.get(0).id);
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-01-20", "Personal");
        int id2 = api.create("Task D", 4, "2024-02-01", "Work");
        int id3 = api.create("Task E", 1, "2024-02-15", "Personal");

        // Set completion state
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // Verify completion toggle
        assertTrue(api.list(true, null, null, null, null, null, null).stream()
                   .anyMatch(task -> task.id == id1));
        assertFalse(api.list(true, null, null, null, null, null, null).stream()
                    .anyMatch(task -> task.id == id2));

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id2, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(id1, lowPriorityTasks.get(0).id);

        // Filter by due date bounds
        List<Main.TaskView> dueInFebruary = api.list(null, null, null, null, "2024-02-28", "2024-02-01", null);
        assertEquals(2, dueInFebruary.size());
        assertTrue(dueInFebruary.stream().anyMatch(task -> task.id == id2));
        assertTrue(dueInFebruary.stream().anyMatch(task -> task.id == id3));
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task F", 2, "2024-01-30", "Health");
        api.create("Task G", 4, "2024-02-02", "Fitness");
        api.create("Task H", 4, "2024-02-02", "Study");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        // Verify default sorting: due asc (nulls last), then priority desc, then id asc
        assertEquals("2024-01-30", sortedTasks.get(0).dueIso);
        assertEquals("2024-02-02", sortedTasks.get(1).dueIso);
        assertEquals("2024-02-02", sortedTasks.get(2).dueIso);
        assertEquals(4, sortedTasks.get(1).priority);
        assertEquals(4, sortedTasks.get(2).priority);
        assertTrue(sortedTasks.get(1).id < sortedTasks.get(2).id);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task I", 3, "2024-03-01", "Travel");
        api.create("Task J", 2, "2024-03-02", "Shopping");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task I|3|2024-03-01|false|travel\n2|Task J|2|2024-03-02|false|shopping";

        // Verify summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Validate date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", dateException.getMessage());
    }
}