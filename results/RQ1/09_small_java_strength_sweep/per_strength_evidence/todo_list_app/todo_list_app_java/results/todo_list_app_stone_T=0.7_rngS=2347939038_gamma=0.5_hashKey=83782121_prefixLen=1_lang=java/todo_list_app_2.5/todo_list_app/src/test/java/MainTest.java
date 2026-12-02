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
        int taskId = api.create("Task E", 5, "2023-10-10", "Important");

        api.setCompleted(taskId, true);
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);

        assertEquals(true, completedTask.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task F", 1, "2023-12-31");
        api.create("Task G", 5, "2023-12-15");
        api.create("Task H", 5, "2023-12-15", "Work");

        List<Main.TaskView> filteredSortedTasks = api.list(null, 1, 5, "Work", "2023-12-31", "2023-12-15", null);

        assertEquals(2, filteredSortedTasks.size());

        Main.TaskView taskH = filteredSortedTasks.get(0);
        assertEquals(3, taskH.id);
        assertEquals("Task H", taskH.title);
        assertEquals(5, taskH.priority);
        assertEquals("2023-12-15", taskH.dueIso);
        assertEquals(false, taskH.completed);
        assertEquals("work", taskH.tagsCsv);

        Main.TaskView taskG = filteredSortedTasks.get(1);
        assertEquals(2, taskG.id);
        assertEquals("Task G", taskG.title);
        assertEquals(5, taskG.priority);
        assertEquals("2023-12-15", taskG.dueIso);
        assertEquals(false, taskG.completed);
        assertEquals("", taskG.tagsCsv);
    }

    @Test
    public void testSummarize() {
        api.create("Task I", 1, "2023-12-25");
        api.create("Task J", 5, "2023-12-15");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task I|1|2023-12-25|false|\n2|Task J|5|2023-12-15|false|";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-12-11");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2023-12-11");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception dateFormatException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 1, "2023-13-11");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", dateFormatException.getMessage());
    }
}