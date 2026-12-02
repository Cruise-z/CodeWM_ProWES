import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.MainClass.main(new String[]{}); // Call the main method to initialize anything required
        api = new Main.API();
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    void testLifecycle() {
        // Testing create, edit, delete
        int id1 = api.create("Initial Task", 3, "2024-01-10", "Tag1", "Tag2");
        assertEquals(1, id1);

        // Verify task details via list method
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(id1, task.id());
        assertEquals("initial task", task.title());
        assertEquals(false, task.completed());
        assertEquals(3, task.priority());
        assertEquals("2024-01-10", task.dueIso());
        assertEquals("tag1,tag2", task.tagsCsv());

        // Edit some task attributes
        api.edit(id1, "Updated Task", 4, "2024-02-15", "NewTag1");
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        task = tasks.get(0);
        assertEquals(id1, task.id());
        assertEquals("updated task", task.title());
        assertEquals(false, task.completed());
        assertEquals(4, task.priority());
        assertEquals("2024-02-15", task.dueIso());
        assertEquals("newtag1,tag1,tag2", task.tagsCsv());

        // Delete a task
        api.delete(id1);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testCompletion() {
        int id1 = api.create("First Task", 2, "2024-02-01");
        assertFalse(api.list(null, null, null, null, null, null, null).get(0).completed());

        // Complete the task
        api.setCompleted(id1, true);
        assertTrue(api.list(null, null, null, null, null, null, null).get(0).completed());

        // List completed tasks
        List<Main.TaskView> filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        // List uncompleted tasks
        filteredTasks = api.list(false, null, null, null, null, null, null);
        assertTrue(filteredTasks.isEmpty());
    }

    @Test
    void testFiltering() {
        // Create multiple tasks
        int id1 = api.create("First Task", 2, "2024-02-01", "TagA", "TagB");
        int id2 = api.create("Second Task", 4, "2024-02-15", "TagA", "TagC");
        int id3 = api.create("Third Task", 4, "2024-02-15", "TagB");

        // Filter by completed (false)
        List<Main.TaskView> filteredTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, filteredTasks.size());

        // Filter by completed (true after setting some done)
        api.setCompleted(id1, true);
        filteredTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, filteredTasks.size());

        // Filter by Tag
        filteredTasks = api.list(null, null, null, "TagA", null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter by Date Bounds
        filteredTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(2, filteredTasks.size());

        // Filter by Priority Range
        filteredTasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());

        // Mixed Filters
        filteredTasks = api.list(true, 4, 4, "TagA", "2024-02-15", "2024-02-15", null);
        assertEquals(1, filteredTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("First Task", 2, "2024-02-01", "TagA", "TagB");
        api.create("Second Task", 4, null, "TagA", "TagC");
        api.create("Third Task", 4, "2024-02-15", "TagB");

        // List tasks and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("first task", tasks.get(0).title());
        assertEquals("third task", tasks.get(1).title());
        assertEquals("second task", tasks.get(2).title());

        // Custom Sort Specification
        String sortSpec = "title|desc,priority|asc";
        tasks = api.list(null, null, null, null, null, null, sortSpec);
        assertEquals("third task", tasks.get(0).title());
        assertEquals("second task", tasks.get(1).title());
        assertEquals("first task", tasks.get(2).title());
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("First Task", 2, "2024-02-01", "TagA", "TagB");
        api.create("Second Task", 4, null, "TagA", "TagC");
        api.create("Third Task", 4, "2024-02-15", "TagB");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize
        String summary = api.summarize(tasks);
        assertEquals("""
                1|first task|2|2024-02-01|false|taga,tagb
                2|second task|4|null|false|taga,tagc
                3|third task|4|2024-02-15|false|tagb
                """, summary);
    }

    @Test
    void testValidation() {
        // Validate Title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-01"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate Priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-02-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-02-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate Due Date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Validate Normalization (title)
        int id = api.create("   Valid Title   ", 2, "2024-02-01");
        assertEquals("valid title", api.list(null, null, null, null, null, null, null).get(0).title());

        // Validate Normalization (tags)
        id = api.create("Valid Title", 2, "2024-02-01", "  TaG1  ", " TAG2 ");
        assertEquals("tag1,tag2", api.list(null, null, null, null, null, null, null).get(0).tagsCsv());
    }
}