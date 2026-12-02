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

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-11");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Attempt invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-12");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Attempt invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 4, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Important", "Personal");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("important,personal", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(taskId1, tasksAfterDelete.get(0).id);

        // Ensure id immutability
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId2, "Deleted Task", 1, null);
        });
        assertTrue(exception.getMessage().contains("Task not found"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 4, "2024-01-15", "Personal");
        api.create("Task D", 2, "2024-01-16", "Work", "Important");
        api.create("Task E", 1, null, "Shopping");

        // Toggle completion
        api.setCompleted(2, true);
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-16", "2024-01-16", null);
        assertEquals(1, dueTasks.size());

        // Default sort order
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // Null due date last
        assertEquals(2, sortedTasks.get(1).id); // Higher priority
        assertEquals(1, sortedTasks.get(2).id); // Lower id
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 3, "2024-01-20", "Travel");
        api.create("Task G", 5, "2024-01-21", "Fitness");
        api.create("Task H", 1, null, "Reading");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task F|3|2024-01-20|false|travel\n" +
                                 "2|Task G|5|2024-01-21|false|fitness\n" +
                                 "3|Task H|1|null|false|reading";
        assertEquals(expectedSummary, summary);
    }
}