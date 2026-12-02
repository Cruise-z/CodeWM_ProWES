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
    public void testCrudOperations() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        Main.API.edit(taskId1, "Task A Edited", 4, null, "Work", "Important");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Task A Edited|4|2024-01-10|false|Work,Important", Main.API.summarize(tasks));

        // Delete task
        Main.API.delete(taskId2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Task A Edited|4|2024-01-10|false|Work,Important", Main.API.summarize(tasks));
    }

    @Test
    public void testCompletionToggle() {
        int taskId = Main.API.create("Task C", 2, "2024-02-15", "Personal");
        assertFalse(Main.API.list(null, null, null, null, null, null, null).get(0).completed);

        Main.API.setCompleted(taskId, true);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFiltering() {
        int taskId1 = Main.API.create("Task D", 1, "2024-01-01", "Work");
        int taskId2 = Main.API.create("Task E", 5, "2024-01-02", "Home");
        int taskId3 = Main.API.create("Task F", 3, "2024-01-03", "Work", "Important");

        // Filter by completed
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals("Task D|1|2024-01-01|false|Work\nTask E|5|2024-01-02|false|Home\nTask F|3|2024-01-03|false|Important", Main.API.summarize(tasks));

        // Filter by tag
        tasks = Main.API.list(null, null, null, "Work", null, null, null);
        assertEquals("Task D|1|2024-01-01|false|Work\nTask F|3|2024-01-03|false|Work,Important", Main.API.summarize(tasks));

        // Filter by priority range
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals("Task D|1|2024-01-01|false|Work\nTask F|3|2024-01-03|false|Work,Important", Main.API.summarize(tasks));

        // Filter by due bounds
        tasks = Main.API.list(null, null, null, null, "2024-01-02", "2024-01-03", null);
        assertEquals("Task E|5|2024-01-02|false|Home\nTask F|3|2024-01-03|false|Work,Important", Main.API.summarize(tasks));
    }

    @Test
    public void testSorting() {
        int taskId1 = Main.API.create("Task G", 3, "2024-01-10", "Work");
        int taskId2 = Main.API.create("Task H", 5, "2024-01-09", "Home");
        int taskId3 = Main.API.create("Task I", 3, null, "Work", "Urgent");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Task I|3|null|false|Work,Urgent\nTask H|5|2024-01-09|false|Home\nTask G|3|2024-01-10|false|Work", Main.API.summarize(tasks));
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "invalid-date", "Work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task J", 6, "2024-01-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task K", 3, "invalid-date", "Work");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}