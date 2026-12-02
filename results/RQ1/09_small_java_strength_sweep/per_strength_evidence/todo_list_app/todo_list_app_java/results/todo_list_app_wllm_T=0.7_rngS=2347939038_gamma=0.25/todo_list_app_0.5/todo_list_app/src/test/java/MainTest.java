import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateEditDeleteTask() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Important");
        Main.TaskView updatedTask = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-01-15", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(taskId2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionToggleAndFiltering() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion state
        Main.API.setCompleted(taskId1, true);
        Main.API.setCompleted(taskId2, false);

        // Filter by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task B", pendingTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Task A", priorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-15", "2024-01-09", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task A", dueTasks.get(0).title);
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task C", 2, "2024-01-15", "Personal");
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task D", 2, "2024-01-15", "Personal");

        // List tasks and verify sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task A", sortedTasks.get(0).title); // due: 2024-01-10, priority: 3
        assertEquals("Task C", sortedTasks.get(1).title); // due: 2024-01-15, priority: 2
        assertEquals("Task D", sortedTasks.get(2).title); // due: 2024-01-15, priority: 2
        assertEquals("Task B", sortedTasks.get(3).title); // due: null, priority: 5
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.setCompleted(1, true);

        // List tasks and summarize
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|done|urgent,work\n2|Task B|5||pending|home", summary);
    }

    @Test
    public void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Test valid task creation
        int taskId = Main.API.create("Valid Task", 3, "2024-01-10", "Valid Tag");
        assertNotNull(taskId);
    }
}