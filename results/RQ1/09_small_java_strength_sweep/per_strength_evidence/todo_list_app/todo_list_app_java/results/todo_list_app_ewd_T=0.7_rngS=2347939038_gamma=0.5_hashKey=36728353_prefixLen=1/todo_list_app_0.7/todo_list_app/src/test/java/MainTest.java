import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Assert deterministic id immutability
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 4, "invalid-date", "Home");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-12", "Work", "Personal");

        // Delete task
        api.delete(taskId2);

        // Attempt to edit non-existent task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(3, "Non-existent Task", 3, "2024-01-13", "Home");
        });
        assertEquals("Task with id 3 not found", exception.getMessage());

        // Attempt to delete non-existent task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(3);
        });
        assertEquals("Task with id 3 not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 4, "2024-01-11", "Work", "Personal");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTaggedTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTaggedTasks.size());

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        LocalDate dueBefore = LocalDate.parse("2024-01-11");
        LocalDate dueAfter = LocalDate.parse("2024-01-09");
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, dueBefore.toString(), dueAfter.toString(), null);
        assertEquals(2, dueBoundTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(2, sortedTasks.get(0).id); // Completed task first
        assertEquals(1, sortedTasks.get(1).id); // Due date ascending
        assertEquals(3, sortedTasks.get(2).id); // Due date ascending
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = api.create("Task C", 4, "2024-01-11", "Work", "Personal");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "2|Task B|5|2024-01-09|true|\n1|Task A|3|2024-01-10|false|work\n3|Task C|4|2024-01-11|false|personal,work";
        assertEquals(expectedSummary, summary);
    }
}