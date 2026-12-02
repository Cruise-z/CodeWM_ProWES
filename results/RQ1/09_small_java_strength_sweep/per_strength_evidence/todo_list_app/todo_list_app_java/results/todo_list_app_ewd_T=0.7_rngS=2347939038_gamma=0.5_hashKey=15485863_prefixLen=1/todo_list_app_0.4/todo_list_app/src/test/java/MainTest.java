import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperationsWithValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-12", "Work", "Important");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-01-12", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(taskId1, tasksAfterDelete.get(0).id);
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-15", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-12", "Work", "Personal");

        // Set completion state
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId3, false);

        // Filter and sort tasks
        List<Main.TaskView> filteredTasks = api.list(false, 1, 4, "work", "2024-01-15", "2024-01-01", null);

        // Validate filtering and sorting
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId3, filteredTasks.get(0).id);
        assertEquals("2024-01-12", filteredTasks.get(0).dueIso);
        assertEquals(false, filteredTasks.get(0).completed);
        assertEquals("personal,work", filteredTasks.get(0).tagsCsv);

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(taskId1, sortedTasks.get(0).id); // Completed, due date first
        assertEquals(taskId3, sortedTasks.get(1).id); // Not completed, due date second
        assertEquals(taskId2, sortedTasks.get(2).id); // Not completed, due date third
    }

    @Test
    public void testDeterministicSummarization() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-12", "Work", "Personal");

        // Set completion state
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId3, false);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Validate summary
        assertEquals(
                "1|Task A|3|2024-01-10|true|urgent,work\n" +
                "3|Task C|2|2024-01-12|false|personal,work\n" +
                "2|Task B|5||false|home",
                summary
        );
    }
}