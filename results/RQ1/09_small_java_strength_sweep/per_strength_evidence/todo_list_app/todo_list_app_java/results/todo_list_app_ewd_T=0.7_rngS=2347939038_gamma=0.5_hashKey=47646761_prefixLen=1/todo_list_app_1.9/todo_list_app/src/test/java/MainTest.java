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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "home");

        // Assert ids are correct and unique
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create invalid tasks
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work"); // Invalid title
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-10", "Work"); // Invalid priority
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 3, "invalid-date", "Work"); // Invalid date
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Work", "Important");

        // Verify edit results
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-11", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        // Delete task
        Main.API.delete(taskId2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = Main.API.create("Task C", 2, "2024-01-11", "Work", "Personal");

        // Mark tasks as completed
        Main.API.setCompleted(taskId2, true);

        // Filter and sort tasks
        List<Main.TaskView> tasks = Main.API.list(false, 2, 5, "work", "2024-01-11", "2024-01-09", null);

        // Verify filtered and sorted tasks
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        // Verify default sort order (due asc, nulls last; then priority desc; then id asc)
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // completed, due null
        assertEquals("Task A", tasks.get(1).title); // due 2024-01-10
        assertEquals("Task C", tasks.get(2).title); // due 2024-01-11
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, "2024-01-09", "Home");
        int taskId3 = Main.API.create("Task C", 2, "2024-01-11", "Work", "Personal");

        // Mark tasks as completed
        Main.API.setCompleted(taskId2, true);

        // Filter and sort tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify summary
        String summary = Main.API.summarize(tasks);
        assertEquals("2|Task B|5|2024-01-09|done|\n1|Task A|3|2024-01-10||urgent,work\n3|Task C|2|2024-01-11||personal,work", summary);
    }
}