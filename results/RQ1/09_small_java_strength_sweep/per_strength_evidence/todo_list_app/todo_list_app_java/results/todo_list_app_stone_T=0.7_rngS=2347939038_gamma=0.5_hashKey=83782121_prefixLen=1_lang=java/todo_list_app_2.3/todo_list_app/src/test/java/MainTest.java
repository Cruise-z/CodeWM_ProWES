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
        assertEquals(false, taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(false, taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task C", 2, "2023-12-25", "Christmas");

        api.edit(taskId, "Updated Task C", 1, "2023-12-26", "New Tag");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("christmas,new tag", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 4, "2023-11-11");

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, null);

        api.setCompleted(taskId, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task F", 1, "2023-12-12", "Work");
        api.create("Task G", 5, "2023-12-13", "Home");
        api.create("Task H", 3, "2023-12-14", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 3, "Work", "2023-12-14", "2023-12-12", null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView taskF = filteredTasks.get(0);
        assertEquals(1, taskF.id);
        assertEquals("Task F", taskF.title);

        Main.TaskView taskH = filteredTasks.get(1);
        assertEquals(3, taskH.id);
        assertEquals("Task H", taskH.title);
    }

    @Test
    public void testSorting() {
        api.create("Task I", 5, "2023-12-12", "Work");
        api.create("Task J", 1, "2023-12-13", "Home");
        api.create("Task K", 1, "2023-12-13", "Home");
        api.create("Task L", 5, null, "Work");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals(4, sortedTasks.size());

        Main.TaskView taskL = sortedTasks.get(0);
        assertEquals(4, taskL.id); // null dueDate first

        Main.TaskView taskJ = sortedTasks.get(1);
        assertEquals(2, taskJ.id); // same dueDate, lower priority first

        Main.TaskView taskK = sortedTasks.get(2);
        assertEquals(3, taskK.id); // same dueDate, same priority, lower id first

        Main.TaskView taskI = sortedTasks.get(3);
        assertEquals(1, taskI.id); // highest priority last
    }

    @Test
    public void testSummarize() {
        api.create("Task M", 1, "2023-12-12", "Work");
        api.create("Task N", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task M|1|2023-12-12|false|work\n2|Task N|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-12", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 0, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 6, "2023-12-12", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task Q", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}