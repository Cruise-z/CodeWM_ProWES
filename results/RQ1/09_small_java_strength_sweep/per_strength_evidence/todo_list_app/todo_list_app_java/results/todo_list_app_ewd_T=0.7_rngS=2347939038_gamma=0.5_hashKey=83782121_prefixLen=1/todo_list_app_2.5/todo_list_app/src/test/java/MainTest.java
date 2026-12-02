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
        int taskId = api.create("Task C", 4, "2024-02-15", "Shopping", "Errands");

        api.edit(taskId, "Updated Task C", 2, "2024-03-15", "Personal");

        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals(1, updatedTask.id);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertFalse(updatedTask.completed);
        assertEquals("errands,personal", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-03-20", "Fitness");

        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task E", 5, "2024-03-25", "Travel");

        api.setCompleted(taskId, true);

        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        api.create("Task F", 3, "2024-03-25", "Work");
        api.create("Task G", 5, "2024-03-20", "Home");
        api.create("Task H", 1, "2024-03-25", "Work");

        List<Main.TaskView> filteredAndSortedTasks = api.list(false, 1, 5, "work", null, "2024-03-22", null);

        assertEquals(2, filteredAndSortedTasks.size());

        Main.TaskView taskH = filteredAndSortedTasks.get(0);
        assertEquals(3, taskH.id);
        assertEquals(1, taskH.priority);

        Main.TaskView taskF = filteredAndSortedTasks.get(1);
        assertEquals(1, taskF.id);
        assertEquals(3, taskF.priority);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task I", 5, "2024-03-25", "Work");
        api.create("Task J", 1, "2024-03-20", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        assertEquals("1|Task I|5|2024-03-25|open|work\n2|Task J|1|2024-03-20|open|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exceptionTitle = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-03-25", "Work"));
        assertEquals("Title cannot be null or blank", exceptionTitle.getMessage());

        Exception exceptionPriorityLow = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 0, "2024-03-25", "Work"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityLow.getMessage());

        Exception exceptionPriorityHigh = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 6, "2024-03-25", "Work"));
        assertEquals("Priority must be between 1 and 5", exceptionPriorityHigh.getMessage());

        Exception exceptionDateInvalid = assertThrows(IllegalArgumentException.class, () -> api.create("Task K", 3, "25-Mar-2024", "Work"));
        assertEquals("Invalid date format. Expected ISO format (yyyy-MM-dd)", exceptionDateInvalid.getMessage());
    }
}