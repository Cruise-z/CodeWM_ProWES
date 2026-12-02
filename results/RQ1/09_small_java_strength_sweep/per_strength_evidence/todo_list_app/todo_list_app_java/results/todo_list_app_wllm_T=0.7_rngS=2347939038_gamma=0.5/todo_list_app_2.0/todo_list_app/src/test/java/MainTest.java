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
        api.edit(id1, "Updated Task A", 4, "2024-01-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.title);
        assertEquals(4, editedTaskA.priority);
        assertEquals("2024-01-15", editedTaskA.dueIso);
        assertEquals("important,personal", editedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-02"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-02-01", "Work");
        api.create("Task D", 4, "2024-02-02", "Personal");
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
        List<Main.TaskView> dueBeforeFeb5Tasks = api.list(null, null, null, null, "2024-02-05", null, null);
        assertEquals(2, dueBeforeFeb5Tasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(1, sortedTasks.get(0).id); // Task E with null due date should be last
        assertEquals(2, sortedTasks.get(1).id); // Task D with priority 4
        assertEquals(3, sortedTasks.get(2).id); // Task C with priority 2
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 3, "2024-02-01", "Work");
        api.create("Task G", 2, "2024-02-02", "Personal");
        api.create("Task H", 1, null, "Home");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals(
                "3|Task G|2|2024-02-02|true|personal\n" +
                "1|Task F|3|2024-02-01|false|work\n" +
                "2|Task H|1|null|false|home", 
                summary);
    }
}