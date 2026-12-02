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
        api.create("Task E", 2, "2024-05-01", "TagA", "TagB");
        api.create("Task F", 4, "2024-05-02", "TagB");
        api.create("Task G", 2, "2024-05-03", "TagC");

        // List tasks filtered by tag
        List<Main.TaskView> tasks = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        assertEquals("2024-05-01", tasks.get(0).dueIso);
        assertEquals("2024-05-02", tasks.get(1).dueIso);
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task H", 1, "2024-06-01", "TagA");
        api.create("Task I", 3, "2024-06-02", "TagB");
        api.create("Task J", 5, "2024-06-03", "TagC");

        // List tasks filtered by priority range
        List<Main.TaskView> tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify task details
        assertEquals("2024-06-02", tasks.get(0).dueIso);
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task K", 2, "2024-07-01", "TagA");
        api.create("Task L", 4, "2024-07-02", "TagB");
        api.create("Task M", 2, "2024-07-03", "TagC");

        // List tasks filtered by due date bounds
        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-07-02", "2024-07-02", null);
        assertEquals(1, tasks.size());

        // Verify task details
        assertEquals("2024-07-02", tasks.get(0).dueIso);
    }

    @Test
    void testSortDefault() {
        // Create tasks
        api.create("Task N", 2, "2024-08-02", "TagA");
        api.create("Task O", 4, "2024-08-01", "TagB");
        api.create("Task P", 2, "2024-08-02", "TagC");
        api.create("Task Q", 2, null, "TagD");

        // List tasks to verify default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify sort order: due date (ascending, nulls last), priority (descending), id (ascending)
        assertEquals("2024-08-01", tasks.get(0).dueIso);
        assertEquals(null, tasks.get(3).dueIso);
        assertEquals(4, tasks.get(0).priority);
        assertEquals(2, tasks.get(2).priority);
        assertEquals(2, tasks.get(2).id);
        assertEquals(4, tasks.get(2).id);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task R", 2, "2024-09-01", "TagA");
        api.create("Task S", 4, "2024-09-02", "TagB");
        api.create("Task T", 2, "2024-09-02", "TagC", "TagD");

        // List tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary content
        String expectedSummary = 
            "1|Task R|2|2024-09-01|false|taga\n" +
            "2|Task S|4|2024-09-02|false|tagb\n" +
            "3|Task T|2|2024-09-02|false|tagc,tagd";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Validate title
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2024-10-01"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-10-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "invalid-date"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());

        // Validate tag pattern
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "2024-10-01", "InvalidTag123"));
        assertEquals("Invalid date format. Expected: yyyy-MM-dd", exception.getMessage());
    }
}