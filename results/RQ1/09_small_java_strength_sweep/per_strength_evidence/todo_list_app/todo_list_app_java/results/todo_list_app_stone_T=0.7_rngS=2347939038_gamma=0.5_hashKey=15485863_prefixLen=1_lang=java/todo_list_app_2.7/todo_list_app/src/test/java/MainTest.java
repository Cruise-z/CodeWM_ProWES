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
    public void testCRUDOperations() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        api.edit(taskId1, "Task A Updated", 4, "2024-02-15", "Work", "Important");
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals("Task A Updated", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertTrue(exception.getMessage().equals("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 0, "2024-01-10");
        });
        assertTrue(exception.getMessage().equals("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 6, "2024-01-10");
        });
        assertTrue(exception.getMessage().equals("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task E", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Due date must be in ISO yyyy-MM-dd format"));
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task 2", 5, null, "Home");
        int taskId3 = api.create("Task 3", 1, "2024-01-01", "Work");

        List<Main.TaskView> tasks;

        // Filter by completed
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        api.setCompleted(taskId1, true);

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 1", tasks.get(0).title);

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);
        assertEquals("Task 2", tasks.get(1).title);

        // Filter by tag
        tasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);
        assertEquals("Task 1", tasks.get(1).title);

        // Filter by priority range
        tasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);

        // Filter by due bounds
        tasks = api.list(false, null, null, null, "2024-01-09", null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);

        tasks = api.list(false, null, null, null, null, "2024-01-02", null);
        assertEquals(2, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);
        assertEquals("Task 2", tasks.get(1).title);
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5|null|false|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);

        api.setCompleted(taskId1, true);

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("2|Task B|5|null|false|home", api.summarize(tasks));

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work", api.summarize(tasks));
    }
}