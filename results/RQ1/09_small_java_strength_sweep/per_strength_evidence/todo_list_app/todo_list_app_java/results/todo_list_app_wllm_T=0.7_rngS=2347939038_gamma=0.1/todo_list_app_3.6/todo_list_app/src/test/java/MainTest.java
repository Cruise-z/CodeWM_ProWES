
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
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
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A should exist");
        assertNotNull(api.findById(id2).orElse(null), "Task B should exist");

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated Urgent");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A should exist with new details");

        // Delete task
        api.delete(id2);
        assertNull(api.findById(id2).orElse(null), "Task B should be deleted");

        // Verify list
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size(), "Only one task should remain");
        assertEquals(id1, tasks.get(0).getId(), "Remaining task should be Task A");
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-11"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage(), "Should throw exception for invalid priority");

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11"));
        assertEquals("Title cannot be null or blank", exception.getMessage(), "Should throw exception for invalid title");

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 4, "invalid-date"));
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage(), "Should throw exception for invalid date");
    }

    @Test
    public void testCompletionToggleAndFilters() {
        // Create tasks
        int id1 = api.create("Task E", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task F", 4, "2024-02-15", "Home");

        // Set completion
        api.setCompleted(id1, true);
        assertTrue(api.findById(id1).orElseThrow().isCompleted(), "Task E should be completed");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "Only one completed task should be returned");
        assertEquals(id1, completedTasks.get(0).getId(), "Returned completed task should be Task E");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size(), "Only one task with tag Work should be returned");
        assertEquals(id1, workTasks.get(0).getId(), "Returned task with tag Work should be Task E");

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size(), "Only one task with priority 4 should be returned");
        assertEquals(id2, priorityTasks.get(0).getId(), "Returned task with priority 4 should be Task F");

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, dueTasks.size(), "Only one task with due date 2024-02-15 should be returned");
        assertEquals(id2, dueTasks.get(0).getId(), "Returned task with due date 2024-02-15 should be Task F");
    }

    @Test
    public void testDefaultSorting() {
        // Create tasks
        api.create("Task G", 4, "2024-02-15", "Home");
        api.create("Task H", 4, "2024-02-15", "Personal");
        api.create("Task I", 4, null, "Fitness");
        api.create("Task J", 4, "2024-02-15", "Fitness");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size(), "Four tasks should be returned");

        // Verify default sort order: dueDate (nulls last), priority desc, id asc
        assertEquals(Arrays.asList("Task I", "Task G", "Task H", "Task J"), tasks.stream().map(Main.TaskView::getTitle).collect(Collectors.toList()));
    }

    @Test
    public void testSummarization() {
        // Create tasks
        int id1 = api.create("Task K", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task L", 4, null, "Home");

        // Set completion
        api.setCompleted(id2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task K|3|2024-01-10|false|urgent\n%d|Task L|4||true|home", id1, id2);

        assertEquals(expectedSummary, summary, "Summary string should match expected format");
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}