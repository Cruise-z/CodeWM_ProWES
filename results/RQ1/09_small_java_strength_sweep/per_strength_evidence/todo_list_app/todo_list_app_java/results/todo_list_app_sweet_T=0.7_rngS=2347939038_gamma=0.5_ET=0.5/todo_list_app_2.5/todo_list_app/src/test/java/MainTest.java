import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // Validate edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("important", tasks.get(0).tagsCsv);

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-15", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());
    }

    @Test
    void testCompletionAndFilters() {
        // Create tasks
        api.create("Task C", 2, "2024-01-15", "Shopping", "Grocery");
        api.create("Task D", 4, "2024-02-15", "Shopping", "Electronics");
        api.create("Task E", 3, "2024-03-15", "Travel", "Vacation");

        // Complete task
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(2, shoppingTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority3To4Tasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, priority3To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeMarch15Tasks = api.list(null, null, null, null, "2024-03-15", null, null);
        assertEquals(2, dueBeforeMarch15Tasks.size());

        List<Main.TaskView> dueAfterJan15Tasks = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(3, dueAfterJan15Tasks.size());

        // Filter by multiple criteria
        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "shopping", "2024-02-15", "2024-01-15", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task C", filteredTasks.get(0).title);
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task G", 2, "2024-02-15", "Tag1");
        api.create("Task F", 4, "2024-01-15", "Tag2");
        api.create("Task H", 2, null, "Tag3");
        api.create("Task I", 4, "2024-02-15", "Tag4");
        api.create("Task J", 4, "2024-02-15", "Tag5");

        // List tasks and check sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());
        assertEquals("2024-01-15", tasks.get(0).dueIso);
        assertEquals("2024-02-15", tasks.get(1).dueIso);
        assertEquals("2024-02-15", tasks.get(2).dueIso);
        assertEquals("2024-02-15", tasks.get(3).dueIso);
        assertNull(tasks.get(4).dueIso);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task K", 2, "2024-02-15", "TagA", "TagB");
        api.create("Task L", 4, "2024-01-15", "TagC");
        api.setCompleted(2, true);

        // List tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task L|4|2024-01-15|true|tagc\n1|Task K|2|2024-02-15|false|taga,tagb", summary);
    }
}