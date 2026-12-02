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
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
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
        assertEquals(1, completedTasks.size());
        Main.TaskView task = completedTasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> urgentTasks = api.list(false, null, null, "urgent", null, null, null);
        assertEquals(1, urgentTasks.size());

        List<Main.TaskView> randomTagTasks = api.list(false, null, null, "random", null, null, null);
        assertTrue(randomTagTasks.isEmpty());
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-11", "Personal");

        List<Main.TaskView> priority3Tasks = api.list(false, 3, 3, null, null, null, null);
        assertEquals(1, priority3Tasks.size());

        List<Main.TaskView> priorityRange2to4Tasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(2, priorityRange2to4Tasks.size());

        List<Main.TaskView> priority5Tasks = api.list(false, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());

        List<Main.TaskView> priorityRange1to5Tasks = api.list(false, 1, 5, null, null, null, null);
        assertEquals(3, priorityRange1to5Tasks.size());

        List<Main.TaskView> priorityRange3to2Tasks = api.list(false, 3, 2, null, null, null, null);
        assertTrue(priorityRange3to2Tasks.isEmpty());
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Personal");

        List<Main.TaskView> dueBefore20240111 = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(3, dueBefore20240111.size());

        List<Main.TaskView> dueOn20240110 = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueOn20240110.size());

        List<Main.TaskView> dueOn20240111 = api.list(false, null, null, null, "2024-01-11", null, null);
        assertEquals(2, dueOn20240111.size());

        List<Main.TaskView> dueAfter20240109 = api.list(false, null, null, null, null, "2024-01-09", null);
        assertEquals(3, dueAfter20240109.size());

        List<Main.TaskView> dueBetween20240110And20240111 = api.list(false, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(2, dueBetween20240110And20240111.size());

        List<Main.TaskView> dueBefore20240109 = api.list(false, null, null, null, "2024-01-08", null, null);
        assertTrue(dueBefore20240109.isEmpty());
    }

    @Test
    public void testDefaultSortOrder() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 2, "2024-01-10", "Home");
        int taskId3 = api.create("Task C", 2, null, "Personal");
        int taskId4 = api.create("Task D", 3, "2024-01-09", "Shopping");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals(4, tasks.get(0).id); // dueDate: 2024-01-09, priority: 3
        assertEquals(2, tasks.get(1).id); // dueDate: 2024-01-10, priority: 2
        assertEquals(1, tasks.get(2).id); // dueDate: 2024-01-10, priority: 3
        assertEquals(3, tasks.get(3).id); // dueDate: null, priority: 2
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Task B|5|null|true|home";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format: invalid-date"));

        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId, true);

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Updated Task B", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Updated Task B", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Updated Task B", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid ISO date format: invalid-date"));
    }
}