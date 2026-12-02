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
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1)
                .findFirst()
                .orElse(null);
        assertNotNull(updatedTask);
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
    public void testSetCompletedAndFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Personal");

        // Mark tasks as completed
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-01", null);
        assertEquals(2, dueDateTasks.size());

        // Combine filters
        List<Main.TaskView> combinedTasks = api.list(false, 2, 3, "Work", null, null, null);
        assertEquals(1, combinedTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Personal");

        // List all tasks and validate sorting
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());

        // Validate dueDate ascending with nulls last
        assertEquals("2024-01-01", taskViews.get(0).dueIso);
        assertEquals("", taskViews.get(1).dueIso);
        assertEquals("2024-01-10", taskViews.get(2).dueIso);

        // Validate priority descending within the same dueDate
        List<Main.TaskView> prioritySorted = api.list(false, null, null, null, null, null, null);
        assertEquals(5, prioritySorted.get(1).priority);

        // Validate id ascending as final tie-breaker
        api.create("Task D", 3, "2024-01-10", "Work");
        List<Main.TaskView> idSorted = api.list(false, null, null, null, null, null, null);
        assertEquals(4, idSorted.get(2).id);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Work", "Personal");

        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Generate summary
        String summary = api.summarize(taskViews);

        // Validate summary format
        String expectedSummary = "3|Task C|2|2024-01-01|false|personal,work\n" +
                               "1|Task A|3|2024-01-10|false|work\n" +
                               "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        Exception e = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Validate priority
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", e2.getMessage());

        // Validate due date format
        Exception e3 = assertThrows(IllegalArgumentException.class, () -> api.create("Task E", 3, "2024-01-32"));
        assertEquals("Invalid due date format, must be in ISO yyyy-MM-dd format", e3.getMessage());

        // Validate tag normalization
        int taskId = api.create("Task F", 3, "2024-01-10", "   Work  ", "UrgENT ");
        Main.TaskView taskView = api.list(false, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId)
                .findFirst()
                .orElse(null);
        assertNotNull(taskView);
        assertEquals("urgent,work", taskView.tagsCsv);
    }
}