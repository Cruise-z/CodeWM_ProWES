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
    public void testCreateAndList() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertFalse(taskA.completed);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertFalse(taskB.completed);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testCreateAndEdit() {
        int id = api.create("Task C", 4, "2023-12-25", "Shopping", "Christmas");

        api.edit(id, "Updated Task C", 2, "2023-12-26", "Shopping", "Updated");
        Main.TaskView updatedTask = api.list(false, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals("christmas,shopping,updated", updatedTask.tagsCsv);
    }

    @Test
    public void testCreateAndDelete() {
        int id = api.create("Task D", 1, "2023-11-11");

        api.delete(id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, null);

        api.setCompleted(id, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);
    }

    @Test
    public void testFiltering() {
        api.create("Task F", 1, "2023-11-11", "Work");
        api.create("Task G", 5, "2023-12-12", "Personal");
        api.create("Task H", 3, "2023-11-11", "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "Work", "2023-12-12", "2023-11-11", null);

        assertEquals(2, filteredTasks.size());

        Main.TaskView taskF = filteredTasks.get(0);
        assertEquals(1, taskF.id);

        Main.TaskView taskH = filteredTasks.get(1);
        assertEquals(3, taskH.id);
    }

    @Test
    public void testSorting() {
        api.create("Task I", 1, "2023-11-11");
        api.create("Task J", 5, null);
        api.create("Task K", 1, "2023-12-12");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        Main.TaskView taskJ = tasks.get(0); // null dueDate last
        assertEquals(2, taskJ.id);

        Main.TaskView taskI = tasks.get(1);
        assertEquals(1, taskI.id);

        Main.TaskView taskK = tasks.get(2);
        assertEquals(3, taskK.id);
    }

    @Test
    public void testSummarize() {
        api.create("Task L", 1, "2023-11-11");
        api.create("Task M", 5, null, "Important", "Critical");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task L|1|2023-11-11|false|\n" +
                               "2|Task M|5||true|critical,important";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-11-11"); // Blank title
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 0, "2023-11-11"); // Priority < 1
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception priorityHighException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 6, "2023-11-11"); // Priority > 5
        });
        assertEquals("Priority must be between 1 and 5", priorityHighException.getMessage());

        Exception dueDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task P", 1, "2023-14-11"); // Invalid date format
        });
        assertEquals("Invalid due date format", dueDateException.getMessage());
    }
}