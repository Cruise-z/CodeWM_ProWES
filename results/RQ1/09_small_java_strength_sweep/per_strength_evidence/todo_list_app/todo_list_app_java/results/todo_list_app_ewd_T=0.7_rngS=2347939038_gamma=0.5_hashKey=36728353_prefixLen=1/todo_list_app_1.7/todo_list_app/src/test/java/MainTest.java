import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateValidTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.getId());
        assertEquals("Buy groceries", task.getTitle());
        assertEquals(false, task.isCompleted());
        assertEquals(3, task.getPriority());
        assertEquals("2023-12-25", task.getDueIso());
        assertEquals("essential,shopping", task.getTagsCsv());
    }

    @Test
    void testCreateInvalidTask() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-25", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-12-25", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "shopping"));
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        api.edit(taskId, "Buy food and groceries", 5, "2023-12-31", "shopping", "food");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Buy food and groceries", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals("2023-12-31", task.getDueIso());
        assertEquals("food,shopping", task.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetTaskCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.isCompleted());
    }

    @Test
    void testListTasksByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        int taskId2 = api.create("Clean house", 5, null, "home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).getId());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(1, pendingTasks.get(0).getId());
    }

    @Test
    void testListTasksByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, null, "home");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertEquals(taskId1, shoppingTasks.get(0).getId());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).getId());
    }

    @Test
    void testListTasksByPriorityRange() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        int taskId2 = api.create("Clean house", 5, null, "home");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(taskId2, highPriorityTasks.get(0).getId());

        List<Main.TaskView> mediumLowPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, mediumLowPriorityTasks.size());
        assertEquals(taskId1, mediumLowPriorityTasks.get(0).getId());
    }

    @Test
    void testListTasksByDueBounds() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        int taskId2 = api.create("Clean house", 5, "2023-12-30", "home");

        List<Main.TaskView> tasksInDecember = api.list(null, null, null, null, "2023-12-31", "2023-12-01", null);
        assertEquals(2, tasksInDecember.size());

        List<Main.TaskView> tasksBeforeChristmas = api.list(null, null, null, null, "2023-12-24", null, null);
        assertEquals(1, tasksBeforeChristmas.size());
        assertEquals(taskId1, tasksBeforeChristmas.get(0).getId());

        List<Main.TaskView> tasksAfterNewYear = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(0, tasksAfterNewYear.size());
    }

    @Test
    void testDefaultSorting() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping");
        int taskId2 = api.create("Clean house", 5, null, "home");
        int taskId3 = api.create("Finish homework", 3, "2023-12-30", "school");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(taskId2, tasks.get(0).getId()); // null due date first
        assertEquals(taskId1, tasks.get(1).getId()); // 2023-12-25
        assertEquals(taskId3, tasks.get(2).getId()); // 2023-12-30
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "2|Clean house|5|null|false|home\n1|Buy groceries|3|2023-12-25|false|essential,shopping";
        assertEquals(expectedSummary, summary);
    }
}