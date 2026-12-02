import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    void testCreateEditDeleteTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "Important");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate task details
        assertEquals(2, tasks.size());
        assertEquals(1, tasks.get(0).id);
        assertEquals("updated task a", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("2024-02-15", tasks.get(0).dueIso);
        assertEquals("important,work", tasks.get(0).tagsCsv);

        assertEquals(2, tasks.get(1).id);
        assertEquals("task b", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("", tasks.get(1).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        // Delete a task
        Main.API.delete(id1);

        // List all tasks again
        tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate remaining task details
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id);
    }

    @Test
    void testTaskCompletion() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Mark a task as completed
        Main.API.setCompleted(id1, true);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate completion status
        assertEquals(true, tasks.get(0).completed);
        assertEquals(false, tasks.get(1).completed);

        // List only completed tasks
        tasks = Main.API.list(true, null, null, null, null, null, null);

        // Validate list size and task details
        assertEquals(1, tasks.size());
        assertEquals(1, tasks.get(0).id);
    }

    @Test
    void testTaskFiltering() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Home", "Important");
        Main.API.create("Task D", 1, "2024-02-16", "Work");

        // List tasks with specific tag
        List<Main.TaskView> tasks = Main.API.list(null, null, null, "home", null, null, null);

        // Validate list size and task details
        assertEquals(2, tasks.size());
        assertEquals(2, tasks.get(0).id);
        assertEquals(3, tasks.get(1).id);

        // List tasks within priority range
        tasks = Main.API.list(null, 2, 5, null, null, null, null);

        // Validate list size and task details
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id);
        assertEquals(3, tasks.get(1).id);
        assertEquals(4, tasks.get(2).id);

        // List tasks within due date bounds
        tasks = Main.API.list(null, null, null, null, "2024-02-16", "2024-02-16", null);

        // Validate list size and task details
        assertEquals(1, tasks.size());
        assertEquals(4, tasks.get(0).id);
    }

    @Test
    void testTaskSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Home", "Important");
        Main.API.create("Task D", 1, "2024-02-16", "Work");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Validate default sort order
        assertEquals(2, tasks.get(0).id);  // Null dueDate should be last, lowest priority
        assertEquals(1, tasks.get(1).id);  // Lowest dueDate, higher priority
        assertEquals(3, tasks.get(2).id);  // Higher dueDate, higher priority
        assertEquals(4, tasks.get(3).id);  // Highest dueDate, lowest priority

        // List all tasks with custom sort order
        // Note: Custom sort order parsing is not implemented, so we rely on default sort order here
        tasks = Main.API.list(null, null, null, null, null, null, "customSort");

        // Validate default sort order persists
        assertEquals(2, tasks.get(0).id);  // Null dueDate should be last, lowest priority
        assertEquals(1, tasks.get(1).id);  // Lowest dueDate, higher priority
        assertEquals(3, tasks.get(2).id);  // Higher dueDate, higher priority
        assertEquals(4, tasks.get(3).id);  // Highest dueDate, lowest priority
    }

    @Test
    void testTaskSummarization() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Validate summary
        assertEquals("1|task a|3|2024-01-10|false|urgent,work\n2|task b|5||false|home", summary);
    }

    @Test
    void testValidationFailures() {
        // Attempt to create a task with an invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to create a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "2024-13-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task A", 3, "abcd", "Work", "Urgent");
        });

        // Attempt to edit a non-existent task
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(99, "Non-existent Task", 3, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to update a task with an invalid title
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "", 3, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to update a task with an invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });

        // Attempt to update a task with an invalid date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 3, "2024-13-10", "Work", "Urgent");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(1, "Task A", 3, "abcd", "Work", "Urgent");
        });
    }
}