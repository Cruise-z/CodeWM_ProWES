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

        assertEquals(1, updatedTask.priority);
        assertEquals("2024-02-16", updatedTask.dueIso);
        assertEquals("personal", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 2, "2024-03-20", "Travel");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-04-25", "Work");

        api.setCompleted(taskId, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        api.create("Task F", 1, "2024-05-10", "Work");
        api.create("Task G", 5, "2024-05-11", "Home");
        api.create("Task H", 3, null, "Work");

        List<Main.TaskView> filteredAndSortedTasks = api.list(false, 1, 5, "work", "2024-05-12", "2024-05-10", null);

        assertEquals(2, filteredAndSortedTasks.size());

        Main.TaskView taskF = filteredAndSortedTasks.get(0);
        assertEquals(1, taskF.id);
        assertEquals("Task F", taskF.title);

        Main.TaskView taskH = filteredAndSortedTasks.get(1);
        assertEquals(3, taskH.id);
        assertEquals("Task H", taskH.title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task I", 1, "2024-06-15", "Work");
        api.create("Task J", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task I|1|2024-06-15|open|work\n2|Task J|5||open|home", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2024-07-20", "Work"));
        assertEquals("Title cannot be null or blank", exceptionTitle.getMessage());

        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 0, "2024-07-21", "Work"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> api.create("Task L", 6, "2024-07-22", "Work"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());

        Exception exceptionInvalidDate = assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 3, "2024-13-25", "Work"));
        assertEquals("Invalid date format. Expected ISO format (yyyy-MM-dd)", exceptionInvalidDate.getMessage());
    }
}