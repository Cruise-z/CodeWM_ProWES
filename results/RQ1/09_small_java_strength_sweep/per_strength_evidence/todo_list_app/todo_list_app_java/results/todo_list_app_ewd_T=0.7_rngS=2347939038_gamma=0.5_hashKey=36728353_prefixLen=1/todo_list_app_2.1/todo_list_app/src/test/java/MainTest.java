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
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-12-25"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Task 1", 5, "2023-12-31", "work");
        api.edit(taskId, "Updated Task 1", 4, "2023-12-30", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task 1", task.title);
        assertEquals(false, task.completed);
        assertEquals(4, task.priority);
        assertEquals("2023-12-30", task.dueIso);
        assertEquals("updated", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task 2", 3, null, "cleanup");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testSetTaskCompleted() {
        int taskId = api.create("Task 3", 2, "2023-12-01", "personal");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(true, task.completed);
    }

    @Test
    void testListTasksWithFilters() {
        api.create("Task 4", 5, "2023-12-01", "shopping", "urgent");
        api.create("Task 5", 3, null, "shopping");
        api.create("Task 6", 4, "2023-12-02", "work");
        api.setCompleted(2, true);

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(2, tasksByTag.size());

        List<Main.TaskView> tasksByPriorityRange = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksByPriorityRange.size());

        List<Main.TaskView> tasksByDueBounds = api.list(null, null, null, null, "2023-12-01", "2023-12-02", null);
        assertEquals(2, tasksByDueBounds.size());

        List<Main.TaskView> tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasksByCompleted.size());
    }

    @Test
    void testDefaultSorting() {
        LocalDate dueDate1 = LocalDate.of(2023, 12, 01);
        LocalDate dueDate2 = LocalDate.of(2023, 12, 02);
        LocalDate dueDate3 = LocalDate.of(2023, 12, 03);

        int taskId1 = api.create("Task 7", 3, dueDate1.toString(), "tag1");
        int taskId2 = api.create("Task 8", 5, dueDate2.toString(), "tag2");
        int taskId3 = api.create("Task 9", 4, dueDate1.toString(), "tag3");
        int taskId4 = api.create("Task 10", 3, dueDate3.toString(), "tag4");
        int taskId5 = api.create("Task 11", 3, null, "tag5"); // No due date

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        assertEquals(taskId3, tasks.get(0).id); // Priority 4, due 2023-12-01
        assertEquals(taskId1, tasks.get(1).id); // Priority 3, due 2023-12-01
        assertEquals(taskId2, tasks.get(2).id); // Priority 5, due 2023-12-02
        assertEquals(taskId4, tasks.get(3).id); // Priority 3, due 2023-12-03
        assertEquals(taskId5, tasks.get(4).id); // Priority 3, no due date (should come last)
    }

    @Test
    void testSummarize() {
        int taskId1 = api.create("Task 12", 3, "2023-12-01", "shopping", "urgent");
        int taskId2 = api.create("Task 13", 5, null, "shopping");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
            "1|Task 12|3|2023-12-01|false|shopping,urgent",
            "2|Task 13|5|null|true|shopping"
        );

        assertEquals(expectedSummary, summary);
    }
}