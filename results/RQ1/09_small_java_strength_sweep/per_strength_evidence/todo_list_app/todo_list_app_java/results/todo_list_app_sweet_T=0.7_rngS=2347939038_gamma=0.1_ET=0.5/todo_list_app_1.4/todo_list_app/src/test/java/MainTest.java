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
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.getId());
        assertEquals("Buy groceries", task.getTitle());
        assertEquals(3, task.getPriority());
        assertEquals("2023-12-31", task.getDueIso());
        assertEquals("shopping,urgent", task.getTagsCsv());
        assertFalse(task.isCompleted());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.edit(id, "Buy groceries and cook dinner", 4, "2024-01-01", "cooking");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.getId());
        assertEquals("Buy groceries and cook dinner", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2024-01-01", task.getDueIso());
        assertEquals("cooking", task.getTagsCsv());
        assertFalse(task.isCompleted());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.isCompleted());
    }

    @Test
    public void testFilterTasksByCompleted() {
        int id1 = api.create("Task 1", 2, "2023-12-31");
        int id2 = api.create("Task 2", 3, "2024-01-01");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).getId());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).getId());
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task 1", 2, "2023-12-31", "work");
        api.create("Task 2", 3, "2024-01-01", "shopping");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work", workTasks.get(0).getTagsCsv());

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals("shopping", shoppingTasks.get(0).getTagsCsv());
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task 1", 1, "2023-12-31");
        api.create("Task 2", 3, "2024-01-01");
        api.create("Task 3", 5, "2024-01-02");

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task 1", 2, "2023-12-31");
        api.create("Task 2", 3, "2024-01-01");
        api.create("Task 3", 4, "2024-01-02");

        List<Main.TaskView> tasksBefore2024 = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, tasksBefore2024.size());

        List<Main.TaskView> tasksAfter2024 = api.list(null, null, null, null, null, "2024-01-02", null);
        assertEquals(1, tasksAfter2024.size());

        List<Main.TaskView> tasksBetween2023And2024 = api.list(null, null, null, null, "2024-01-01", "2023-12-31", null);
        assertEquals(2, tasksBetween2023And2024.size());
    }

    @Test
    public void testSortTasksDefaultComparator() {
        api.create("Task 1", 3, "2023-12-31");
        api.create("Task 2", 2, "2024-01-01");
        api.create("Task 3", 3, "2023-12-31");
        api.create("Task 4", 1, "2023-12-31");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task 4", tasks.get(0).getTitle()); // Priority 1
        assertEquals("Task 1", tasks.get(1).getTitle()); // Priority 3, earlier due date
        assertEquals("Task 3", tasks.get(2).getTitle()); // Priority 3, same due date, lower id
        assertEquals("Task 2", tasks.get(3).getTitle()); // Priority 2
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-12-31", "work");
        api.create("Task 2", 2, "2024-01-01", "shopping");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2023-12-31|false|work\n2|Task 2|2|2024-01-01|true|shopping", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2023-12-31");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "invalid-date");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }
}