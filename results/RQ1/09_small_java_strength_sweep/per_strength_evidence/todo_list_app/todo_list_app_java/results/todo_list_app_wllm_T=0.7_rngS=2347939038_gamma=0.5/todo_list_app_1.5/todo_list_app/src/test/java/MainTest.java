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
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertNotEquals(taskId1, taskId2);

        // Edit a task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Delete a task
        api.delete(taskId2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals("Updated Task A", tasksAfterDelete.get(0).getTitle());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, null);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null);
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Validate tag normalization
        taskId2 = api.create("Another Task", 2, "2024-03-01", "   Work   ", "HoMe", "  work  ");
        Main.TaskView taskWithNormalizedTags = api.list(null, null, null, "work", null, null, null).get(0);
        assertEquals("home,work", taskWithNormalizedTags.getTagsCsv());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 1, "2024-01-15", "Shopping");
        api.create("Task D", 2, "2024-01-16", "Shopping", "Urgent");
        api.create("Task E", 3, null, "Work");
        api.create("Task F", 4, "2024-01-14", "Work", "Important");

        // Complete a task
        api.setCompleted(4, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(2, shoppingTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To3Tasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priority2To3Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(4, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(4, dueAfterTasks.size());

        // Default sort order: dueDate asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(4, sortedTasks.get(0).getId()); // Task F, due 2024-01-14, priority 4
        assertEquals(1, sortedTasks.get(1).getId()); // Task C, due 2024-01-15, priority 1
        assertEquals(2, sortedTasks.get(2).getId()); // Task D, due 2024-01-16, priority 2
        assertEquals(3, sortedTasks.get(3).getId()); // Task E, due null, priority 3
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task G", 1, "2024-02-01", "School");
        api.create("Task H", 2, null, "School", "Study");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("3|Task G|1|2024-02-01|false|school\n4|Task H|2|null|false|school,study", summary);
    }
}