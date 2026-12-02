import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertFalse(taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 4, "2024-02-15", "Shopping");

        api.edit(taskId, "Updated Task C", 1, "2024-02-16", "Personal");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2024-02-16", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("personal", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 5, null, "Travel");

        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 2, "2024-03-20", "Gym");

        api.setCompleted(taskId, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        api.create("Task F", 3, "2024-03-25", "Work", "Important");
        api.create("Task G", 5, "2024-03-26", "Home");
        api.create("Task H", 1, "2024-03-26", "Gym");
        api.create("Task I", 2, null, "Shopping", "Personal");

        List<Main.TaskView> filteredAndSortedTasks = api.list(false, 1, 5, "work", "2024-03-26", "2024-03-25", null);

        assertEquals(2, filteredAndSortedTasks.size());

        Main.TaskView taskH = filteredAndSortedTasks.get(0);
        assertEquals(3, taskH.id);
        assertEquals("Task F", taskH.title);

        Main.TaskView taskG = filteredAndSortedTasks.get(1);
        assertEquals(2, taskG.id);
        assertEquals("Task G", taskG.title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task J", 5, "2024-04-01", "Travel");
        api.create("Task K", 1, null, "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task K|1||false|work\n2|Task J|5|2024-04-01|false|travel", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 0, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 6, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 1, "invalid-date", "Tag"));

        api.create("Task M", 1, "2024-05-01", "Tag");

        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "", null, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Updated Task M", 0, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Updated Task M", 6, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Updated Task M", 1, "invalid-date", "Tag"));

        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));
    }
}