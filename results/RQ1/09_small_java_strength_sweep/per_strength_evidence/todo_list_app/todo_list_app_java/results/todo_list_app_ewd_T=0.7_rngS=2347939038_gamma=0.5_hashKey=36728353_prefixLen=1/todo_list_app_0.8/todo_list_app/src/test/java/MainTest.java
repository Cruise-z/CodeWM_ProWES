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

        // Validate IDs are unique and immutable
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
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Work", "Personal");

        // Delete task
        api.delete(taskId2);
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.findById(taskId2);
        });
        assertEquals("Task with id 2 not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 4, "2024-01-15", "Home", "Personal");

        // Set completion status
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-12", "2024-01-14", null);
        assertEquals(1, dueTasks.size());
        assertEquals(1, dueTasks.get(0).id);

        // Default sorting
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
        assertEquals(2, allTasks.get(0).id); // Completed, due null
        assertEquals(1, allTasks.get(1).id); // Due 2024-01-10
        assertEquals(3, allTasks.get(2).id); // Due 2024-01-15
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 4, "2024-01-15", "Home", "Personal");

        // Set completion status
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);
        String expectedSummary = String.join("\n",
                "2|Task B|5||true|home",
                "1|Task A|3|2024-01-10|false|personal,work",
                "3|Task C|4|2024-01-15|false|home,personal"
        );
        assertEquals(expectedSummary, summary);
    }
}