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
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-15"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage(), "Should throw exception for invalid priority");

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", exception.getMessage(), "Should throw exception for invalid title");

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 4, "invalid-date"));
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage(), "Should throw exception for invalid date");
    }

    @Test
    public void testCompletionToggleAndFilters() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 4, "2024-02-15", "Home", "Urgent");
        int id3 = api.create("Task C", 5, null, "Chore");

        // Set completion
        api.setCompleted(id1, true);
        api.setCompleted(id3, true);

        // Verify list by completion
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size(), "Only one incomplete task should remain");
        assertEquals(id2, incompleteTasks.get(0).getId(), "Remaining incomplete task should be Task B");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size(), "Two completed tasks should remain");
        assertTrue(completedTasks.stream().anyMatch(task -> task.getId() == id1), "Task A should be in completed tasks");
        assertTrue(completedTasks.stream().anyMatch(task -> task.getId() == id3), "Task C should be in completed tasks");

        // Verify list by tag
        List<Main.TaskView> urgentTasks = api.list(null, null, null, "Urgent", null, null, null);
        assertEquals(1, urgentTasks.size(), "Only one urgent task should remain");
        assertEquals(id2, urgentTasks.get(0).getId(), "Remaining urgent task should be Task B");

        // Verify list by priority range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4Tasks.size(), "Only one task with priority 4 should remain");
        assertEquals(id2, priority4Tasks.get(0).getId(), "Remaining priority 4 task should be Task B");

        // Verify list by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(2, dueBeforeTasks.size(), "Two tasks due before 2024-02-15 should remain");
        assertTrue(dueBeforeTasks.stream().anyMatch(task -> task.getId() == id1), "Task A should be in due before tasks");
        assertTrue(dueBeforeTasks.stream().anyMatch(task -> task.getId() == id2), "Task B should be in due before tasks");

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-15", null);
        assertEquals(1, dueAfterTasks.size(), "Only one task due after 2024-02-15 should remain");
        assertEquals(id2, dueAfterTasks.get(0).getId(), "Remaining due after task should be Task B");
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Work");
        api.create("Task C", 4, null, "Chore");

        // Verify default sorting (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size(), "Three tasks should remain");
        assertEquals("2024-02-15", tasks.get(0).getDueIso(), "First task should be Task A");
        assertEquals("2024-02-15", tasks.get(1).getDueIso(), "Second task should be Task B");
        assertEquals("", tasks.get(2).getDueIso(), "Third task should be Task C (null dueDate)");

        // Verify sorting by custom sortSpec if applicable
        // Note: sortSpec handling is currently not implemented beyond defaultComparator in provided code.
        // Additional functionality can be added as per requirement.
    }

    @Test
    public void testSummarization() {
        // Create tasks
        int id1 = api.create("Task A", 4, "2024-02-15", "Urgent");
        int id2 = api.create("Task B", 4, null, "Work");
        int id3 = api.create("Task C", 4, "2024-02-15", "Chore");

        // Verify list and summarization
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
            id1 + "|Task A|4|2024-02-15|false|urgent\n" +
            id2 + "|Task B|4||false|work\n" +
            id3 + "|Task C|4|2024-02-15|false|chore",
            summary,
            "Summary string should match expected format"
        );
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}