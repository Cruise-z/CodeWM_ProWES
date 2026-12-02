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

        // Verify creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Tag");

        // Verify edit
        Main.TaskView editedTask = Main.API.list(null, null, null, null, null, null, null)
                                          .stream()
                                          .filter(task -> task.id == id1)
                                          .findFirst()
                                          .orElse(null);
        assertNotNull(editedTask);
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
        assertEquals("updated tag", editedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);

        // Verify deletion
        assertFalse(Main.API.list(null, null, null, null, null, null, null)
                             .stream()
                             .anyMatch(task -> task.id == id2));
    }

    @Test
    public void testCompletionToggle() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10");
        int id2 = Main.API.create("Task B", 5, null);

        // Set completion
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, false);

        // Verify completion
        Main.TaskView taskA = Main.API.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(task -> task.id == id1)
                                     .findFirst()
                                     .orElse(null);
        assertNotNull(taskA);
        assertTrue(taskA.completed);

        Main.TaskView taskB = Main.API.list(null, null, null, null, null, null, null)
                                     .stream()
                                     .filter(task -> task.id == id2)
                                     .findFirst()
                                     .orElse(null);
        assertNotNull(taskB);
        assertFalse(taskB.completed);
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, "2024-02-15", "Home");
        Main.API.create("Task C", 4, "2024-01-10", "Work");
        Main.API.create("Task D", 2, null, "Personal");

        // Filter and sort
        List<Main.TaskView> filteredTasks = Main.API.list(false, 2, 4, "work", "2024-01-31", "2024-01-01", null);

        // Verify filtering and sorting
        assertEquals(2, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).title);
        assertEquals("Task C", filteredTasks.get(1).title);

        // Check summary
        String summary = Main.API.summarize(filteredTasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n3|Task C|4|2024-01-10|false|work", summary);
    }

    @Test
    public void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Priority", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Test normal creation
        int id = Main.API.create("Valid Task", 3, "2024-01-10");
        assertNotNull(id);
    }
}