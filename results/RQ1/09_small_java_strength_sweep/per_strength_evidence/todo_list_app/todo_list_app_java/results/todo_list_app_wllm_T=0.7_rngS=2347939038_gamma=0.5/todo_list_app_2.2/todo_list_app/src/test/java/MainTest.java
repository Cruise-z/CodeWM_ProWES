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
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertTrue(dateException.getMessage().contains("Invalid date format"));

        // Validate id immutability
        Main.TaskView taskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id1, taskA.id);
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 2, "2024-02-15", "Home");
        api.create("Task C", 4, null, "Personal");

        // Complete a task
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeMarch = api.list(null, null, null, null, "2024-03-01", null, null);
        assertEquals(2, dueBeforeMarch.size());

        // Verify default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title); // Null due date should be last
        assertEquals("Task A", sortedTasks.get(1).title); // Then by priority desc
        assertEquals("Task B", sortedTasks.get(2).title); // Then by id asc
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 2, "2024-02-15", "Home");
        api.create("Task C", 4, null, "Personal");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|2|2024-02-15|true|home\n3|Task C|4|null|false|personal", summary);
    }
}