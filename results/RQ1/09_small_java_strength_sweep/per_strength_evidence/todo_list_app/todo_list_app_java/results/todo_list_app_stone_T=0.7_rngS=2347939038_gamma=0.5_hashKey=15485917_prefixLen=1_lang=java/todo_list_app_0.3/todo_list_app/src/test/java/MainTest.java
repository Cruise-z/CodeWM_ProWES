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
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Normalized tags
        int id = Main.API.create("Normalize Tags Task", 3, "2024-01-10", " Work ", " Urgent ", "work");
        Main.TaskView task = Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id).findFirst().orElse(null);
        assertNotNull(task);
        assertEquals("urgent,work", task.tagsCsv);
    }

    @Test
    public void testFilteringAndSorting() {
        Main.API.create("Task C", 2, "2024-01-15", "Work", "Personal");
        Main.API.create("Task D", 3, "2024-01-10", "Home");
        Main.API.create("Task E", 5, null, "Work");
        Main.API.setCompleted(3, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(3, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(3, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertEquals(1, priorityTasks.get(0).id);
        assertEquals(4, priorityTasks.get(1).id);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(3, dueTasks.size());

        // Default sorting
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(3, sortedTasks.get(0).id); // Completed task comes first
        assertEquals(2, sortedTasks.get(1).id); // Lower priority task comes next
        assertEquals(1, sortedTasks.get(2).id); // Higher priority task comes next
        assertEquals(4, sortedTasks.get(3).id); // Null due date task comes last
    }

    @Test
    public void testSummarizer() {
        Main.API.create("Task F", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task G", 5, null, "Home");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task F|3|2024-01-10|false|urgent,work\n2|Task G|5|null|false|home", summary);
    }
}