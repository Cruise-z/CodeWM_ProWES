import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(id1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(id2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-01-15", "OldTag");

        api.edit(id, "Updated Title", 4, "2024-02-15", "NewTag1", "NewTag2");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertFalse(task.completed);
        assertEquals("newtag1,newtag2", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("TaskToDelete", 1, "2024-01-20", "DeleteMe");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("CompleteMe", 3, "2024-01-25", "Complete");

        api.setCompleted(id, true);

        Main.TaskView task = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        int id1 = api.create("Task C", 2, "2024-02-01", "Filter");
        int id2 = api.create("Task D", 4, "2024-02-02", "Filter");

        api.setCompleted(id1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        api.create("Task E", 3, "2024-02-03", "Tag1", "Tag2");
        api.create("Task F", 5, "2024-02-04", "Tag2");

        List<Main.TaskView> tasksWithTag1 = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasksWithTag1.size());

        List<Main.TaskView> tasksWithTag2 = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(2, tasksWithTag2.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task G", 1, "2024-02-05");
        api.create("Task H", 3, "2024-02-06");
        api.create("Task I", 5, "2024-02-07");

        List<Main.TaskView> tasksWithPriority1to3 = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, tasksWithPriority1to3.size());

        List<Main.TaskView> tasksWithPriority4to5 = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasksWithPriority4to5.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task J", 2, "2024-02-08");
        api.create("Task K", 4, "2024-02-10");
        api.create("Task L", 5, "2024-02-12");

        List<Main.TaskView> tasksBetween0208And0211 = api.list(null, null, null, null, "2024-02-11", "2024-02-08", null);
        assertEquals(2, tasksBetween0208And0211.size());

        List<Main.TaskView> tasksOnOrAfter0210 = api.list(null, null, null, null, null, "2024-02-10", null);
        assertEquals(2, tasksOnOrAfter0210.size());

        List<Main.TaskView> tasksOnOrBefore0211 = api.list(null, null, null, null, "2024-02-11", null, null);
        assertEquals(3, tasksOnOrBefore0211.size());
    }

    @Test
    void testSorting() {
        api.create("Task M", 3, "2024-02-15");
        api.create("Task N", 2, "2024-02-15");
        api.create("Task O", 3, "2024-02-14");
        api.create("Task P", 4, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task O", tasks.get(0).title); // due 2024-02-14
        assertEquals("Task M", tasks.get(1).title); // due 2024-02-15, priority 3
        assertEquals("Task N", tasks.get(2).title); // due 2024-02-15, priority 2
        assertEquals("Task P", tasks.get(3).title); // due null
    }

    @Test
    void testSummarize() {
        int id1 = api.create("Summary Task 1", 2, "2024-02-16", "SumTag1");
        int id2 = api.create("Summary Task 2", 4, null, "SumTag2");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(String.format("%d|Summary Task 1|2|2024-02-16|false|sumtag1%n%d|Summary Task 2|4||false|sumtag2", id1, id2), summary);
    }

    @Test
    void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-17"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-02-17"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-02-17"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
    }
}