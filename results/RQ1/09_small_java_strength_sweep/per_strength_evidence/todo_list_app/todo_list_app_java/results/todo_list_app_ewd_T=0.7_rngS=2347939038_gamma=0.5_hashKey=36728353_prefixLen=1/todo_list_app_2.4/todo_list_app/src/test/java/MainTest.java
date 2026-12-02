import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
    public void testReset() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        assertFalse(api.list(null, null, null, null, null, null, null).isEmpty());
        api.reset();
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testCreateValidTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-01-01", tasks.get(0).dueIso);
        assertEquals("tag1,tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testCreateInvalidTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-01-01", "tag1"); // Blank title
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 0, "2023-01-01", "tag1"); // Invalid priority
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        api.edit(taskId, "Task 2", 5, "2023-02-01", "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 2", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-02-01", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        assertFalse(api.list(null, null, null, null, null, null, null).isEmpty());
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed);
        api.setCompleted(taskId, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-02-01", "tag2");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterTasksByTag() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int taskId2 = api.create("Task 2", 5, "2023-02-01", "tag3");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(1, tasksWithTag2.size());

        List<Main.TaskView> tasksWithTag3 = api.list(null, null, null, "tag3", null, null, null);
        assertEquals(1, tasksWithTag3.size());

        List<Main.TaskView> tasksWithNonexistentTag = api.list(null, null, null, "tag4", null, null, null);
        assertEquals(0, tasksWithNonexistentTag.size());
    }

    @Test
    public void testFilterTasksByPriority() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-02-01", "tag2");

        List<Main.TaskView> tasksWithMinPriority3 = api.list(null, 3, null, null, null, null, null);
        assertEquals(2, tasksWithMinPriority3.size());

        List<Main.TaskView> tasksWithMaxPriority4 = api.list(null, null, 4, null, null, null, null);
        assertEquals(1, tasksWithMaxPriority4.size());

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasksWithPriority3to5.size());
    }

    @Test
    public void testFilterTasksByDueDate() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-02-01", "tag2");

        List<Main.TaskView> tasksDueBeforeFeb1 = api.list(null, null, null, null, "2023-02-01", null, null);
        assertEquals(2, tasksDueBeforeFeb1.size());

        List<Main.TaskView> tasksDueAfterJan15 = api.list(null, null, null, null, null, "2023-01-15", null);
        assertEquals(2, tasksDueAfterJan15.size());

        List<Main.TaskView> tasksDueBetweenJan15AndFeb1 = api.list(null, null, null, null, "2023-02-01", "2023-01-15", null);
        assertEquals(2, tasksDueBetweenJan15AndFeb1.size());

        List<Main.TaskView> tasksDueAfterJan31 = api.list(null, null, null, null, null, "2023-01-31", null);
        assertEquals(1, tasksDueAfterJan31.size());

        List<Main.TaskView> tasksDueBeforeDec31 = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(2, tasksDueBeforeDec31.size());
    }

    @Test
    public void testSortTasksDefaultOrder() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-01-01", "tag2");
        int taskId3 = api.create("Task 3", 5, "2023-01-01", "tag3");
        int taskId4 = api.create("Task 4", 4, null, "tag4");
        int taskId5 = api.create("Task 5", 4, null, "tag5");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        List<Integer> expectedOrder = Arrays.asList(taskId2, taskId3, taskId1, taskId4, taskId5);
        List<Integer> actualOrder = tasks.stream().map(task -> task.id).collect(Collectors.toList());

        assertEquals(expectedOrder, actualOrder);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int taskId2 = api.create("Task 2", 5, "2023-02-01", "tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task 1|3|2023-01-01|false|tag1,tag2%n%d|Task 2|5|2023-02-01|false|tag3", taskId1, taskId2).stripTrailing();
        assertEquals(expectedSummary, summary);
    }
}