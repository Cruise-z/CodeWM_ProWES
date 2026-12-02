import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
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
    public void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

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
        assertEquals("", taskB.dueIso);
        assertFalse(taskB.completed);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2023-12-25", "Personal");

        api.edit(id, "Christmas Shopping", 5, "2023-12-26", "Shopping", "Important");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Christmas Shopping", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("important,personal,shopping", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 1, "2024-02-14", "Love");

        api.delete(id);

        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 1, "2023-11-11", "Holiday");

        api.setCompleted(id, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task F", 1, "2023-12-25", "Christmas");
        api.create("Task G", 3, "2023-12-25", "Christmas");
        api.create("Task H", 5, "2023-12-25", "Christmas");
        api.create("Task I", 5, null, "Christmas");

        List<Main.TaskView> filteredTasks = api.list(null, 3, 5, "christmas", "2023-12-25", "2023-12-25", null);

        assertEquals(3, filteredTasks.size());

        Main.TaskView taskF = filteredTasks.get(0);
        assertEquals(1, taskF.id);

        Main.TaskView taskG = filteredTasks.get(1);
        assertEquals(2, taskG.id);

        Main.TaskView taskH = filteredTasks.get(2);
        assertEquals(3, taskH.id);
    }

    @Test
    public void testValidation() {
        Exception exception;

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2023-12-25"));
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 0, "2023-12-25"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 6, "2023-12-25"));
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 1, "2023-123"));
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());
    }

    @Test
    public void testSummarize() {
        api.create("Task J", 1, "2023-12-25", "Christmas");
        api.create("Task K", 5, null, "Christmas");

        api.setCompleted(2, true);

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        assertEquals("1|Task J|1|2023-12-25|open|christmas\n2|Task K|5||done|christmas", summary);
    }
}