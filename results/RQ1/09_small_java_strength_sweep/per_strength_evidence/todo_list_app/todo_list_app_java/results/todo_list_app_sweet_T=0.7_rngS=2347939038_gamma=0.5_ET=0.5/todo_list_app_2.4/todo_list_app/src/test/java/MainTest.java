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
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
        assertEquals("important,personal", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDeletion.size());

        // Validate validation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 6, "invalid-date", "Invalid"));
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-02-15", "Work");
        api.create("Task D", 4, "2024-02-20", "Personal");
        api.create("Task E", 1, "2024-02-25", "Shopping");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("task c", workTasks.get(0).title.toLowerCase());

        // List tasks by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-20", "2024-02-25", null);
        assertEquals(2, dueTasks.size());

        // Validate sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("task c", sortedTasks.get(0).title.toLowerCase());
        assertEquals("task d", sortedTasks.get(1).title.toLowerCase());
        assertEquals("task e", sortedTasks.get(2).title.toLowerCase());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 2, "2024-03-01", "School");
        api.create("Task G", 4, "2024-03-02", "Personal");
        api.create("Task H", 1, "2024-03-03", "Health");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task F|2|2024-03-01|false|school\n" +
                                 "2|Task G|4|2024-03-02|false|personal\n" +
                                 "3|Task H|1|2024-03-03|false|health";

        assertEquals(expectedSummary, summary);
    }
}