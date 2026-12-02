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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate ids are unique
        assertNotEquals(taskId1, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-11", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create a task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-15", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, "Work", null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-15", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> tasksAfterDelete = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertNotEquals(taskId1, tasksAfterDelete.get(0).id);
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Work");

        // Toggle completion
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());
        assertTrue(workTasks.stream().allMatch(task -> task.tagsCsv.contains("work")));

        // Filter by priority range
        List<Main.TaskView> priority3Tasks = api.list(false, 3, 3, null, null, null, null);
        assertEquals(1, priority3Tasks.size());
        assertEquals(3, priority3Tasks.get(0).priority);

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBeforeTasks.size());
        assertTrue(dueBeforeTasks.stream().allMatch(task -> task.dueIso == null || LocalDate.parse(task.dueIso).isBefore(LocalDate.parse("2024-01-11")) || LocalDate.parse(task.dueIso).isEqual(LocalDate.parse("2024-01-11"))));

        // Default sort order
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("2024-01-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-01-11", sortedTasks.get(1).dueIso);
        assertNull(sortedTasks.get(2).dueIso);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Work");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|5|null|false|home\n" +
                               "3|Task C|2|2024-01-11|false|work";
        assertEquals(expectedSummary, summary);

        // Toggle completion and summarize again
        api.setCompleted(1, true);
        tasks = api.list(null, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        expectedSummary = "1|Task A|3|2024-01-10|true|urgent,work\n" +
                          "2|Task B|5|null|false|home\n" +
                          "3|Task C|2|2024-01-11|false|work";
        assertEquals(expectedSummary, summary);
    }
}