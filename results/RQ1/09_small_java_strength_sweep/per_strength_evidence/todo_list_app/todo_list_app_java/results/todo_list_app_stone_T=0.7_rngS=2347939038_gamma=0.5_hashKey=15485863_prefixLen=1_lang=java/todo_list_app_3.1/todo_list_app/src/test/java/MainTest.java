import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate created tasks
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Task A Updated", 4, "2024-01-11", "Work", "Important");
        List<Main.TaskView> updatedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", updatedTasks.get(0).title);
        assertEquals(4, updatedTasks.get(0).priority);
        assertEquals("2024-01-11", updatedTasks.get(0).dueIso);
        assertEquals("work,important", updatedTasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId1);
        List<Main.TaskView> remainingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals("Task B", remainingTasks.get(0).title);
    }

    @Test
    public void testValidation() {
        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, null));

        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, null));

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));

        // Attempt to edit a task with an invalid id
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task D", 3, null));

        // Attempt to set completed for a non-existing task
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(1, true));
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home", "Personal");
        api.setCompleted(taskId1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task A", completedTasks.get(0).title);
        assertEquals(true, completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> homeTaggedTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTaggedTasks.size());
        assertEquals("Task B", homeTaggedTasks.get(0).title);
        assertEquals("home,personal", homeTaggedTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task B", highPriorityTasks.get(0).title);
        assertEquals(5, highPriorityTasks.get(0).priority);

        // Filter by due bounds
        List<Main.TaskView> boundedTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-11", null);
        assertEquals(1, boundedTasks.size());
        assertEquals("Task B", boundedTasks.get(0).title);
        assertEquals("2024-01-11", boundedTasks.get(0).dueIso);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task A", 3, "2024-01-11", "Work");
        int taskId2 = api.create("Task B", 5, "2024-01-10", "Home");
        int taskId3 = api.create("Task C", 2, null, "Personal");
        int taskId4 = api.create("Task D", 3, "2024-01-11", "Work");

        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task B", sortedTasks.get(0).title); // Due date 2024-01-10
        assertEquals("Task A", sortedTasks.get(1).title); // Same due date, higher priority
        assertEquals("Task D", sortedTasks.get(2).title); // Same due date, same priority, lower id
        assertEquals("Task C", sortedTasks.get(3).title); // Null due date, lower priority

        List<Main.TaskView> reverseSortedTasks = api.list(false, null, null, null, null, null, "-priority,-id");
        assertEquals("Task B", reverseSortedTasks.get(0).title); // Higher priority
        assertEquals("Task A", reverseSortedTasks.get(1).title); // Same priority, lower id
        assertEquals("Task D", reverseSortedTasks.get(2).title); // Same priority, higher id
        assertEquals("Task C", reverseSortedTasks.get(3).title); // Lower priority
    }

    @Test
    public void testSummarization() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home", summary);

        api.setCompleted(taskId1, true);
        tasks = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", summary);
    }
}