import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Instantiate the API
    }

    @Test
    public void testReset() {
        int taskId = api.create("Task 1", 3, "2023-01-01");
        api.reset();
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "Tag1", "Tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-01-01", tasks.get(0).dueIso);
        assertEquals("tag1,tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testCreateInvalidTask() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-01-01"); // Title is null
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 2", 6, "2023-01-01"); // Priority out of range
        });

        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "invalid-date"); // Invalid date format
        });
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "Tag1", "Tag2");
        api.edit(taskId, "Edited Task", 5, "2023-02-01", "Tag3", "Tag4");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Edited Task", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-02-01", tasks.get(0).dueIso);
        assertEquals("tag3,tag4", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01");
        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 1", 3, "2023-01-01");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 3, "2023-01-02");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());
        assertEquals("Task 2", completedTasks.get(0).title);
        assertEquals("Task 1", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "Tag1");
        int taskId2 = api.create("Task 2", 3, "2023-01-02", "Tag2");
        int taskId3 = api.create("Task 3", 3, "2023-01-03", "Tag1", "Tag3");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);

        assertEquals(2, tasksWithTag1.size());
        assertEquals("Task 1", tasksWithTag1.get(0).title);
        assertEquals("Task 3", tasksWithTag1.get(1).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Task 1", 1, "2023-01-01");
        int taskId2 = api.create("Task 2", 3, "2023-01-02");
        int taskId3 = api.create("Task 3", 5, "2023-01-03");

        List<Main.TaskView> tasksWithPriorityBetween2And4 = api.list(null, 2, 4, null, null, null, null);

        assertEquals(1, tasksWithPriorityBetween2And4.size());
        assertEquals("Task 2", tasksWithPriorityBetween2And4.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01");
        int taskId2 = api.create("Task 2", 3, "2023-01-02");
        int taskId3 = api.create("Task 3", 3, "2023-01-03");

        List<Main.TaskView> tasksDueBetween01And02 = api.list(null, null, null, null, "2023-01-02", "2023-01-02", null);

        assertEquals(1, tasksDueBetween01And02.size());
        assertEquals("Task 2", tasksDueBetween01And02.get(0).title);
    }

    @Test
    public void testSortingDefaultOrder() {
        api.create("Task 3", 3, "2023-01-03", "Tag3");
        api.create("Task 1", 3, "2023-01-01", "Tag1");
        api.create("Task 4", 4, "2023-01-03", "Tag4");
        api.create("Task 2", 3, "2023-01-02", "Tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task 1", tasks.get(0).title);
        assertEquals("Task 2", tasks.get(1).title);
        assertEquals("Task 3", tasks.get(2).title);
        assertEquals("Task 4", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "Tag1");
        int taskId2 = api.create("Task 2", 3, "2023-01-02", "Tag2");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task 1|3|2023-01-01||tag1\n" +
                                               "2|Task 2|3|2023-01-02|done|tag2");
        assertEquals(expectedSummary, summary);
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: Expected true but got false");
        }
    }
}