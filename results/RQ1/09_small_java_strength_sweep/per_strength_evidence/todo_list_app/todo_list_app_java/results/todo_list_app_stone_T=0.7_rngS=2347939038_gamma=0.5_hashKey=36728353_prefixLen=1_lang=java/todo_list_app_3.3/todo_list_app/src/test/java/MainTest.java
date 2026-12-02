import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        int id = api.create("Task 1", 3, "2023-04-30", "tag1");
        api.reset();
        assertEquals(0, api.list(null, null, null, null, null, null, null).size());
    }

    @Test
    public void testCreateValidTask() {
        int id = api.create("Task 1", 3, "2023-04-30", "tag1");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-04-30", tasks.get(0).dueIso);
        assertEquals("tag1", tasks.get(0).tagsCsv);
    }

    @Test
    public void testCreateTaskWithInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-04-30", "tag1");
        });
    }

    @Test
    public void testCreateTaskWithInvalidPriority() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2023-04-30", "tag1");
        });
    }

    @Test
    public void testCreateTaskWithInvalidDueDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "2023-04-3", "tag1");
        });
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task 1", 3, "2023-04-30", "tag1");
        api.edit(id, "Task 1 Edited", 5, "2023-05-01", "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1 Edited", tasks.get(0).title);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-05-01", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task 1", 3, "2023-04-30", "tag1");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task 1", 3, "2023-04-30", "tag1");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 4, "2023-04-30", "tag2");
        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);

        assertEquals(1, completedTasks.size());
        assertEquals(1, pendingTasks.size());

        assertEquals("Task 1", completedTasks.get(0).title);
        assertEquals("Task 2", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 4, "2023-04-30", "tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);

        assertEquals(1, tasksWithTag1.size());
        assertEquals(1, tasksWithTag2.size());

        assertEquals("Task 1", tasksWithTag1.get(0).title);
        assertEquals("Task 2", tasksWithTag2.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-30", "tag2");

        List<Main.TaskView> tasksWithPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);

        assertEquals(2, tasksWithPriority3to5.size());
        assertEquals(1, tasksWithPriority4to5.size());

        assertTrue(tasksWithPriority3to5.stream().anyMatch(task -> "Task 1".equals(task.title)));
        assertTrue(tasksWithPriority3to5.stream().anyMatch(task -> "Task 2".equals(task.title)));

        assertTrue(tasksWithPriority4to5.stream().anyMatch(task -> "Task 2".equals(task.title)));
    }

    @Test
    public void testFilterByDueDateBounds() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 4, "2023-05-01", "tag2");

        List<Main.TaskView> tasksOnOrAfterApril30 = api.list(null, null, null, null, "2023-04-30", null, null);
        List<Main.TaskView> tasksOnOrBeforeApril30 = api.list(null, null, null, null, null, "2023-04-30", null);

        assertEquals(2, tasksOnOrAfterApril30.size());
        assertEquals(1, tasksOnOrBeforeApril30.size());

        assertTrue(tasksOnOrAfterApril30.stream().anyMatch(task -> "Task 1".equals(task.title)));
        assertTrue(tasksOnOrAfterApril30.stream().anyMatch(task -> "Task 2".equals(task.title)));

        assertTrue(tasksOnOrBeforeApril30.stream().anyMatch(task -> "Task 1".equals(task.title)));
    }

    @Test
    public void testSortingDefaultOrder() {
        int id1 = api.create("Task 3", 3, "2023-04-30", "tag3");
        int id2 = api.create("Task 2", 5, null, "tag2");
        int id3 = api.create("Task 1", 3, "2023-04-29", "tag1");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);
        assertEquals("Task 3", tasks.get(1).title);
        assertEquals("Task 2", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 5, null, "tag2");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task 1|3|2023-04-30|false|tag1\n" +
                                               "2|Task 2|5||false|tag2");
        assertEquals(expectedSummary, summary);
    }
}