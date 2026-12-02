import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap code
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("work,urgent", tasks.get(0).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-01", "Initial");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-15", "Updated");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertEquals("initial,updated", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-02-02", "Tag1");
        int id2 = api.create("Task D", 4, "2024-02-03", "Tag2");

        // Delete a task
        api.delete(id1);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Complete Me", 4, "2024-02-04", "Important");

        // Mark task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Grocery Shopping", 2, "2024-02-05", "Shopping", "Urgent");
        api.create("Read Book", 4, "2024-02-06", "Personal");
        api.create("Office Work", 2, "2024-02-07", "Work", "Urgent");

        // List tasks filtered by tag "Urgent"
        List<Main.TaskView> tasks = api.list(null, null, null, "Urgent", null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        assertEquals("Grocery Shopping", tasks.get(0).title);
        assertEquals("Office Work", tasks.get(1).title);
    }

    @Test
    void testSortByDueDateAndPriority() {
        // Create tasks
        api.create("First Task", 2, "2024-02-10", "TagA");
        api.create("Second Task", 4, "2024-02-11", "TagB");
        api.create("Third Task", 2, "2024-02-10", "TagC");

        // List tasks to verify sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Verify sort order: due date asc, priority desc, id asc
        assertEquals("First Task", tasks.get(0).title);
        assertEquals("Third Task", tasks.get(1).title);
        assertEquals("Second Task", tasks.get(2).title);
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Summary Task 1", 2, "2024-02-15", "Tag1");
        api.create("Summary Task 2", 4, "2024-02-16", "Tag2");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Summary Task 1|2|2024-02-15|false|tag1\n2|Summary Task 2|4|2024-02-16|false|tag2";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-02-15", "Tag1"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, "2024-02-15", "Tag1"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "invalid-date", "Tag1"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Validate tag format
        List<Main.TaskView> tasks = api.list(null, null, null, "InvalidTag123", null, null, null);
        assertEquals(0, tasks.size(), "Invalid tag should result in no matching tasks");
    }
}