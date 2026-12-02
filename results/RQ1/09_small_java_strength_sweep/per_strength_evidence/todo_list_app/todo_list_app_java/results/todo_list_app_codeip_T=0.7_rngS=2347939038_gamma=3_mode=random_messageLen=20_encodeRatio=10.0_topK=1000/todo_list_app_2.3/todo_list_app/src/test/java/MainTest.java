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
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate created tasks
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        Main.TaskView updatedTask1 = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask1.title);
        assertEquals(4, updatedTask1.priority);
        assertEquals("2024-02-10", updatedTask1.dueIso);
        assertEquals("important,work", updatedTask1.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).id);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-03-10");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format. Expected ISO format (yyyy-MM-dd)"));
    }

    @Test
    void testCompletionAndFiltersSorting() {
        // Create tasks for testing
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, "2024-01-11", "Personal");
        api.create("Task 3", 2, null, "Work", "Important");

        // Set completion status
        api.setCompleted(1, true);

        // List all tasks not completed, filtered by tag "Work"
        List<Main.TaskView> filteredTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 3", filteredTasks.get(0).title);

        // List all tasks with due date after "2024-01-10"
        filteredTasks = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task 2", filteredTasks.get(0).title);

        // List all tasks sorted by default comparator
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task 3", sortedTasks.get(0).title); // Null due date should come first
        assertEquals("Task 1", sortedTasks.get(1).title); // Higher priority
        assertEquals("Task 2", sortedTasks.get(2).title); // Lower priority
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks for testing
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, null, "Personal");

        // List all tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2024-01-10|false|urgent,work\n2|Task 2|5|null|false|personal", summary);
    }
}