import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        assertNotNull(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-31", task.dueIso);
        assertEquals("home,shopping", task.tagsCsv);
    }

    @Test
    public void testCreateInvalidTask() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "shopping", "home");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-31", "shopping", "home");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "home");
        });
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");

        api.edit(taskId, "Buy groceries and cook dinner", 4, "2024-01-01", "shopping", "cooking");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView task = tasks.get(0);
        assertEquals("Buy groceries and cook dinner", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("cooking,shopping", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        int taskId2 = api.create("Clean house", 2, "2023-12-30", "home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(1, pendingTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
    }

    @Test
    public void testFilterByTag() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Clean house", 2, "2023-12-30", "home");
        api.create("Call mom", 1, "2023-12-29", "personal");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals(1, shoppingTasks.get(0).id);

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
        assertEquals(3, personalTasks.get(0).id);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Clean house", 2, "2023-12-30", "home");
        api.create("Call mom", 1, "2023-12-29", "personal");

        List<Main.TaskView> highPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(1, highPriorityTasks.get(0).id);

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 2, 2, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());
        assertEquals(2, mediumPriorityTasks.get(0).id);

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(3, lowPriorityTasks.get(0).id);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Clean house", 2, "2023-12-30", "home");
        api.create("Call mom", 1, "2023-12-29", "personal");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-30", "2023-12-30", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals(2, tasksBetweenDates.get(0).id);

        List<Main.TaskView> tasksBeforeDate = api.list(null, null, null, null, "2023-12-30", null, null);
        assertEquals(2, tasksBeforeDate.size());

        List<Main.TaskView> tasksAfterDate = api.list(null, null, null, null, null, "2023-12-30", null);
        assertEquals(2, tasksAfterDate.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Clean house", 2, "2023-12-30", "home");
        api.create("Call mom", 1, "2023-12-29", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(3, tasks.get(0).id);
        assertEquals(2, tasks.get(1).id);
        assertEquals(1, tasks.get(2).id);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "home");
        api.create("Clean house", 2, "2023-12-30", "home");
        api.create("Call mom", 1, "2023-12-29", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "3|Buy groceries|3|2023-12-31|false|home,shopping\n" +
                                 "2|Clean house|2|2023-12-30|false|home\n" +
                                 "1|Call mom|1|2023-12-29|false|personal";

        assertEquals(expectedSummary, summary);
    }
}