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
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals("home", tasks.get(1).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = Main.API.create("Initial Title", 2, "2024-02-15", "Initial Tag");

        // Edit the task
        Main.API.edit(id, "Updated Title", 4, "2024-02-20", "Updated Tag");

        // List tasks to verify changes
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(id, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-20", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = Main.API.create("Task C", 2, "2024-03-01");
        int id2 = Main.API.create("Task D", 4, "2024-03-02");

        // Delete a task
        Main.API.delete(id1);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = Main.API.create("Complete Me", 2, "2024-04-01");

        // Set task as completed
        Main.API.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        Main.API.create("Task E", 2, "2024-05-01", "Tag1");
        Main.API.create("Task F", 4, "2024-05-02", "Tag2");

        // List tasks filtered by tag
        List<Main.TaskView> tasks = Main.API.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task E", tasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        Main.API.create("Task G", 2, "2024-06-01");
        Main.API.create("Task H", 4, "2024-06-02");
        Main.API.create("Task I", 6, "2024-06-03"); // Invalid priority

        // List tasks filtered by priority range
        List<Main.TaskView> tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task G", tasks.get(0).title);
        assertEquals("Task H", tasks.get(1).title);
    }

    @Test
    public void testSortByDueDateAndPriority() {
        // Create tasks
        Main.API.create("Task J", 2, "2024-07-01");
        Main.API.create("Task K", 4, "2024-07-01");
        Main.API.create("Task L", 2, "2024-07-02");
        Main.API.create("Task M", 4, null);
        Main.API.create("Task N", 2, null);

        // List tasks to verify sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());
        assertEquals("Task J", tasks.get(0).title);
        assertEquals("Task N", tasks.get(1).title);
        assertEquals("Task L", tasks.get(2).title);
        assertEquals("Task K", tasks.get(3).title);
        assertEquals("Task M", tasks.get(4).title);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        Main.API.create("Task O", 2, "2024-08-01", "TagA", "TagB");
        Main.API.create("Task P", 4, "2024-08-02");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task O|2|2024-08-01|false|taga,tagb\n2|Task P|4|2024-08-02|false|", summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 2, "2024-09-01");
        });
        assertEquals("Title cannot be null or empty", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-09-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 2, "invalid-date");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage().substring(0, 40));

        // Validate tag normalization
        int id = Main.API.create("Normalize Tags", 2, "2024-09-01", "  TAG1  ", "  TaG2  ");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("tag1,tg2", tasks.get(0).tagsCsv);
    }
}