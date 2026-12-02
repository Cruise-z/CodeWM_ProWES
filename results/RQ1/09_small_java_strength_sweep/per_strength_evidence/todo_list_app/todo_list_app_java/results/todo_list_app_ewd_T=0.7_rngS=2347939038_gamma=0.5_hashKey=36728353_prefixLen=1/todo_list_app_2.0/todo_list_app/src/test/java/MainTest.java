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
        api.edit(taskId, "Buy food and groceries", 4, "2023-12-26", "shopping", "essential", "groceries");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy food and groceries", task.title);
        assertEquals(false, task.completed);
        assertEquals(4, task.priority);
        assertEquals("2023-12-26", task.dueIso);
        assertEquals("essential,groceries,shopping", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals(true, task.completed);
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, null, "home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasksCompleted = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasksCompleted.size());
        assertEquals(2, tasksCompleted.get(0).id);

        List<Main.TaskView> tasksNotCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksNotCompleted.size());
        assertEquals(1, tasksNotCompleted.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, null, "home");

        List<Main.TaskView> tasksWithTagShopping = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, tasksWithTagShopping.size());
        assertEquals(1, tasksWithTagShopping.get(0).id);

        List<Main.TaskView> tasksWithTagHome = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasksWithTagHome.size());
        assertEquals(2, tasksWithTagHome.get(0).id);

        List<Main.TaskView> tasksWithTagNone = api.list(null, null, null, "nonexistent", null, null, null);
        assertEquals(0, tasksWithTagNone.size());
    }

    @Test
    void testFilterByPriorityRange() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, null, "home");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority3to5.size());

        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasksWithPriority4to5.size());
        assertEquals(2, tasksWithPriority4to5.get(0).id);

        List<Main.TaskView> tasksWithPriorityBelow3 = api.list(null, null, 2, null, null, null, null);
        assertEquals(0, tasksWithPriorityBelow3.size());

        List<Main.TaskView> tasksWithPriorityAbove5 = api.list(null, 6, null, null, null, null, null);
        assertEquals(0, tasksWithPriorityAbove5.size());
    }

    @Test
    void testFilterByDueBounds() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, "2023-12-30", "home");

        List<Main.TaskView> tasksBeforeDec30 = api.list(null, null, null, null, "2023-12-30", null, null);
        assertEquals(2, tasksBeforeDec30.size());

        List<Main.TaskView> tasksOnOrAfterDec25 = api.list(null, null, null, null, null, "2023-12-25", null);
        assertEquals(2, tasksOnOrAfterDec25.size());

        List<Main.TaskView> tasksBetweenDec25AndDec30 = api.list(null, null, null, null, "2023-12-30", "2023-12-25", null);
        assertEquals(2, tasksBetweenDec25AndDec30.size());

        List<Main.TaskView> tasksOnDec30 = api.list(null, null, null, null, "2023-12-30", "2023-12-30", null);
        assertEquals(1, tasksOnDec30.size());
        assertEquals(2, tasksOnDec30.get(0).id);

        List<Main.TaskView> tasksWithNullDueDates = api.list(null, null, null, null, "2023-12-30", "2023-12-30", null);
        assertEquals(1, tasksOnDec30.size());

        List<Main.TaskView> tasksWithNullDueDatesOnly = api.list(null, null, null, null, null, null, null);
        tasksWithNullDueDatesOnly = tasksWithNullDueDatesOnly.stream()
            .filter(task -> task.dueIso == null)
            .collect(Collectors.toList());
        assertEquals(1, tasksWithNullDueDatesOnly.size());
        assertEquals(1, tasksWithNullDueDatesOnly.get(0).id);
    }

    @Test
    void testDefaultSorting() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, "2023-12-30", "home");
        int taskId3 = api.create("Read book", 4, "2023-12-25", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(3, tasks.get(0).id); // Priority 4, Due 2023-12-25
        assertEquals(1, tasks.get(1).id); // Priority 3, Due 2023-12-25
        assertEquals(2, tasks.get(2).id); // Priority 5, Due 2023-12-30
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        int taskId2 = api.create("Clean house", 5, "2023-12-30", "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Buy groceries|3|2023-12-25|false|essential,shopping\n" +
                                 "2|Clean house|5|2023-12-30|false|home";
        assertEquals(expectedSummary, summary);
    }
}