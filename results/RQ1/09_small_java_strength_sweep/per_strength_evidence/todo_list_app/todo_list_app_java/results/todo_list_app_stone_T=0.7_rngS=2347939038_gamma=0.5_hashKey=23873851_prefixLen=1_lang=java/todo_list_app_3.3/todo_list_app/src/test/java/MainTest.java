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

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");
        Main.TaskView taskA = api.list(false, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElse(null);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-01-11", taskA.dueIso);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Attempt to find deleted task
        Exception exception = assertThrows(NoSuchElementException.class, () -> {
            api.findById(taskId2);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete me", 3, "2024-01-10", "Work");

        // Mark task as completed
        api.setCompleted(taskId, true);
        Main.TaskView task = api.findById(taskId);
        assertTrue(task.completed);

        // Mark task as not completed
        api.setCompleted(taskId, false);
        task = api.findById(taskId);
        assertFalse(task.completed);
    }

    @Test
    public void testFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Home");
        api.create("Completed Task", 4, "2024-01-10", "Work");
        api.setCompleted(api.create("Completed Task", 4, "2024-01-10", "Work"), true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(4, workTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(4, dueDateTasks.size());

        // Combined filters
        List<Main.TaskView> combinedTasks = api.list(false, 2, 3, "Work", null, null, null);
        assertEquals(2, combinedTasks.size());
    }

    @Test
    public void testSorters() {
        int taskId1 = api.create("Low Priority", 1, "2024-01-10", "Work");
        int taskId2 = api.create("High Priority", 5, "2024-01-01", "Home");
        int taskId3 = api.create("Medium Priority", 3, null, "Work");

        // List without custom sort
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        assertEquals(formatter.format(LocalDate.parse("2024-01-01")), tasks.get(0).dueIso);
        assertEquals(5, tasks.get(0).priority);
        assertEquals(2, tasks.get(0).id);
        assertNull(tasks.get(2).dueIso);
        assertEquals(1, tasks.get(2).priority);

        // Custom sort (if implemented in future)
        // List<Main.TaskView> customSortedTasks = api.list(false, null, null, null, null, null, "customSpec");
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Completed Task", 2, "2024-01-11", "Home");
        api.setCompleted(api.create("Completed Task", 2, "2024-01-11", "Home"), true);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task A|3|2024-01-10|false|home,urgent\n" +
                "2|Completed Task|2|2024-01-11|false|home", 
                summary
        );
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception titleException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", titleException.getMessage());

        // Invalid priority
        Exception lowPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Low Priority", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", lowPriorityException.getMessage());

        Exception highPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("High Priority", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", highPriorityException.getMessage());

        // Invalid date format
        Exception dateFormatException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 3, "10-01-2024", "Work");
        });
        assertEquals("Date must be in format yyyy-MM-dd", dateFormatException.getMessage());

        // Valid cases
        assertDoesNotThrow(() -> {
            api.create("Valid Task", 3, "2024-01-10", "Work");
            api.create("Another Valid Task", 5, null, "Home");
            api.create("No Tags Task", 2, "2024-01-11");
        });
    }
}