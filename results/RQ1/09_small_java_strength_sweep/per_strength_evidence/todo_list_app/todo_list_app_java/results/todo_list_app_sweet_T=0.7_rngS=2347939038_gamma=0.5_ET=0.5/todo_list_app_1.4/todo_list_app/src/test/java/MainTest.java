import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        // List tasks with filtering
        List<Main.TaskView> filteredTasks = api.list(null, 4, 5, "home", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(id2, filteredTasks.get(0).id);
    }

    @Test
    public void testEditAndDeleteTasks() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "Personal");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "UpdatedTag");

        // Verify the task was updated
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-20", tasks.get(0).dueIso);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);

        // Delete the task
        api.delete(id);

        // Verify the task was deleted
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertTrue(remainingTasks.isEmpty());
    }

    @Test
    public void testCompletionAndFiltering() {
        // Create tasks
        int id1 = api.create("Task 1", 1, "2024-03-01", "Study");
        int id2 = api.create("Task 2", 5, "2024-03-02", "Play");
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).id);

        // List tasks by tag
        List<Main.TaskView> studyTasks = api.list(null, null, null, "study", null, null, null);
        assertEquals(1, studyTasks.size());
        assertEquals(id1, studyTasks.get(0).id);

        // List tasks by priority range
        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());
        assertEquals(id1, mediumPriorityTasks.get(0).id);

        // List tasks by due date bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-01", "2024-03-02", null);
        assertEquals(2, dueTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task C", 3, "2024-04-01", "Tag1");
        api.create("Task A", 2, "2024-04-02", "Tag2");
        api.create("Task B", 2, "2024-04-01", "Tag3");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // due 2024-04-01, priority 3
        assertEquals("Task B", tasks.get(1).title); // due 2024-04-01, priority 2
        assertEquals("Task A", tasks.get(2).title); // due 2024-04-02, priority 2

        // List tasks with null due date
        api.create("Task D", 4, null, "Tag4");
        List<Main.TaskView> tasksWithNullDue = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasksWithNullDue.size());
        assertEquals("Task C", tasksWithNullDue.get(0).title); // due 2024-04-01, priority 3
        assertEquals("Task B", tasksWithNullDue.get(1).title); // due 2024-04-01, priority 2
        assertEquals("Task A", tasksWithNullDue.get(2).title); // due 2024-04-02, priority 2
        assertEquals("Task D", tasksWithNullDue.get(3).title); // due null, priority 4
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task X", 1, "2024-05-01", "Alpha", "Beta");
        api.create("Task Y", 5, null, "Gamma");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task X|1|2024-05-01|false|alpha,beta\n2|Task Y|5|null|false|gamma";

        // Assert summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-06-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-06-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        int id = api.create("Task Z", 2, "2024-06-02", "  Delta  ", "Epsilon ");
        List<Main.TaskView> tasks = api.list(null, null, null, "delta", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("delta,epsilon", tasks.get(0).tagsCsv);
    }
}