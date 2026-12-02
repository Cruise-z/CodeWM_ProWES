import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-02-10", "Home", "Important");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-02-10", task.dueIso);
        assertEquals("home,important", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskIdB = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskIdB, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task A", incompleteTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority5Tasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
        assertEquals("Task B", priority5Tasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> dueBefore20240115Tasks = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, dueBefore20240115Tasks.size());

        List<Main.TaskView> dueAfter20240110Tasks = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(2, dueAfter20240110Tasks.size());

        List<Main.TaskView> dueBetweenTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, dueBetweenTasks.size());

        List<Main.TaskView> dueOn20240110Tasks = api.list(null, null, null, null, "2024-01-10", "2024-01-10", null);
        assertEquals(1, dueOn20240110Tasks.size());
        assertEquals("Task A", dueOn20240110Tasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-05", "Personal");
        api.create("Task D", 1, null, "Shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task D", tasks.get(2).title);
        assertEquals("Task B", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}