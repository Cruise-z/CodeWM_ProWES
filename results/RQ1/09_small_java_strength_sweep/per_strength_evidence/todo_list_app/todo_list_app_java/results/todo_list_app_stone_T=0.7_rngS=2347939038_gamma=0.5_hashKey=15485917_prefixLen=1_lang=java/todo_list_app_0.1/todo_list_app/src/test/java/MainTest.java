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
    public void testCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Retrieve tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-10", "Work", "Important");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("important,work", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-10", "Work");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format, expected ISO yyyy-MM-dd"));
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Personal", "Fun");

        // Set completion state
        Main.API.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, dueTasks.size());
    }

    @Test
    public void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-02-15", "Personal", "Fun");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Null due date first
        assertEquals("Task A", tasks.get(1).title); // Then by priority descending
        assertEquals("Task C", tasks.get(2).title); // Then by id ascending

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        assertEquals("2|Task B|5||false|\n1|Task A|3|2024-01-10|false|urgent,work\n3|Task C|2|2024-02-15|false|fun,personal", summary);
    }
}