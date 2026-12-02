import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Initialize the Main entry point
        api = Main.API.class.getDeclaredConstructor().newInstance(); // Access the static nested API class
        api.reset(); // Reset the repository and ID generator before each test
    }

    @Test
    public void testCrudOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incrementing
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        api.edit(id1, "Updated Task A", 2, "2024-02-15", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details after edit
        Main.TaskView updatedTaskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTaskA);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(2, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("personal", updatedTaskA.tagsCsv);

        // Delete a task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify task B is deleted
        Main.TaskView deletedTaskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNull(deletedTaskB);
    }

    @Test
    public void testCompletionToggle() {
        // Create a task
        int id = api.create("Task C", 4, "2024-03-20", "School");

        // List tasks that are not completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        // Complete the task
        api.setCompleted(id, true);

        // List tasks that are completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Verify task details after completion
        Main.TaskView completedTask = completedTasks.get(0);
        assertEquals(id, completedTask.id);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks
        api.create("Task X", 2, "2024-04-30", "Project", "High");
        api.create("Task Y", 4, "2024-04-30", "Project", "Medium");
        api.create("Task Z", 4, "2024-04-30", "Project", "Low");
        api.create("Task W", 2, "2024-04-30", "Personal");
        api.create("Task V", 2, "2024-04-30", "Personal");
        api.create("Task U", 2, null, "Personal");

        // List tasks sorted by default comparator (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, "2024-04-30", "2024-04-30", null);
        assertEquals(6, defaultSortedTasks.size());

        // Verify default sorting order
        assertEquals("Project", defaultSortedTasks.get(0).tagsCsv); // Task Z (lowest priority)
        assertEquals("Project", defaultSortedTasks.get(1).tagsCsv); // Task Y (same priority but higher id)
        assertEquals("Project", defaultSortedTasks.get(2).tagsCsv); // Task X (same priority but higher id)
        assertEquals("Personal", defaultSortedTasks.get(3).tagsCsv); // Task U (no due date, comes last)
        assertEquals("Personal", defaultSortedTasks.get(4).tagsCsv); // Task V
        assertEquals("Personal", defaultSortedTasks.get(5).tagsCsv); // Task W

        // List tasks filtered by completed
        List<Main.TaskView> filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(6, filteredByCompleted.size());

        // Complete one task and verify filter
        api.setCompleted(defaultSortedTasks.get(0).id, true);
        filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(5, filteredByCompleted.size());

        // List tasks filtered by tag
        List<Main.TaskView> filteredByTag = api.list(null, null, null, "Project", null, null, null);
        assertEquals(5, filteredByTag.size());

        // List tasks filtered by priority range
        List<Main.TaskView> filteredByPriorityRange = api.list(null, 2, 4, null, null, null, null);
        assertEquals(5, filteredByPriorityRange.size());

        // List tasks filtered by due date bounds
        List<Main.TaskView> filteredByDueBounds = api.list(null, null, null, null, "2024-04-30", "2024-04-30", null);
        assertEquals(6, filteredByDueBounds.size());

        // List tasks sorted by a custom sort specification
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "priority,asc");
        assertEquals(6, customSortedTasks.size());

        // Verify custom sorting order
        assertEquals("Project", customSortedTasks.get(0).tagsCsv); // Task Z (lowest priority)
        assertEquals("Project", customSortedTasks.get(1).tagsCsv); // Task Y (same priority but higher id)
        assertEquals("Project", customSortedTasks.get(2).tagsCsv); // Task X (same priority but higher id)
        assertEquals("Personal", customSortedTasks.get(3).tagsCsv); // Task U (no due date, comes last)
        assertEquals("Personal", customSortedTasks.get(4).tagsCsv); // Task V
        assertEquals("Personal", customSortedTasks.get(5).tagsCsv); // Task W
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task P", 4, "2024-06-01", "Office Work", "Critical");
        api.create("Task Q", 2, "2024-06-02", "Office Work", "Normal");
        api.create("Task R", 2, "2024-06-02", "Personal", "Normal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task P|4|2024-06-01|false|critical,office work\n" +
                               "2|Task Q|2|2024-06-02|false|normal,office work\n" +
                               "3|Task R|2|2024-06-02|false|normal,personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-06-01", "Error");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-06-01", "Error");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-06-01", "Error");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Validate invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date", "Error");
        });
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd.", exception.getMessage());

        // Validate edit of non-existent task
        exception = assertThrows(java.util.NoSuchElementException.class, () -> {
            api.edit(999, "Non Existent Task", 3, "2024-06-01", "Error");
        });
        assertEquals("No value present", exception.getMessage());
    }
}