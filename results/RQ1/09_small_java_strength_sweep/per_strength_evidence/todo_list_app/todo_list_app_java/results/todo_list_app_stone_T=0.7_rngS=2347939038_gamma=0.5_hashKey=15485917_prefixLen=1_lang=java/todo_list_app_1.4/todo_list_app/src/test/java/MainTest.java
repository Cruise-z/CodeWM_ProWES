import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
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
    public void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Home", "Updated");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("home,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(3, tasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-15", "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-02-15", "2024-01-01", null);
        assertEquals(2, tasks.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task B", 5, null, "Home");
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title); // Due date earlier
        assertEquals("Task B", tasks.get(1).title); // Due date null, lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task B", 5, null, "Home");
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}