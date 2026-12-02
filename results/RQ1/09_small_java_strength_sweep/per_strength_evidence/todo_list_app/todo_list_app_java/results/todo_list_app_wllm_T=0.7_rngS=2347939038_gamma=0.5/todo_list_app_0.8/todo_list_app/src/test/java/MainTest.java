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
        int taskId = api.create("Buy groceries", 3, "2024-01-10", "shopping", "errand");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(false, taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2024-02-15", "reading");
        api.edit(taskId, "Finish reading book", null, "2024-02-20", "completed");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Finish reading book", taskView.title);
        assertEquals("2024-02-20", taskView.dueIso);
        assertEquals("completed", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Call plumber", 4, "2024-03-01");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Write report", 5, null);
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(true, taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Walk dog", 1, "2024-01-05");
        int completedTaskId = api.create("Clean room", 2, null);
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Go to gym", 3, "2024-01-15", "fitness", "health");
        api.create("Watch movie", 2, "2024-01-20", "entertainment");

        List<Main.TaskView> fitnessTasks = api.list(null, null, null, "fitness", null, null, null);
        assertEquals(1, fitnessTasks.size());

        List<Main.TaskView> healthTasks = api.list(null, null, null, "health", null, null, null);
        assertEquals(1, healthTasks.size());

        List<Main.TaskView> entertainmentTasks = api.list(null, null, null, "entertainment", null, null, null);
        assertEquals(1, entertainmentTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 1, "2024-01-10");
        api.create("Task B", 3, "2024-01-15");
        api.create("Task C", 5, "2024-01-20");

        List<Main.TaskView> priority2to4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priority2to4Tasks.size());
        assertEquals("Task B", priority2to4Tasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task D", 1, "2024-01-10");
        api.create("Task E", 2, "2024-01-15");
        api.create("Task F", 3, "2024-01-20");

        List<Main.TaskView> tasksBetween12to18 = api.list(null, null, null, null, "2024-01-18", "2024-01-12", null);
        assertEquals(3, tasksBetween12to18.size());

        List<Main.TaskView> tasksOnOrAfter15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(3, tasksOnOrAfter15.size());

        List<Main.TaskView> tasksOnOrBefore15 = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, tasksOnOrBefore15.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task G", 3, "2024-01-15", "work");
        api.create("Task H", 2, "2024-01-15", "home");
        api.create("Task I", 2, "2024-01-10", "home");
        api.create("Task J", 1, null, "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Expected order: Task I, Task H, Task G, Task J
        assertEquals("Task I", tasks.get(0).title);
        assertEquals("Task H", tasks.get(1).title);
        assertEquals("Task G", tasks.get(2).title);
        assertEquals("Task J", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task K", 3, "2024-01-15", "project");
        api.create("Task L", 2, null, "research");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task K|3|2024-01-15|false|project\n2|Task L|2||false|research";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task M", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 3, "invalid-date");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}