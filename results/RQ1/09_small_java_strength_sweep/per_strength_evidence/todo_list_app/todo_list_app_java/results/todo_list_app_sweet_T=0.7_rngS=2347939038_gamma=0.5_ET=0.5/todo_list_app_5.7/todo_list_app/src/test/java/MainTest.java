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
        int id = api.create("Initial Title", 2, "2024-02-15", "Initial");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "Updated");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertEquals("initial,updated", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-03-01", "Tag1");
        int id2 = api.create("Task D", 4, "2024-03-02", "Tag2");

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
        int id = api.create("Complete Me", 4, "2024-04-10", "Important");

        // Mark task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Grocery Shopping", 2, "2024-05-15", "Shopping", "Personal");
        api.create("Office Work", 4, "2024-05-30", "Work");
        api.create("Car Wash", 2, "2024-06-10", "Chores", "Personal");

        // List tasks filtered by tag "Personal"
        List<Main.TaskView> tasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        assertEquals("Grocery Shopping", tasks.get(0).title);
        assertEquals("Car Wash", tasks.get(1).title);
    }

    @Test
    void testSortByDueDateAndPriority() {
        // Create tasks
        api.create("First Task", 2, "2024-06-30");
        api.create("Second Task", 4, "2024-06-30");
        api.create("Third Task", 2, "2024-07-30");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Verify sort order: due date (ascending, nulls last), priority (descending), id (ascending)
        assertEquals("First Task", tasks.get(0).title);
        assertEquals("Second Task", tasks.get(1).title);
        assertEquals("Third Task", tasks.get(2).title);
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Summary Task 1", 2, "2024-06-30", "TagA", "TagB");
        api.create("Summary Task 2", 4, null, "TagC");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary content
        String expectedSummary = "1|Summary Task 1|2|2024-06-30|false|taga,tagb\n" +
                                 "2|Summary Task 2|4|null|false|tagc";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 2, "2024-06-30");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 0, "2024-06-30");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 2, "invalid-date");
        });
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Validate tag format
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size()); // No tasks created with invalid tags
    }
}