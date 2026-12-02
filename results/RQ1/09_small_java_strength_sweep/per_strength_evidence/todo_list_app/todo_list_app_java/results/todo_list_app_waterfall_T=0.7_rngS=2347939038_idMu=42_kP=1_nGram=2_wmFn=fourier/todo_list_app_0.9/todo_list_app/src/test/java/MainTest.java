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
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);

        // Verify tasks
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("urgent,work", tasks.get(0).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertFalse(tasks.get(1).completed);
        assertEquals("home", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2023-12-31", "Initial Tag");

        // Edit the task
        Main.API.edit(id, "Updated Title", 4, "2024-01-01", "Updated Tag");

        // Retrieve and verify the updated task
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id, tasks.get(0).id);
        assertEquals("Updated Title", tasks.get(0).title);
        assertEquals(4, tasks.get(0).priority);
        assertEquals("2024-01-01", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("updated tag", tasks.get(0).tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = Main.API.create("TaskToDelete", 1, "2024-02-15", "Cleanup");

        // Delete the task
        Main.API.delete(id);

        // List tasks and verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = Main.API.create("Incomplete Task", 3, null, "Pending");

        // Set task as completed
        Main.API.setCompleted(id, true);

        // List tasks and verify completion status
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks filtered by tag
        List<Main.TaskView> tasks = Main.API.list(null, null, null, "work", null, null, null);

        // Verify filtered tasks
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);
        assertEquals("work,urgent", tasks.get(0).tagsCsv);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, "2023-12-31", "Home");
        Main.API.create("Task C", 2, null, "Personal");

        // List and verify default sort order
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // earliest due date
        assertEquals("Task A", tasks.get(1).title); // next earliest due date
        assertEquals("Task C", tasks.get(2).title); // no due date, higher priority

        // List and verify custom sort order (priority desc)
        tasks = Main.API.list(null, null, null, null, null, null, "priority desc");
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // highest priority
        assertEquals("Task A", tasks.get(1).title); // next highest priority
        assertEquals("Task C", tasks.get(2).title); // lowest priority
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);

        // Verify summary
        assertEquals("2|Task B|5||false|home\n1|Task A|3|2024-01-10|false|urgent,work", summary);
    }

    @Test
    public void testValidation() {
        // Attempt to create task with invalid title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create task with invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "2024-13-10", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }
}