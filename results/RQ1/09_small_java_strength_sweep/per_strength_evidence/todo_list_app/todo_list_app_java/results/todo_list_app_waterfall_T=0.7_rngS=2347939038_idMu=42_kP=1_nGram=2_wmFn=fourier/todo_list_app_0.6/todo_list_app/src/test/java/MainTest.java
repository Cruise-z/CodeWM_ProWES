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
        int taskId = Main.API.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit task
        Main.API.edit(taskId, "Updated Title", 4, "2024-03-15", "Tag2");

        // List task to verify changes
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-03-15", tasks.get(0).dueIso);
        assertEquals("tag2", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int taskId = Main.API.create("Task To Delete", 1, "2024-04-20", "Cleanup");

        // Delete task
        Main.API.delete(taskId);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int taskId = Main.API.create("Complete This Task", 5, "2024-05-25", "Project");

        // Mark task as completed
        Main.API.setCompleted(taskId, true);

        // List task to verify completion status
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId, tasks.get(0).id);
        assertEquals(true, tasks.get(0).completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        // Create tasks
        Main.API.create("Task 1", 3, "2024-06-30", "TagA");
        Main.API.create("Task 2", 1, "2024-06-30", "TagB");
        Main.API.create("Task 3", 2, null, "TagA");
        Main.API.create("Task 4", 5, "2024-07-15", "TagC");

        // Filter and sort tasks
        List<Main.TaskView> tasks = Main.API.list(null, 1, 5, "taga", "2024-06-30", "2024-06-30", null);

        // Verify filtered and sorted tasks
        assertEquals(2, tasks.size());
        assertEquals(3, tasks.get(0).id);
        assertEquals("Task 3", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertNull(tasks.get(0).dueIso);
        assertEquals(false, tasks.get(0).completed);
        assertEquals("taga", tasks.get(0).tagsCsv);

        assertEquals(1, tasks.get(1).id);
        assertEquals("Task 1", tasks.get(1).title);
        assertEquals(3, tasks.get(1).priority);
        assertEquals("2024-06-30", tasks.get(1).dueIso);
        assertEquals(false, tasks.get(1).completed);
        assertEquals("taga", tasks.get(1).tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Summary Task 1", 3, "2024-08-10", "TagX");
        Main.API.create("Summary Task 2", 5, null, "TagY");
        Main.API.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Verify summary
        assertEquals("1|Summary Task 1|3|2024-08-10|false|tagx\n2|Summary Task 2|5|null|true|tagy", summary);
    }

    @Test
    public void testValidation() {
        // Test invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-09-15", "TagZ");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority Task", 6, "2024-09-15", "TagZ");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "2024-02-30", "TagZ");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}