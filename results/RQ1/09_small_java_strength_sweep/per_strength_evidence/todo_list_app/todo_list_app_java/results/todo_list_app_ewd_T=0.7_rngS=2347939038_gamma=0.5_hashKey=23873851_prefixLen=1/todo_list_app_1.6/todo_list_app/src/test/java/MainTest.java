import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-10", "Work", "Important");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Validate edited task
        Main.TaskView taskA = tasks.stream()
                                  .filter(task -> task.id == taskId1)
                                  .findFirst()
                                  .orElse(null);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-02-10", taskA.dueIso);
        assertEquals("important,work", taskA.tagsCsv);

        // Delete task
        api.delete(taskId1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate task deletion
        taskA = tasks.stream()
                     .filter(task -> task.id == taskId1)
                     .findFirst()
                     .orElse(null);
        assertNull(taskA);
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark task as completed
        api.setCompleted(taskId1, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Validate completed task
        Main.TaskView taskA = completedTasks.stream()
                                           .filter(task -> task.id == taskId1)
                                           .findFirst()
                                           .orElse(null);
        assertNotNull(taskA);
        assertTrue(taskA.completed);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        // Validate incomplete task
        Main.TaskView taskB = incompleteTasks.stream()
                                             .filter(task -> task.id == taskId2)
                                             .findFirst()
                                             .orElse(null);
        assertNotNull(taskB);
        assertFalse(taskB.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-10", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Important");
        api.create("Task D", 4, null, "Home", "Weekly");

        // List tasks filtered by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // List tasks filtered by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // List tasks filtered by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(2, dueDateTasks.size());

        // List all tasks sorted by default order
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());

        // Validate sorting: dueDate ascending (nulls last), priority descending, id ascending
        assertEquals(2, sortedTasks.get(0).id); // Null dueDate, highest priority
        assertEquals(4, sortedTasks.get(1).id); // Null dueDate, second highest priority
        assertEquals(1, sortedTasks.get(2).id); // Same dueDate, highest priority
        assertEquals(3, sortedTasks.get(3).id); // Same dueDate, second highest priority
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-10", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Important");
        api.create("Task D", 4, null, "Home", "Weekly");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "2|Task B|5|2024-02-10|false|home\n" +
            "4|Task D|4|null|false|home,weekly\n" +
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "3|Task C|2|2024-01-10|false|important,work";

        // Validate summary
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
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-1-10", "Work");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", exception.getMessage());

        // Valid tags
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent   ", "   important");
        Main.TaskView taskA = api.list(null, null, null, null, null, null, null).stream()
                                 .filter(task -> task.id == taskId)
                                 .findFirst()
                                 .orElse(null);
        assertNotNull(taskA);
        assertEquals("important,work,urgent", taskA.tagsCsv);
    }
}