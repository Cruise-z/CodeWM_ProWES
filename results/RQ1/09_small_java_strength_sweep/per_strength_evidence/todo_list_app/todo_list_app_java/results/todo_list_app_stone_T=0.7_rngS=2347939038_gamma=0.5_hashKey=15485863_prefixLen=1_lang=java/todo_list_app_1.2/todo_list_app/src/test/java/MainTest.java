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
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, "Work", null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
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
        api.create("Task C", 2, "2024-01-11", "Work", "Important");

        // Toggle completion
        api.setCompleted(1, true);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(1, completeTasks.get(0).id);
        assertTrue(completeTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);
        assertEquals("Task C", workTasks.get(1).title);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task B", highPriorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> tasksDueIn2024 = api.list(false, null, null, null, "2024-12-31", "2024-01-01", null);
        assertEquals(2, tasksDueIn2024.size());
        assertEquals("Task A", tasksDueIn2024.get(0).title);
        assertEquals("Task C", tasksDueIn2024.get(1).title);

        // Default sort order: due date ascending (nulls last), priority descending, id ascending
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals("Task C", sortedTasks.get(0).title); // Lower due date
        assertEquals("Task B", sortedTasks.get(1).title); // Null due date, higher priority
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-11", "Work", "Important");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5|null|false|home\n3|Task C|2|2024-01-11|false|important,work\n1|Task A|3|2024-01-10|false|urgent,work", summary);

        // Toggle completion and summarize again
        api.setCompleted(1, true);
        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", summary);
    }
}