import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task 1", 3, "2023-12-01", "Tag1", "Tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(1, taskId);
        assertEquals("Task 1", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-12-01", tasks.get(0).dueIso);
        assertEquals("tag1,tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.edit(taskId, "Updated Task 1", 5, "2023-12-02", "Tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task 1", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-12-02", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2023-12-01", "Tag1");
        int taskId2 = api.create("Task 2", 5, null, "Tag2");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task 1", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.create("Task 2", 5, null, "Tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());
        assertEquals("Task 1", tasksWithTag1.get(0).title);

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, tasksWithTag2.size());
        assertEquals("Task 2", tasksWithTag2.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.create("Task 2", 5, null, "Tag2");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority3to5.size());

        List<Main.TaskView> tasksWithPriority3 = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, tasksWithPriority3.size());
        assertEquals("Task 1", tasksWithPriority3.get(0).title);

        List<Main.TaskView> tasksWithPriority5 = api.list(null, 5, 5, null, null, null, null);
        assertEquals(1, tasksWithPriority5.size());
        assertEquals("Task 2", tasksWithPriority5.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.create("Task 2", 5, "2023-12-02", "Tag2");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-12-02", "2023-12-01", null);
        assertEquals(2, tasksBetweenDates.size());

        List<Main.TaskView> tasksOnOrBeforeDec2 = api.list(null, null, null, null, "2023-12-02", null, null);
        assertEquals(2, tasksOnOrBeforeDec2.size());

        List<Main.TaskView> tasksOnOrAfterDec2 = api.list(null, null, null, null, null, "2023-12-02", null);
        assertEquals(2, tasksOnOrAfterDec2.size());

        List<Main.TaskView> tasksOnSpecificDate = api.list(null, null, null, null, "2023-12-01", "2023-12-01", null);
        assertEquals(1, tasksOnSpecificDate.size());
        assertEquals("Task 1", tasksOnSpecificDate.get(0).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task 1", 3, "2023-12-01", "Tag1");
        api.setCompleted(taskId1, true);
        int taskId2 = api.create("Task 2", 5, null, "Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task 1|3|2023-12-01|true|tag1\n%d|Task 2|5|null|false|tag2", taskId2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", 3, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 0, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 6, "2023-12-01"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task 1", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Task 999", 3, "2023-12-01")); // Non-existent ID
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task 3", 3, "2023-12-03", "Tag3");
        api.create("Task 2", 5, "2023-12-02", "Tag2");
        api.create("Task 1", 3, null, "Tag1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 1", tasks.get(0).title); // Null due date comes first
        assertEquals("Task 2", tasks.get(1).title); // Higher priority comes next
        assertEquals("Task 3", tasks.get(2).title); // Lower id comes last
    }
}