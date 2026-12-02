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
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        // Edit a task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");

        // Validate edit
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete a task
        api.delete(taskId2);

        // Validate deletion
        taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Mark a task as completed
        api.setCompleted(taskId1, true);

        // Validate completion
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);
        assertEquals(taskId1, completedTask.id);

        // Mark a task as not completed
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId2, false);

        // Validate not completed
        Main.TaskView notCompletedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertFalse(notCompletedTask.completed);
        assertEquals(taskId2, notCompletedTask.id);
    }

    @Test
    public void testFiltersAndSorters() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Important");
        api.create("Task D", 1, null, "Home", "Routine");
        api.create("Task E", 4, "2024-01-10", "Work", "Urgent");

        // Filter by completed
        api.setCompleted(2, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(4, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(2, dueBoundTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(4, sortedTasks.get(0).priority); // Highest priority
        assertEquals(2, sortedTasks.get(1).priority);
        assertEquals(3, sortedTasks.get(2).priority);
        assertNull(sortedTasks.get(3).dueIso); // Null dueDate last
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, "2024-01-10", "Work", "Important");

        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(taskViews);

        // Validate summary
        String expectedSummary = 
                "1|Task A|3|2024-01-10|false|urgent,work\n" +
                "2|Task B|5|2024-01-11|false|home\n" +
                "3|Task C|2|2024-01-10|false|important,work";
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
        Exception priorityExceptionLow = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionLow.getMessage());

        Exception priorityExceptionHigh = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task B", 6, "2024-01-11", "Home");
        });
        assertEquals("Priority must be between 1 and 5", priorityExceptionHigh.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 2, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", dateException.getMessage());

        // Validations during edit
        Exception editTitleException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            api.edit(taskId, "", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", editTitleException.getMessage());

        Exception editPriorityException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            api.edit(taskId, "Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", editPriorityException.getMessage());

        Exception editDateException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            api.edit(taskId, "Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", editDateException.getMessage());

        // Validations during update
        Exception updateTitleException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            Task task = new Task(taskId, "", false, 3, LocalDate.now(), new TreeSet<>());
            new InMemoryRepository().update(task);
        });
        assertEquals("Title cannot be null or blank", updateTitleException.getMessage());

        Exception updatePriorityException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            Task task = new Task(taskId, "Task A", false, 6, LocalDate.now(), new TreeSet<>());
            new InMemoryRepository().update(task);
        });
        assertEquals("Priority must be between 1 and 5", updatePriorityException.getMessage());

        Exception updateDateException = assertThrows(IllegalArgumentException.class, () -> {
            int taskId = api.create("Task A", 3, "2024-01-10", "Work");
            Task task = new Task(taskId, "Task A", false, 3, LocalDate.parse("invalid-date"), new TreeSet<>());
            new InMemoryRepository().update(task);
        });
        assertEquals("Text 'invalid-date' could not be parsed at index 0", updateDateException.getMessage());

        // Non-existent task
        Exception nonExistentTaskException = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(99, "Non-existent Task", 3, "2024-01-10", "Work");
        });
        assertEquals("Task not found", nonExistentTaskException.getMessage());

        Exception nonExistentUpdateTaskException = assertThrows(IllegalArgumentException.class, () -> {
            Task task = new Task(99, "Non-existent Task", false, 3, LocalDate.now(), new TreeSet<>());
            new InMemoryRepository().update(task);
        });
        assertEquals("Task not found", nonExistentUpdateTaskException.getMessage());

        Exception nonExistentDeleteTaskException = assertThrows(IllegalArgumentException.class, () -> {
            new InMemoryRepository().delete(99);
        });
        assertEquals("Task not found", nonExistentDeleteTaskException.getMessage());

        Exception nonExistentFindByIdTaskException = assertThrows(IllegalArgumentException.class, () -> {
            new InMemoryRepository().findById(99).orElseThrow(() -> new IllegalArgumentException("Task not found"));
        });
        assertEquals("Task not found", nonExistentFindByIdTaskException.getMessage());

        Exception nonExistentSetCompletedTaskException = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(99, true);
        });
        assertEquals("Task not found", nonExistentSetCompletedTaskException.getMessage());
    }
}