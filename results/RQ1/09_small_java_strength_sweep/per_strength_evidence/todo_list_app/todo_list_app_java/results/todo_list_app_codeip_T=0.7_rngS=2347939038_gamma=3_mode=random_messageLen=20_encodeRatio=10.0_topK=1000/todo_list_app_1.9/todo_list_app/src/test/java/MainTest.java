import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-11"));

        // Attempt to create a task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));

        // Attempt to create a task with invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2024-01-11"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null)
                                      .stream()
                                      .filter(t -> t.id == taskId1)
                                      .findFirst()
                                      .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertTrue(updatedTask.tagsCsv.contains("work"));
        assertTrue(updatedTask.tagsCsv.contains("important"));

        // Delete task
        api.delete(taskId2);
        assertEquals(1, api.list(null, null, null, null, null, null, null).size());

        // Attempt to delete non-existing task
        assertThrows(RuntimeException.class, () -> api.delete(taskId2));
    }

    @Test
    void testCompletionAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Complete task
        api.setCompleted(taskId2, true);
        Main.TaskView task = api.list(null, null, null, null, null, null, null)
                               .stream()
                               .filter(t -> t.id == taskId2)
                               .findFirst()
                               .orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(task.completed);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(taskId1, taggedTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityFilteredTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(taskId1, priorityFilteredTasks.get(0).id);

        // Filter by due bounds
        List<Main.TaskView> dueFilteredTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(1, dueFilteredTasks.size());
        assertEquals(taskId1, dueFilteredTasks.get(0).id);
    }

    @Test
    void testSorting() {
        // Create tasks with different properties
        api.create("Low Priority Task", 1, "2024-01-12", "low");
        api.create("High Priority Task", 5, "2024-01-10", "high");
        api.create("Medium Priority Task", 3, null, "medium");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        // Verify sorting order: dueDate ascending (nulls last), priority descending, id ascending
        assertEquals("High Priority Task", sortedTasks.get(0).title);
        assertEquals("Medium Priority Task", sortedTasks.get(1).title);
        assertEquals("Low Priority Task", sortedTasks.get(2).title);
    }

    @Test
    void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Complete one task
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task A|3|2024-01-10|false|urgent,work%n2|Task B|5|null|true|home");
        assertEquals(expectedSummary, summary);
    }
}