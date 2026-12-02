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
        assertEquals(id1, 1);
        assertEquals(id2, 2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // Verify edit
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(editedTask.getId(), 1);
        assertEquals(editedTask.getTitle(), "Updated Task A");
        assertEquals(editedTask.getPriority(), 4);
        assertEquals(editedTask.getDueIso(), "2024-02-15");
        assertTrue(editedTask.getTagsCsv().contains("important"));
        assertTrue(editedTask.getTagsCsv().contains("work"));

        // Delete task
        api.delete(id2);

        // Verify deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(tasksAfterDeletion.size(), 1);

        // Attempt to edit deleted task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.edit(id2, "Deleted Task", 2, "2024-02-15"));
        assertEquals(exception.getMessage(), "Task not found");
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-02-20");
        int id2 = api.create("Task D", 4, "2024-02-21");

        // Set completion
        api.setCompleted(id1, true);

        // Verify completion
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.isCompleted());

        // Verify incomplete task not listed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(incompleteTasks.size(), 1);
        assertFalse(incompleteTasks.get(0).isCompleted());
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Task E", 1, "2024-02-25", "School");
        api.create("Task F", 4, "2024-02-24", "School", "Project");
        api.create("Task G", 2, "2024-02-24", "Home");
        api.create("Task H", 3, null, "School");

        // Filter by tag
        List<Main.TaskView> schoolTasks = api.list(null, null, null, "school", null, null, null);
        assertEquals(schoolTasks.size(), 3);

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(incompleteTasks.size(), 4);

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(priority2To4Tasks.size(), 2);

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-24", null);
        assertEquals(dueBeforeTasks.size(), 2);

        // Default sort order
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(defaultSortedTasks.get(0).getTitle(), "Task G");
        assertEquals(defaultSortedTasks.get(1).getTitle(), "Task F");
        assertEquals(defaultSortedTasks.get(2).getTitle(), "Task E");
        assertEquals(defaultSortedTasks.get(3).getTitle(), "Task H");

        // Custom sort order
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "title,-priority,id");
        assertEquals(customSortedTasks.get(0).getTitle(), "Task E");
        assertEquals(customSortedTasks.get(0).getPriority(), 1);
        assertEquals(customSortedTasks.get(0).getId(), 4);

        assertEquals(customSortedTasks.get(1).getTitle(), "Task F");
        assertEquals(customSortedTasks.get(1).getPriority(), 4);
        assertEquals(customSortedTasks.get(1).getId(), 2);

        assertEquals(customSortedTasks.get(2).getTitle(), "Task G");
        assertEquals(customSortedTasks.get(2).getPriority(), 2);
        assertEquals(customSortedTasks.get(2).getId(), 3);

        assertEquals(customSortedTasks.get(3).getTitle(), "Task H");
        assertEquals(customSortedTasks.get(3).getPriority(), 3);
        assertEquals(customSortedTasks.get(3).getId(), 5);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task I", 2, "2024-02-28", "Health");
        api.create("Task J", 4, null, "Fitness");
        api.create("Task K", 1, "2024-02-28", "Health", "Weekly");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "3|Task I|2|2024-02-28|false|health\n" +
            "5|Task J|4|null|false|fitness\n" +
            "6|Task K|1|2024-02-28|false|fitness,health,weekly";
        assertEquals(summary, expectedSummary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-28"));
        assertEquals(exception.getMessage(), "Title cannot be null or empty");

        // Validate priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-28"));
        assertEquals(priorityException.getMessage(), "Priority must be between 1 and 5");

        // Validate date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 2, "invalid-date"));
        assertEquals(dateException.getMessage(), "Invalid date format: invalid-date");

        // Validate tag normalization
        int id = api.create("Normalize Tags Task", 3, "2024-02-28", "  Health", "  health", "FITNESS");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(task.getTagsCsv(), "fitness,health");
    }
}