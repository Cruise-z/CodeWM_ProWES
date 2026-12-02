import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 2, null, "UpdatedTag");
        Main.API.edit(taskId2, null, null, "2024-02-15", "UpdatedHomeTag");

        // Verify edits
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskView1 = tasks.stream().filter(task -> task.id == taskId1).findFirst().orElseThrow();
        assertEquals("Updated Task A", taskView1.title);
        assertEquals(2, taskView1.priority);
        assertNull(taskView1.dueIso);
        assertEquals("updatedtag", taskView1.tagsCsv);

        Main.TaskView taskView2 = tasks.stream().filter(task -> task.id == taskId2).findFirst().orElseThrow();
        assertEquals("Task B", taskView2.title);
        assertEquals(5, taskView2.priority);
        assertEquals("2024-02-15", taskView2.dueIso);
        assertEquals("updatedhometag", taskView2.tagsCsv);

        // Delete task
        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Attempt to create invalid tasks
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Work", "Personal");

        // Set completion state
        Main.API.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> allTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-31", "2024-02-16", null);
        assertEquals(1, dueTasks.size());
        assertEquals(3, dueTasks.get(0).id);

        // Sort tasks
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(1, sortedTasks.get(0).id); // Due date 2024-01-10
        assertEquals(3, sortedTasks.get(1).id); // Due date 2024-02-15
        assertEquals(2, sortedTasks.get(2).id); // No due date, should be last
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Work", "Personal");

        // Set completion state
        Main.API.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                 "2|Task B|5||true|hometag\n" +
                                 "3|Task C|4|2024-02-15|false|personal,work";

        assertEquals(expectedSummary, summary);
    }
}