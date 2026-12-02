import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateEditDelete() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        Main.API.edit(taskId1, "Task A (Updated)", 4, "2024-01-15", "Work", "Important");
        Main.API.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertEquals("Task A (Updated)", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-15", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        assertEquals("Task B", tasks.get(1).title);
        assertTrue(tasks.get(1).completed);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        Main.API.delete(taskId1);
        tasks = Main.API.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());

        exception = assertThrows(NullPointerException.class, () -> {
            Main.API.edit(999, "Nonexistent Task", 5, null);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");
        int taskId3 = Main.API.create("Task C", 2, "2024-01-09", "Work", "Personal");
        int taskId4 = Main.API.create("Task D", 1, "2024-01-11", "Home", "Shopping");

        Main.API.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);

        tasks = Main.API.list(false, 2, 5, null, "2024-01-11", "2024-01-09", null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);

        tasks = Main.API.list(null, null, null, null, null, null, "priority desc,dueDate asc");
        assertEquals(4, tasks.size());
        assertEquals("Task B", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task D", tasks.get(2).title);
        assertEquals("Task C", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");
        int taskId3 = Main.API.create("Task C", 2, "2024-01-09", "Work", "Personal");

        Main.API.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10||urgent,work\n2|Task B|5||done|home\n3|Task C|2|2024-01-09||personal,work", summary);
    }
}