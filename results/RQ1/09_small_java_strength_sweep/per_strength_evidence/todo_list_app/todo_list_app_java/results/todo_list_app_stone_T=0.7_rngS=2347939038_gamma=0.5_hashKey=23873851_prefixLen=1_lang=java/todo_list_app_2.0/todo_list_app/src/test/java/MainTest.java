import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Work", "Important");
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task C", 3, "2024-02-15", "Personal");

        // Mark task as completed
        api.setCompleted(taskId, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Mark task as not completed
        api.setCompleted(taskId, false);
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFiltering() {
        api.create("Task D", 1, "2024-01-01", "Work");
        api.create("Task E", 2, "2024-01-15", "Home");
        api.create("Task F", 3, null, "Work", "Urgent");
        api.create("Task G", 5, "2024-01-10", "Home", "Important");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueDateTasks.size());

        // Combine multiple filters
        List<Main.TaskView> combinedTasks = api.list(false, 2, 3, "Home", null, null, null);
        assertEquals(1, combinedTasks.size());
    }

    @Test
    public void testSorting() {
        api.create("Task H", 3, "2024-01-20", "Work");
        api.create("Task I", 2, "2024-01-10", "Home");
        api.create("Task J", 2, "2024-01-10", "Work");
        api.create("Task K", 1, null, "Home");
        api.create("Task L", 1, null, "Work");

        // Default sorting: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(5, sortedTasks.size());
        assertEquals("Task I", sortedTasks.get(0).title);
        assertEquals("Task J", sortedTasks.get(1).title);
        assertEquals("Task H", sortedTasks.get(2).title);
        assertEquals("Task K", sortedTasks.get(3).title);
        assertEquals("Task L", sortedTasks.get(4).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task M", 3, "2024-01-25", "Work");
        api.create("Task N", 1, null, "Home");
        api.create("Task O", 2, "2024-01-20", "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
                "1|Task M|3|2024-01-25||work\n" +
                "2|Task N|1|||home\n" +
                "3|Task O|2|2024-01-20||work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 6, "2024-01-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Q", 3, "invalid-date", "Work");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));

        // Normalize tags
        int taskId = api.create("Task R", 2, "2024-01-01", "Tag1 ", "tag2", " TAG3 ");
        Main.TaskView taskWithNormalizedTags = api.list(false, null, null, null, null, null, null).get(0);
        assertEquals("tag1,tag2,tag3", taskWithNormalizedTags.tagsCsv);
    }
}