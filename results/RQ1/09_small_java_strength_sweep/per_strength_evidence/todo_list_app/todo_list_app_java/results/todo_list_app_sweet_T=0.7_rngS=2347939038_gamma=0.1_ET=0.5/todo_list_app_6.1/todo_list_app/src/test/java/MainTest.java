import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testFullAPIUsage() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null));
        assertNotNull(api.findById(id2).orElse(null));

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");

        // Verify edit
        Main.Task updatedTask = api.findById(id1).orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("updatedtag1"));
        assertTrue(updatedTask.getTags().contains("updatedtag2"));

        // Set completion
        api.setCompleted(id2, true);

        // Verify completion
        Main.Task completedTask = api.findById(id2).orElse(null);
        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());

        // List tasks by filter and sort
        List<Main.TaskView> list = api.list(null, 4, 5, "UpdatedTag1", "2024-12-31", null, null);
        assertEquals(1, list.size());
        assertEquals(id1, list.get(0).getId());

        // Summarize tasks
        String summary = api.summarize(list);
        assertEquals("1|Updated Task A|4|2024-02-15|false|updatedtag1,updatedtag2", summary);

        // Delete task
        api.delete(id1);
        assertFalse(api.findById(id1).isPresent());
    }

    @Test
    public void testValidation() {
        // Invalid Title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid Priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 0, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid Due Date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected isoLocalDate", exception.getMessage());

        // Tag Normalization
        int id = api.create("Task D", 4, "2024-02-15", " TAG1 ", " tag2 ");
        Main.Task task = api.findById(id).orElse(null);
        assertNotNull(task);
        assertTrue(task.getTags().contains("tag1"));
        assertTrue(task.getTags().contains("tag2"));
        assertEquals(2, task.getTags().size());
    }

    @Test
    public void testDefaultComparatorSorting() {
        api.create("Task E", 4, "2024-02-15", "A");
        api.create("Task F", 4, null, "B");
        api.create("Task G", 4, "2024-02-15", "C");
        api.create("Task H", 4, "2024-02-15", "D");

        List<Main.TaskView> list = api.list(null, null, null, null, null, null, null);
        assertEquals(4, list.size());
        assertEquals("3|Task F|4|null|false|b", createSummaryLine(list.get(0)));
        assertEquals("1|Task E|4|2024-02-15|false|a", createSummaryLine(list.get(1)));
        assertEquals("3|Task G|4|2024-02-15|false|c", createSummaryLine(list.get(2)));
        assertEquals("4|Task H|4|2024-02-15|false|d", createSummaryLine(list.get(3)));
    }

    private String createSummaryLine(Main.TaskView taskView) {
        return String.format("%d|%s|%d|%s|%b|%s",
                taskView.getId(), taskView.getTitle(), taskView.getPriority(),
                taskView.getDueIso(),
                taskView.isCompleted(),
                taskView.getTagsCsv());
    }
}