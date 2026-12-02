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
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-01", task.dueIso);
        assertEquals("shopping,urgent", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read a book", 2, "2023-12-15", "leisure");
        api.edit(taskId, "Finish reading a book", 4, "2023-12-20", "leisure", "completed");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Finish reading a book", task.title);
        assertEquals(4, task.priority);
        assertEquals("2023-12-20", task.dueIso);
        assertEquals("completed,leisure", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Write report", 5, "2023-12-25", "work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Go to gym", 1, "2023-12-10", "health");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2023-12-01", "work");
        api.create("Task 2", 2, "2023-12-02", "personal");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-12-01", "work", "project");
        api.create("Task 2", 2, "2023-12-02", "personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2023-12-01", "work");
        api.create("Task 2", 3, "2023-12-02", "personal");
        api.create("Task 3", 5, "2023-12-03", "health");

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals("Task 2", midPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-12-01", "work");
        api.create("Task 2", 2, "2023-12-15", "personal");
        api.create("Task 3", 5, "2023-12-30", "health");

        List<Main.TaskView> tasksInDecember = api.list(null, null, null, null, "2023-12-31", "2023-12-01", null);
        assertEquals(3, tasksInDecember.size());
    }

    @Test
    public void testSorting() {
        api.create("Task 1", 3, "2023-12-01", "work");
        api.create("Task 2", 2, null, "personal");
        api.create("Task 3", 5, "2023-12-01", "health");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).title); // Higher priority, same due date
        assertEquals("Task 1", tasks.get(1).title); // Lower priority, same due date
        assertEquals("Task 2", tasks.get(2).title); // No due date, should come last
    }

    @Test
    public void testSummarize() {
        api.create("Task 1", 3, "2023-12-01", "work");
        api.create("Task 2", 2, null, "personal");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task 1|3|2023-12-01|false|work\n2|Task 2|2|null|true|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 0, "2023-12-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2023-12-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}