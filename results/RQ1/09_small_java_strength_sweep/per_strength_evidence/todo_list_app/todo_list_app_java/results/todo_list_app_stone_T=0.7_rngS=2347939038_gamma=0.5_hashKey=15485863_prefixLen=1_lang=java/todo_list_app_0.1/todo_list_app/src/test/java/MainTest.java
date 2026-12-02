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
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-31", task.dueIso);
        assertEquals(false, task.completed);
        assertEquals("shopping,urgent", task.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Read book", 2, "2024-01-15", "reading");
        api.edit(taskId, "Finish reading book", 4, "2024-01-20", "completed");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Finish reading book", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-20", task.dueIso);
        assertEquals("completed", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Go to gym", 1, "2023-12-10", "fitness");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Write report", 5, "2023-11-30", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-12-31", "work");
        int taskId2 = api.create("Task 2", 5, null, "home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task 1", 3, "2023-12-31", "work");
        int taskId2 = api.create("Task 2", 5, null, "home", "shopping");
        int taskId3 = api.create("Task 3", 2, "2024-01-15", "work");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);
        assertEquals(taskId3, workTasks.get(1).id);

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals(taskId2, shoppingTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Task 1", 1, "2023-12-31", "work");
        int taskId2 = api.create("Task 2", 3, null, "home");
        int taskId3 = api.create("Task 3", 5, "2024-01-15", "shopping");

        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1to3Tasks.size());
        assertEquals(taskId1, priority1to3Tasks.get(0).id);
        assertEquals(taskId2, priority1to3Tasks.get(1).id);

        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4to5Tasks.size());
        assertEquals(taskId3, priority4to5Tasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Task 1", 3, "2023-12-31", "work");
        int taskId2 = api.create("Task 2", 5, "2024-01-15", "home");
        int taskId3 = api.create("Task 3", 2, "2024-01-01", "shopping");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-15", "2024-01-01", null);
        assertEquals(3, tasksBetweenDates.size());

        List<Main.TaskView> tasksBeforeDate = api.list(null, null, null, null, "2024-01-01", null, null);
        assertEquals(1, tasksBeforeDate.size());
        assertEquals(taskId3, tasksBeforeDate.get(0).id);

        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(1, tasksAfterDate.size());
        assertEquals(taskId2, tasksAfterDate.get(0).id);
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2023-12-31", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 2, "2024-01-15", "shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, "dueDate,asc,priority,desc,id,asc");
        assertEquals(3, tasks.size());
        assertEquals("2023-12-31", tasks.get(0).dueIso);
        assertEquals("2024-01-15", tasks.get(1).dueIso);
        assertNull(tasks.get(2).dueIso);

        tasks = api.list(null, null, null, null, null, null, "priority,desc,dueDate,asc,id,asc");
        assertEquals(3, tasks.size());
        assertEquals(5, tasks.get(0).priority);
        assertEquals(3, tasks.get(1).priority);
        assertEquals(2, tasks.get(2).priority);
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task 1", 3, "2023-12-31", "work");
        int taskId2 = api.create("Task 2", 5, null, "home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task 1|3|2023-12-31|false|work\n2|Task 2|5||true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2023-12-31", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-31", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }
}