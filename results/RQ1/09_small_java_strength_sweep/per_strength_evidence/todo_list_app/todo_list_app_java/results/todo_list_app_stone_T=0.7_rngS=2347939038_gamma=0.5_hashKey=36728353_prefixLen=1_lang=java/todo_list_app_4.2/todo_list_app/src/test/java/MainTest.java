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
        api = new Main.API(); // Instantiate API for test cases
    }

    @Test
    public void testReset() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        assertEquals(1, taskId);

        api.reset();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task 1 Updated", 4, "2023-01-02");
        });

        assertEquals("Task not found with id: 1", exception.getMessage());
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.getId());
        assertEquals("Task 1", task.getTitle());
        assertFalse(task.isCompleted());
        assertEquals(3, task.getPriority());
        assertEquals("2023-01-01", task.getDueIso());
        assertEquals("tag1,tag2", task.getTagsCsv());
    }

    @Test
    public void testCreateInvalidTask() {
        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 2", 6, "2023-01-02");
        });

        // Empty title
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-01-02");
        });

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "2023-01-32");
        });

        // Valid creation after invalid attempts
        int taskId = api.create("Task 4", 3, "2023-01-04");
        assertEquals(1, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task 5", 3, "2023-01-05", "oldTag");
        assertEquals(1, taskId);

        api.edit(taskId, "Task 5 Updated", 5, "2023-01-06", "newTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task 5 Updated", task.getTitle());
        assertEquals(5, task.getPriority());
        assertEquals("2023-01-06", task.getDueIso());
        assertEquals("newtag", task.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task 6", 3, "2023-01-07");
        assertEquals(1, taskId);

        List<Main.TaskView> tasksBefore = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksBefore.size());

        api.delete(taskId);
        List<Main.TaskView> tasksAfter = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasksAfter.size());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(taskId);
        });

        assertEquals("Task not found with id: 1", exception.getMessage());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 7", 3, "2023-01-07");
        assertEquals(1, taskId);

        List<Main.TaskView> tasksBefore = api.list(null, null, null, null, null, null, null);
        assertFalse(tasksBefore.get(0).isCompleted());

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasksAfter = api.list(null, null, null, null, null, null, null);
        assertTrue(tasksAfter.get(0).isCompleted());

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(taskId + 1, false);
        });

        assertEquals("Task not found with id: 2", exception.getMessage());
    }

    @Test
    public void testFilterTasks() {
        int taskId1 = api.create("Task 8", 3, "2023-01-09", "tagA");
        int taskId2 = api.create("Task 9", 5, "2023-01-09", "tagB");
        int taskId3 = api.create("Task 10", 3, "2023-01-09");

        List<Main.TaskView> tasksByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasksByCompleted.size());

        List<Main.TaskView> tasksByTag = api.list(null, null, null, "tagA", null, null, null);
        assertEquals(1, tasksByTag.size());

        List<Main.TaskView> tasksByPriority = api.list(null, 3, 3, null, null, null, null);
        assertEquals(2, tasksByPriority.size());

        List<Main.TaskView> tasksByDate = api.list(null, null, null, null, "2023-01-09", null, null);
        assertEquals(3, tasksByDate.size());

        List<Main.TaskView> tasksByDateBounds = api.list(null, null, null, null, "2023-01-09", "2023-01-09", null);
        assertEquals(3, tasksByDateBounds.size());

        List<Main.TaskView> tasksByAll = api.list(null, 3, 5, "tagA", null, null, null);
        assertEquals(1, tasksByAll.size());

        List<Main.TaskView> tasksNone = api.list(null, 5, 5, "tagX", null, null, null);
        assertEquals(0, tasksNone.size());

        List<Main.TaskView> tasksWithNulls = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksWithNulls.size());

        List<Main.TaskView> tasksWithNullTag = api.list(null, null, null, "", null, null, null);
        assertEquals(3, tasksWithNullTag.size());

        List<Main.TaskView> tasksWithNullPriorityRange = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksWithNullPriorityRange.size());

        List<Main.TaskView> tasksWithNullDateBounds = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksWithNullDateBounds.size());

        List<Main.TaskView> tasksWithNullSortSpec = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksWithNullSortSpec.size());

        List<Main.TaskView> tasksWithEmptySortSpec = api.list(null, null, null, null, null, null, "");
        assertEquals(3, tasksWithEmptySortSpec.size());

        List<Main.TaskView> tasksWithDefaultSortSpec = api.list(null, null, null, null, null, null, "dueDate,priority,-id");
        assertEquals(3, tasksWithDefaultSortSpec.size());

        List<Main.TaskView> tasksWithInvalidSortSpec = api.list(null, null, null, null, null, null, "dueDate,unknownField,-id");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.list(null, null, null, null, null, null, "dueDate,unknownField,-id");
        });

        assertEquals("Invalid sortSpec: dueDate,unknownField,-id", exception.getMessage());
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task 11", 3, "2023-01-09", "tagA", "tagB");
        int taskId2 = api.create("Task 12", 5, "2023-01-09", "tagB", "tagC");
        int taskId3 = api.create("Task 13", 3, null, "tagA");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, "dueDate,priority,-id");
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "3|Task 13|3|null|false|taga\n" +
            "2|Task 12|5|2023-01-09|false|tagb,tagc\n" +
            "1|Task 11|3|2023-01-09|false|taga,tagb";

        assertEquals(expectedSummary, summary);
    }
}