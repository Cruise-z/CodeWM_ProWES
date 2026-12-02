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
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(false, task.completed);
        assertEquals(3, task.priority);
        assertEquals("2023-12-25", task.dueIso);
        assertEquals("essential,shopping", task.tagsCsv);
    }

    @Test
    void testCreateInvalidTask() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-25", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 0, "2023-12-25", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 6, "2023-12-25", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 3, "invalid-date", "shopping"));
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.edit(taskId, "Buy groceries and cook dinner", 5, "2023-12-26", "shopping", "cooking");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries and cook dinner", task.title);
        assertEquals(false, task.completed);
        assertEquals(5, task.priority);
        assertEquals("2023-12-26", task.dueIso);
        assertEquals("cooking,shopping", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.delete(taskId);
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetTaskCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.setCompleted(taskId, true);
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    void testFilterTasksByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(1, pendingTasks.get(0).id);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
    }

    @Test
    void testFilterTasksByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId3 = api.create("Buy groceries", 3, "2023-12-25", "cooking", "essential");

        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(2, shoppingTasks.size());

        List<Main.TaskView> cookingTasks = api.list(null, null, null, "cooking", null, null, null);
        assertEquals(1, cookingTasks.size());
        assertEquals(3, cookingTasks.get(0).id);
    }

    @Test
    void testFilterTasksByPriorityRange() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Buy groceries", 5, "2023-12-25", "shopping", "essential");
        int taskId3 = api.create("Buy groceries", 1, "2023-12-25", "shopping", "essential");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(2, highPriorityTasks.get(0).id);

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals(3, lowPriorityTasks.get(0).id);

        List<Main.TaskView> midPriorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, midPriorityTasks.size());
        assertEquals(1, midPriorityTasks.get(0).id);
    }

    @Test
    void testFilterTasksByDueBounds() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Buy groceries", 3, "2023-12-26", "shopping", "essential");
        int taskId3 = api.create("Buy groceries", 3, "2023-12-24", "shopping", "essential");

        List<Main.TaskView> tasksBefore25 = api.list(null, null, null, null, "2023-12-25", null, null);
        assertEquals(2, tasksBefore25.size());

        List<Main.TaskView> tasksAfter25 = api.list(null, null, null, null, null, "2023-12-25", null);
        assertEquals(2, tasksAfter25.size());

        List<Main.TaskView> tasksBetween24And26 = api.list(null, null, null, null, "2023-12-26", "2023-12-24", null);
        assertEquals(3, tasksBetween24And26.size());
    }

    @Test
    void testSortTasks() {
        int taskId1 = api.create("Task 1", 3, "2023-12-26", "tag1", "tag2");
        int taskId2 = api.create("Task 2", 5, null, "tag1");
        int taskId3 = api.create("Task 3", 3, "2023-12-25", "tag2");
        int taskId4 = api.create("Task 4", 4, "2023-12-25", "tag1", "tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals(3, tasks.get(0).id); // Due date 2023-12-25
        assertEquals(4, tasks.get(1).id); // Due date 2023-12-25
        assertEquals(1, tasks.get(2).id); // Due date 2023-12-26
        assertEquals(2, tasks.get(3).id); // No due date

        assertEquals(4, tasks.get(0).priority); // Priority 4
        assertEquals(3, tasks.get(1).priority); // Priority 3
        assertEquals(3, tasks.get(2).priority); // Priority 3
        assertEquals(5, tasks.get(3).priority); // Priority 5

        assertEquals(3, tasks.get(0).id); // ID 3
        assertEquals(4, tasks.get(1).id); // ID 4
        assertEquals(1, tasks.get(2).id); // ID 1
        assertEquals(2, tasks.get(3).id); // ID 2
    }

    @Test
    void testSummarizeTasks() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Buy groceries", 5, "2023-12-25", "shopping", "essential");
        int taskId3 = api.create("Buy groceries", 1, "2023-12-25", "shopping", "essential");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "3|Buy groceries|3|2023-12-25|false|essential,shopping\n" +
            "2|Buy groceries|5|2023-12-25|true|essential,shopping\n" +
            "1|Buy groceries|1|2023-12-25|false|essential,shopping";
        assertEquals(expectedSummary, summary);
    }
}