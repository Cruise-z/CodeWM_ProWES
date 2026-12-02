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
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 2, "2024-01-11", "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertEquals(2, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("home", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);
        
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task = completedTasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testTaskFiltering() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> highPriorityTasks = api.list(false, 4, 6, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());

        List<Main.TaskView> dueBefore2024 = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueBefore2024.size());

        List<Main.TaskView> dueAfter2024 = api.list(false, null, null, null, null, "2024-01-01", null);
        assertEquals(2, dueAfter2024.size());

        List<Main.TaskView> pendingHighPriorityTasks = api.list(false, 4, 6, null, null, null, null);
        assertEquals(1, pendingHighPriorityTasks.size());
    }

    @Test
    public void testTaskSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Personal");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("1|Task A|3|2024-01-10|pending|urgent,work", tasks.get(0).toString());
        assertEquals("3|Task C|2|2024-01-01|pending|personal", tasks.get(1).toString());
        assertEquals("2|Task B|5||pending|home", tasks.get(2).toString());
    }

    @Test
    public void testTaskSummarization() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|pending|urgent,work\n2|Task B|5||pending|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidInputHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception dueDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd)", dueDateException.getMessage());
    }
}