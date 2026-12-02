import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 2, "2024-01-11", "Home", "Updated");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Task A", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("home,updated", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertTrue(pendingTasks.isEmpty());
    }

    @Test
    public void testFiltering() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Important");

        List<Main.TaskView> filteredTasks = api.list(false, 2, 5, "work", "2024-01-11", null, null);
        assertEquals(2, filteredTasks.size());

        Main.TaskView taskA = filteredTasks.stream()
                .filter(task -> task.id == 1)
                .findFirst()
                .orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("work,urgent", taskA.tagsCsv);

        Main.TaskView taskC = filteredTasks.stream()
                .filter(task -> task.id == 3)
                .findFirst()
                .orElse(null);
        assertNotNull(taskC);
        assertEquals("Task C", taskC.title);
        assertEquals(2, taskC.priority);
        assertEquals("2024-01-09", taskC.dueIso);
        assertEquals("work,important", taskC.tagsCsv);
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Important");

        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        Main.TaskView taskC = sortedTasks.get(0);
        assertEquals("Task C", taskC.title);
        assertEquals(2, taskC.priority);
        assertEquals("2024-01-09", taskC.dueIso);
        assertEquals("work,important", taskC.tagsCsv);

        Main.TaskView taskA = sortedTasks.get(1);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals("work,urgent", taskA.tagsCsv);

        Main.TaskView taskB = sortedTasks.get(2);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals("home", taskB.tagsCsv);
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work", "Important");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                               "3|Task C|2|2024-01-09|false|work,important\n" +
                               "2|Task B|5|null|false|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        // Invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format, use ISO yyyy-MM-dd", exception.getMessage());

        // Valid task
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        assertNotNull(taskId);
    }
}