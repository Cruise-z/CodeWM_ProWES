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
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify tasks
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals(false, tasks.get(0).completed);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals(false, tasks.get(1).completed);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create task
        int taskId = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        // Edit task
        Main.API.edit(taskId, "Updated Task A", 2, "2024-01-15", "Updated Tag");

        // List task to verify changes
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-01-15", tasks.get(0).dueIso);
        assertEquals(false, tasks.get(0).completed);
        assertEquals("updated tag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int taskId = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        // Delete task
        Main.API.delete(taskId);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify no tasks
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int taskId = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        // Set task as completed
        Main.API.setCompleted(taskId, true);

        // List task to verify completion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task is completed
        assertEquals(1, tasks.size());
        assertEquals(true, tasks.get(0).completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-01-15", "Home");
        Main.API.create("Task C", 2, null, "Work");

        // Filter and sort tasks
        List<Main.TaskView> tasks = Main.API.list(false, 2, 5, "work", "2024-01-15", "2024-01-10", null);

        // Verify filtered and sorted tasks
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2024-01-15", "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Verify summary
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|2024-01-15|false|home", summary);
    }

    @Test
    public void testValidation() {
        // Validate invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Validate invalid date
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(dateException.getMessage().startsWith("Invalid date format"));
    }
}