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
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.title);
        assertEquals(4, editedTaskA.priority);
        assertEquals("2024-02-15", editedTaskA.dueIso);
        assertEquals("important,personal", editedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-16"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-16"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-02-15", "Work");
        api.create("Task D", 4, "2024-02-15", "Personal");
        api.create("Task E", 1, null, "Home");

        // Complete a task
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work", workTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeMarch15Tasks = api.list(null, null, null, null, "2024-03-15", null, null);
        assertEquals(2, dueBeforeMarch15Tasks.size());

        // Validate default sorting order
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Task C|2|2024-02-15|false|work", sortedTasks.get(0).toString());
        assertEquals("3|Task D|4|2024-02-15|true|personal", sortedTasks.get(1).toString());
        assertEquals("4|Task E|1||false|home", sortedTasks.get(2).toString());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task G", 2, "2024-02-15", "Work");
        api.create("Task H", 4, "2024-02-15", "Personal");

        // Summarize tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        // Validate deterministic summary
        assertEquals("1|Task G|2|2024-02-15|false|work\n2|Task H|4|2024-02-15|false|personal", summary);
    }
}