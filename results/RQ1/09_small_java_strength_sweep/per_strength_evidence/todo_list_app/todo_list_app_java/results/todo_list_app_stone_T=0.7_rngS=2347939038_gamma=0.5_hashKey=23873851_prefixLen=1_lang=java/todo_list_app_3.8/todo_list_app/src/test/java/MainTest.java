import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset repository and id generator
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");
        api.edit(taskId2, null, 3, null, "Home", "Updated");

        // Validate edit
        tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-01-11", taskA.dueIso);
        assertEquals(2, taskA.tagsCsv.split(",").length);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));
        assertEquals(3, taskB.priority);
        assertTrue(taskB.tagsCsv.contains("updated"));

        // Delete tasks
        api.delete(taskId1);
        api.delete(taskId2);

        // Validate deletion
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete me", 3, "2024-01-10");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Validate completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Mark task as not completed
        api.setCompleted(taskId, false);

        // Validate completion toggle
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFiltersAndSorting() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 1, "2024-01-11", "Home");
        int taskId3 = api.create("Medium Priority", 3, "2024-01-10", "Work");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by due date range
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueDateTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(taskId1, sortedTasks.get(2).id); // High priority, same due date, lower id
        assertEquals(taskId3, sortedTasks.get(1).id); // Medium priority, same due date, lower id
        assertEquals(taskId2, sortedTasks.get(0).id); // Lower priority, different due date
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Low Priority", 1, "2024-01-11", "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|High Priority|5|2024-01-10|false|work,urgent\n" +
                                              "%d|Low Priority|1|2024-01-11|true|home", taskId1, taskId2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception lowPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", lowPriorityException.getMessage());

        Exception highPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", highPriorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "Invalid Date Format", "Work");
        });
        assertEquals("Due date must be in ISO format yyyy-MM-dd", dateException.getMessage());

        // Valid create
        int taskId = api.create("Valid Title", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}