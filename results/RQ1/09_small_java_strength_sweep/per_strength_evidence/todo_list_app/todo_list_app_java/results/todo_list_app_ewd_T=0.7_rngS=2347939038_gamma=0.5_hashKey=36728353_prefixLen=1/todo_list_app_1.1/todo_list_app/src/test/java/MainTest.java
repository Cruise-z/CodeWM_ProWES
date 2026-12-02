import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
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
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and sequential
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-15", "Home");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(" ", 3, "2024-01-15", "Home");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create a task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "2024-01-32", "Home");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Important");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);

        // Attempt to delete non-existent task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(3);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-15", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-05", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);
        api.setCompleted(taskId3, false);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(3, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertTrue(priorityTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(priorityTasks.stream().anyMatch(task -> task.id == 3));

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-12", "2024-01-09", null);
        assertEquals(2, dueTasks.size());
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == 1));
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == 3));

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id);
        assertEquals(1, sortedTasks.get(1).id);
        assertEquals(2, sortedTasks.get(2).id);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-05", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            "3|Task C|2|2024-01-05|false|work",
            "1|Task A|3|2024-01-10|false|urgent,work",
            "2|Task B|5||true|home"
        );

        assertEquals(expectedSummary, summary);
    }
}