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
        List<Main.TaskView> tasksWithPriority1to2 = api.list(null, 1, 2, null, null, null, null);

        assertEquals(2, tasksWithPriority3to5.size());
        assertEquals(0, tasksWithPriority1to2.size());

        assertTrue(tasksWithPriority3to5.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksWithPriority3to5.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testFilterByDueDateBounds() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 4, "2023-05-01", "tag2");

        List<Main.TaskView> tasksDueAfter20230430 = api.list(null, null, null, null, null, "2023-04-30", null);
        List<Main.TaskView> tasksDueBefore20230501 = api.list(null, null, null, null, "2023-05-01", null, null);

        assertEquals(2, tasksDueAfter20230430.size());
        assertEquals(2, tasksDueBefore20230501.size());

        assertTrue(tasksDueAfter20230430.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksDueAfter20230430.stream().anyMatch(task -> task.id == id2));

        assertTrue(tasksDueBefore20230501.stream().anyMatch(task -> task.id == id1));
        assertTrue(tasksDueBefore20230501.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    public void testDefaultSortOrder() {
        api.create("Task 3", 3, "2023-04-30", "tag3");
        api.create("Task 1", 5, "2023-04-30", "tag1");
        api.create("Task 2", 4, "2023-04-30", "tag2");
        api.create("Task 4", 4, null, "tag4");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, tasks.size());
        assertEquals("Task 4", tasks.get(0).title); // null dueDate should be last
        assertEquals("Task 1", tasks.get(1).title); // highest priority
        assertEquals("Task 2", tasks.get(2).title); // medium priority
        assertEquals("Task 3", tasks.get(3).title); // lowest priority
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task 1", 3, "2023-04-30", "tag1");
        int id2 = api.create("Task 2", 5, "2023-04-30", "tag2");
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task 1|3|2023-04-30|true|tag1\n" +
                                              "2|Task 2|5|2023-04-30|false|tag2");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testCustomSortSpec() {
        int id1 = api.create("Task 3", 3, "2023-04-30", "tag3");
        int id2 = api.create("Task 1", 5, "2023-04-30", "tag1");
        int id3 = api.create("Task 2", 4, "2023-04-30", "tag2");
        int id4 = api.create("Task 4", 4, null, "tag4");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, "priority asc, id asc");
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("1|Task 1|5|2023-04-30|false|tag1\n" +
                                              "2|Task 2|4|2023-04-30|false|tag2\n" +
                                              "3|Task 3|3|2023-04-30|false|tag3\n" +
                                              "4|Task 4|4|null|false|tag4");
        assertEquals(expectedSummary, summary);
    }
}