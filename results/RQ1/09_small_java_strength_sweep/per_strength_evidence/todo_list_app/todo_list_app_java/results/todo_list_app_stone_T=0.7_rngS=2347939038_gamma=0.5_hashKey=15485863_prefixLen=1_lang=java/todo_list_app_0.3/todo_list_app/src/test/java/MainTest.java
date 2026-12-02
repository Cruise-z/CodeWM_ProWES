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
    public void testCreateAndRetrieveTask() {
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
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 4, "2024-01-11", "Home", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("home,important", task.tagsCsv);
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

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskIdB = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskIdB, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> priority3to5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority5Tasks = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, priority5Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home");

        List<Main.TaskView> tasksBefore11 = api.list(null, null, null, null, "2024-01-11", null, null);
        assertEquals(1, tasksBefore11.size());

        List<Main.TaskView> tasksAfter9 = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(2, tasksAfter9.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-10", "Personal");
        api.create("Task D", 4, "2024-01-10", "Leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Null due date comes first
        assertEquals("Task D", tasks.get(1).title); // Higher priority
        assertEquals("Task A", tasks.get(2).title); // Lower id
        assertEquals("Task C", tasks.get(3).title); // Lower id
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|true|home", summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format: invalid-date"));
    }
}