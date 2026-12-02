import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateEditDelete() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Personal", "Important");
        Main.TaskView taskView1 = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView1.getTitle());
        assertEquals(4, taskView1.getPriority());
        assertEquals("2024-01-15", taskView1.getDueIso());
        assertEquals("important,personal", taskView1.getTagsCsv());

        api.delete(taskId1);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).getTitle());
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        int taskId = api.create("Task E", 3, "2024-01-10", "   ", "  ");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("", taskView.getTagsCsv());
    }

    @Test
    void testCompletionAndFiltering() {
        api.create("Task F", 3, "2024-01-10", "Work");
        api.create("Task G", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task F", tasks.get(0).getTitle());

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task G", tasks.get(0).getTitle());

        tasks = api.list(null, 3, 3, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task F", tasks.get(0).getTitle());

        tasks = api.list(null, 4, 5, "personal", null, null, null);
        assertEquals(0, tasks.size());

        tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-05", null);
        assertEquals(2, tasks.size());

        tasks = api.list(null, null, null, null, null, null, "dueDate ASC,priority DESC,id ASC");
        assertEquals(2, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).getDueIso());
        assertEquals("5", tasks.get(0).getPriority());
        assertEquals("1", tasks.get(1).getId());
    }

    @Test
    void testSummarize() {
        api.create("Task H", 3, "2024-01-10", "Work");
        api.create("Task I", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task H|3|2024-01-10|false|work\n2|Task I|5||true|home";
        assertEquals(expectedSummary, summary);
    }
}