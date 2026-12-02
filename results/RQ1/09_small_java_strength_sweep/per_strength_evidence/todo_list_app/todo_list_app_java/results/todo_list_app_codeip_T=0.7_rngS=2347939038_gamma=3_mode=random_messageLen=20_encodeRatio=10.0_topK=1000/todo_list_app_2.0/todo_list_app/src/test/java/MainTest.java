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
        assertTrue(exception.getMessage().contains("Invalid date format. Expected ISO yyyy-MM-dd"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-11", "Work", "Important");

        // Set completion status
        api.setCompleted(1, true);

        // List all incomplete tasks with due date before 2024-01-12, priority 1-5, tag "Work"
        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2024-01-12", null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task C", filteredTasks.get(0).title);
        assertEquals("2024-01-11", filteredTasks.get(0).dueIso);

        // List all tasks sorted by due date, priority, and id
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task B", sortedTasks.get(0).title); // Null due date comes first
        assertEquals("Task A", sortedTasks.get(1).title); // Higher priority comes first
        assertEquals("Task C", sortedTasks.get(2).title); // Lower id comes first
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-11", "Work", "Important");

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);
        assertEquals("2|Task B|5|null|false|home" +
                     "\n1|Task A|3|2024-01-10|false|important,work" +
                     "\n3|Task C|1|2024-01-11|false|important,work", summary);
    }
}