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
    public void testCRUDOperationsAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and sequential
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15", "Personal");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 4, "invalid-date", "Personal");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Personal");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-01", "Work", "Updated Tag");
        Main.Task updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(taskView -> taskView.id == taskId1)
                .findFirst()
                .map(Main.TaskView::toTask)
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2024, 2, 1), updatedTask.getDueDate());
        assertEquals(Set.of("updated tag", "work"), updatedTask.getTags());

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertFalse(remainingTasks.stream().anyMatch(taskView -> taskView.id == taskId2));
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-05", "Personal", "Important");

        // Toggle completion
        api.setCompleted(1, true);
        api.setCompleted(2, false);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> tasksInJanuary = api.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(2, tasksInJanuary.size());

        // Default sorting: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // Null dueDate, highest priority
        assertEquals(1, sortedTasks.get(1).id); // Specific dueDate, lower priority
        assertEquals(2, sortedTasks.get(2).id); // Null dueDate, lowest priority
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-05", "Personal", "Important");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task C|2|2024-01-05|false|important,personal\n" +
                                 "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                 "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }
}