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
        api.reset();
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "New Title", 4, "2023-01-02"));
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
    public void testCreateTaskWithInvalidPriority() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 6, "2023-01-01", "tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 0, "2023-01-01", "tag1"));
    }

    @Test
    public void testCreateTaskWithInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2023-01-01", "tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-01-01", "tag1"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2023-01-01", "tag1"));
    }

    @Test
    public void testCreateTaskWithInvalidDueDate() {
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 1", 3, "invalid-date", "tag1"));
        int taskId = api.create("Task 1", 3, null, "tag1");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertNull(tasks.get(0).dueIso);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        api.edit(taskId, "Updated Task 1", 4, "2023-01-02", "updatedTag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task 1", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2023-01-02", tasks.get(0).dueIso);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "New Title", 4, "2023-01-02"));
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task 1", 3, "2023-01-01", "tag1");
        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).completed);

        api.setCompleted(taskId, false);
        tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, null, "tag2");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1", incompleteTasks.get(0).title);

        assertEquals(1, completeTasks.size());
        assertEquals("Task 2", completeTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int taskId2 = api.create("Task 2", 5, null, "tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);

        assertEquals(1, tasksWithTag1.size());
        assertEquals("Task 1", tasksWithTag1.get(0).title);

        assertEquals(2, tasksWithTag2.size());
        assertTrue(tasksWithTag2.stream().map(t -> t.id).collect(Collectors.toList()).containsAll(Arrays.asList(taskId1, taskId2)));
    }

    @Test
    public void testFilterByPriorityRange() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, null, "tag2");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);

        assertEquals(2, tasksWithPriority3to5.size());
        assertTrue(tasksWithPriority3to5.stream().map(t -> t.id).collect(Collectors.toList()).containsAll(Arrays.asList(taskId1, taskId2)));

        assertEquals(1, tasksWithPriority4to5.size());
        assertEquals("Task 2", tasksWithPriority4to5.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-01-02", "tag2");

        List<Main.TaskView> tasksBefore20230102 = api.list(null, null, null, null, "2023-01-02", null, null);
        List<Main.TaskView> tasksAfter20230101 = api.list(null, null, null, null, null, "2023-01-01", null);

        assertEquals(2, tasksBefore20230102.size());
        assertTrue(tasksBefore20230102.stream().map(t -> t.id).collect(Collectors.toList()).containsAll(Arrays.asList(taskId1, taskId2)));

        assertEquals(2, tasksAfter20230101.size());
        assertTrue(tasksAfter20230101.stream().map(t -> t.id).collect(Collectors.toList()).containsAll(Arrays.asList(taskId1, taskId2)));

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-01-02", "2023-01-02", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals("Task 2", tasksBetweenDates.get(0).title);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1");
        int taskId2 = api.create("Task 2", 5, "2023-01-01", "tag2");
        int taskId3 = api.create("Task 3", 5, null, "tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).title); // null dueDate first
        assertEquals("Task 1", tasks.get(1).title); // lower priority than Task 2
        assertEquals("Task 2", tasks.get(2).title); // higher priority than Task 1
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("Task 1", 3, "2023-01-01", "tag1", "tag2");
        int taskId2 = api.create("Task 2", 5, null, "tag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task 1|3|2023-01-01|false|tag1,tag2%n%d|Task 2|5|null|false|tag2",
                taskId1, taskId2);

        assertEquals(expectedSummary, summary.trim());
    }
}