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
        assertFalse(task.completed);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Task A Edited", 5, "2024-02-10", "Personal", "Important");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Task A Edited", task.title);
        assertFalse(task.completed);
        assertEquals(5, task.priority);
        assertEquals("2024-02-10", task.dueIso);
        assertEquals("important,personal", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        int taskIdB = api.create("Task C", 2, "2024-01-01", "Personal");
        api.setCompleted(taskIdB, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task C", completedTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Personal", "Work");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Personal");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals("Task A", midPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Personal");

        List<Main.TaskView> tasksInBounds = api.list(null, null, null, null, "2024-01-15", "2024-01-05", null);
        assertEquals(2, tasksInBounds.size());
        assertEquals("Task A", tasksInBounds.get(0).title);
        assertEquals("Task C", tasksInBounds.get(1).title);
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-01", "Personal");
        api.create("Task D", 5, "2024-01-01", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task D", tasks.get(1).title);
        assertEquals("Task A", tasks.get(2).title);
        assertEquals("Task B", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        int taskIdC = api.create("Task C", 2, "2024-01-01", "Personal");
        api.setCompleted(taskIdC, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task A|3|2024-01-10|false|work\n" +
                               "5|Task B|5|null|false|home\n" +
                               "1|Task C|2|2024-01-01|true|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-01-10", null);
        });
        assertNull(exception);

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "2024-01-10", "");
        });
        assertNull(exception);
    }
}