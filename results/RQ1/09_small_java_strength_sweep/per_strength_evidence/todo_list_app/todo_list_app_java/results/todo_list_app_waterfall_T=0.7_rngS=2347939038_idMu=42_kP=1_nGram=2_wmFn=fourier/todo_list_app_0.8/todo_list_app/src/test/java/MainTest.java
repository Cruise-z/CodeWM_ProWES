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
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify tasks
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create task
        int taskId = Main.API.create("Initial Title", 2, "2024-01-15", "Initial Tag");

        // Edit task
        Main.API.edit(taskId, "Updated Title", 4, "2024-02-15", "Updated Tag");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify task updates
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("updated tag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int taskId = Main.API.create("Task to Delete", 1, "2024-01-20", "Delete Me");

        // Delete task
        Main.API.delete(taskId);

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify task deletion
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedAndFilterByCompletion() {
        // Create tasks
        int taskId1 = Main.API.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = Main.API.create("Task 2", 5, null, "Home");

        // Set task completion
        Main.API.setCompleted(taskId2, true);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);

        // List complete tasks
        List<Main.TaskView> completeTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(taskId2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Work", "Personal");

        // List tasks by tag
        List<Main.TaskView> workTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        List<Main.TaskView> homeTasks = Main.API.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Personal");

        // List tasks by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        List<Main.TaskView> priority5Tasks = Main.API.list(false, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, "2024-01-15", "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Personal");

        // List tasks by due date bounds
        List<Main.TaskView> tasksBetweenDates = Main.API.list(false, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, tasksBetweenDates.size());

        List<Main.TaskView> tasksOnSpecificDate = Main.API.list(false, null, null, null, "2024-01-15", "2024-01-15", null);
        assertEquals(1, tasksOnSpecificDate.size());
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||false|home";

        // Verify summary
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}