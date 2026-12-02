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
    public void testCreateTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Test Task", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testCreateTaskInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateTaskInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create(null, 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateTaskInvalidDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    public void testEditTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task", 2, "2024-01-11", "Home");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertEquals(2, task.id);
        assertEquals("Updated Task", task.title);
        assertEquals(2, task.priority);
        assertEquals("2024-01-11", task.dueIso);
        assertEquals("home", task.tagsCsv);
    }

    @Test
    public void testDeleteTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedTaskValid() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());

        tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksFilteredAndSorted() {
        api.create("High Priority", 5, "2024-01-10", "Work");
        api.create("Low Priority", 1, "2024-01-09", "Home");
        api.create("Medium Priority", 3, null, "Urgent");
        api.create("Another Task", 3, "2024-01-11", "Work");

        List<Main.TaskView> tasks = api.list(false, 2, 4, "Work", null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, LocalDate.of(2024, 1, 10), LocalDate.of(2024, 1, 11), null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify default sorting: dueDate asc (nulls last), priority desc, id asc
        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);
        Main.TaskView task3 = tasks.get(2);
        Main.TaskView task4 = tasks.get(3);

        assertNull(task3.dueIso);
        assertEquals("Low Priority", task2.title); // lowest dueDate
        assertEquals("High Priority", task1.title); // highest priority among due dates
        assertEquals("Another Task", task4.title); // highest id among remaining tasks
    }

    @Test
    public void testSummarizeTasks() {
        api.create("High Priority", 5, "2024-01-10", "Work");
        api.create("Low Priority", 1, "2024-01-09", "Home");
        api.create("Medium Priority", 3, null, "Urgent");
        api.create("Another Task", 3, "2024-01-11", "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = 
                "1|High Priority|5|2024-01-10|false|work\n" +
                "2|Low Priority|1|2024-01-09|false|home\n" +
                "3|Medium Priority|3|null|false|urgent\n" +
                "4|Another Task|3|2024-01-11|false|work";

        assertEquals(expectedSummary, summary);
    }
}