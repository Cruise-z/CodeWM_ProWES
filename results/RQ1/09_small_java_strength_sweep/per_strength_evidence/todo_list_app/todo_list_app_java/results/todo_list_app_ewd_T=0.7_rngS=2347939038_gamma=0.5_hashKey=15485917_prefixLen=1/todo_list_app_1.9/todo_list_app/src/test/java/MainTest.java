import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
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
    public void testCreateTaskWithValidData() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, id1);
        assertEquals(2, id2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskB = tasks.get(1);

        assertEquals(1, taskA.getId());
        assertEquals("Task A", taskA.getTitle());
        assertFalse(taskA.isCompleted());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("urgent,work", taskA.getTagsCsv());

        assertEquals(2, taskB.getId());
        assertEquals("Task B", taskB.getTitle());
        assertFalse(taskB.isCompleted());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    public void testEditTaskWithValidData() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(id, "Updated Task A", 4, "2024-01-15", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);

        assertEquals(1, task.getId());
        assertEquals("Updated Task A", task.getTitle());
        assertFalse(task.isCompleted());
        assertEquals(4, task.getPriority());
        assertEquals("2024-01-15", task.getDueIso());
        assertEquals("important,personal", task.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);

        assertTrue(task.isCompleted());
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home", "Personal");
        api.create("Task C", 4, "2024-01-05", "Work", "Urgent");

        List<Main.TaskView> tasks = api.list(
                false,
                3,
                5,
                "work",
                "2024-01-15",
                "2024-01-05",
                null
        );

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        Main.TaskView taskC = tasks.get(1);

        assertEquals(1, taskA.getId());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());

        assertEquals(3, taskC.getId());
        assertEquals(4, taskC.getPriority());
        assertEquals("2024-01-05", taskC.getDueIso());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10||urgent,work\n" +
                                 "2|Task B|5||done|home";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task with id 1 not found", exception.getMessage());
    }
}