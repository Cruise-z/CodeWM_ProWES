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
    void testCreateValidTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task B", 6, null);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    void testEditTask() {
        int id = api.create("Initial Title", 2, "2024-02-01", "Personal");
        api.edit(id, "Updated Title", 4, "2024-02-02", "Updated Tag");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-02", task.dueIso);
        assertEquals("personal,updated tag", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int id = api.create("Task C", 1, null);
        api.delete(id);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int id = api.create("Task D", 5, "2024-03-01");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        api.create("Task E", 2, "2024-04-01");
        api.create("Task F", 3, "2024-04-02");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    void testFilterByTag() {
        api.create("Task G", 2, "2024-05-01", "Home");
        api.create("Task H", 3, "2024-05-02", "Work");
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task I", 2, "2024-06-01");
        api.create("Task J", 4, "2024-06-02");
        List<Main.TaskView> priority2to4 = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2to4.size());

        List<Main.TaskView> priority4 = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, priority4.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task K", 2, "2024-07-01");
        api.create("Task L", 3, "2024-07-02");
        List<Main.TaskView> withinBounds = api.list(null, null, null, null, "2024-07-02", "2024-07-01", null);
        assertEquals(2, withinBounds.size());

        List<Main.TaskView> afterDate = api.list(null, null, null, null, null, "2024-07-02", null);
        assertEquals(1, afterDate.size());

        List<Main.TaskView> beforeDate = api.list(null, null, null, null, "2024-07-01", null, null);
        assertEquals(1, beforeDate.size());
    }

    @Test
    void testSortDefault() {
        api.create("Task M", 2, "2024-08-02");
        api.create("Task N", 3, "2024-08-01");
        api.create("Task O", 2, "2024-08-02"); // Should come after due to higher id
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-08-01", tasks.get(0).dueIso);
        assertEquals("2024-08-02", tasks.get(1).dueIso);
        assertEquals("2024-08-02", tasks.get(2).dueIso);
        assertTrue(tasks.get(0).id < tasks.get(1).id);
        assertTrue(tasks.get(1).id < tasks.get(2).id);
    }

    @Test
    void testSummarize() {
        api.create("Task P", 2, "2024-09-01", "School");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task P|2|2024-09-01|false|school", summary);
    }
}