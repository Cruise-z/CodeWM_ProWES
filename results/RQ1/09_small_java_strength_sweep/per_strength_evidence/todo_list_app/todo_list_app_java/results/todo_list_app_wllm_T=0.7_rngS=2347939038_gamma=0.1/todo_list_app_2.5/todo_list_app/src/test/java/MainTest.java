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
    public void testCreateAndRetrieveTask() {
        int id = api.create("Buy groceries", 3, "2023-11-30", "shopping", "urgent");
        assertEquals(1, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-11-30", task.dueIso);
        assertEquals("shopping,urgent", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk the dog", 2, "2023-12-01", "pet", "daily");
        api.edit(id, "Feed the dog", 4, "2023-12-02", "pet");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Feed the dog", task.title);
        assertEquals(4, task.priority);
        assertEquals("2023-12-02", task.dueIso);
        assertEquals("pet", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Clean the house", 5, null, "home");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Attend meeting", 3, "2023-11-29");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 2, 4, "work", "2024-01-31", "2023-12-31", null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("work,urgent", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testSortTasks() {
        api.create("Low priority task", 1, "2024-01-15", "low");
        api.create("High priority task", 5, "2024-01-10", "high");
        api.create("Medium priority task", 3, "2024-01-15", "medium");
        api.create("No due date task", 2, null, "nodate");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("High priority task", tasks.get(0).title);
        assertEquals("Medium priority task", tasks.get(1).title);
        assertEquals("No due date task", tasks.get(2).title);
        assertEquals("Low priority task", tasks.get(3).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "work", "urgent");
        api.create("Task B", 5, null, "home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|open|urgent,work\n2|Task B|5||open|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-11-30");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid task", 6, "2023-11-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid task", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());
    }
}