
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Call the main method to ensure initialization
        api = new Main.API();
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertNotEquals(id1, id2);

        // Check tasks exist
        assertNotNull(api.findById(id1).orElse(null));
        assertNotNull(api.findById(id2).orElse(null));

        // Edit tasks
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work");
        api.edit(id2, "Updated Task B", null, null, "Updated Home");

        // Verify edits
        Main.Task task1 = api.findById(id1).orElse(null);
        assertNotNull(task1);
        assertEquals("Updated Task A", task1.getTitle());
        assertEquals(4, task1.getPriority());
        assertEquals(LocalDate.parse("2024-02-15", DateTimeFormatter.ISO_LOCAL_DATE), task1.getDueDate());
        assertTrue(task1.getTags().contains("updated work"));

        Main.Task task2 = api.findById(id2).orElse(null);
        assertNotNull(task2);
        assertEquals("Updated Task B", task2.getTitle());
        assertFalse(task2.isCompleted()); // Ensure no change to other fields
        assertNull(task2.getDueDate());
        assertTrue(task2.getTags().contains("updated home"));

        // Delete tasks
        api.delete(id1);
        api.delete(id2);

        // Verify deletion
        assertFalse(api.findById(id1).isPresent());
        assertFalse(api.findById(id2).isPresent());
    }

    @Test
    public void testSetCompletedFilterAndSort() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Urgent");

        // Set completion
        api.setCompleted(2, true);

        // Verify completion
        Main.Task taskB = api.findById(2).orElse(null);
        assertNotNull(taskB);
        assertTrue(taskB.isCompleted());

        // Filter and sort tasks
        List<Main.TaskView> filteredTasks = api.list(
                null,    // completed
                3,       // minPriority
                null,    // maxPriority
                null,    // tag
                null,    // dueBeforeIso
                null,    // dueAfterIso
                null     // sortSpec
        );

        // Verify filtered tasks
        assertEquals(2, filteredTasks.size());

        // Verify sort order: due asc (nulls last), then priority desc, then id asc
        Main.TaskView taskA = filteredTasks.get(0);
        Main.TaskView taskC = filteredTasks.get(1);

        assertEquals("Task A", taskA.title);
        assertEquals(LocalDate.parse("2024-01-10", DateTimeFormatter.ISO_LOCAL_DATE), taskA.getDueDateFromIso());
        assertEquals(3, taskA.priority);

        assertEquals("Task C", taskC.title);
        assertEquals(LocalDate.parse("2024-02-15", DateTimeFormatter.ISO_LOCAL_DATE), taskC.getDueDateFromIso());
        assertEquals(4, taskC.priority);
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Urgent");

        // Set completion
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(
                null,    // completed
                null,    // minPriority
                null,    // maxPriority
                null,    // tag
                null,    // dueBeforeIso
                null,    // dueAfterIso
                null     // sortSpec
        );

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary content
        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                                "2|Task B|5||true|home\n" +
                                "3|Task C|4|2024-02-15|false|work,urgent";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate invalid priority
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("Invalid Priority Task", 6, "2024-01-10")
        );
        assertEquals("Invalid priority", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("Invalid Date Task", 3, "invalid-date")
        );
        assertEquals("Invalid date format", exception.getMessage());

        // Validate null title
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("   ", 3, "2024-01-10")
        );
        assertEquals("Title cannot be blank", exception.getMessage());

        // Validate normalization
        int id = api.create(" Normalize Task ", 4, "2024-02-15", " Tag1 ", " TAG1 ", " Tag2 ");
        Main.Task normalizedTask = api.findById(id).orElse(null);
        assertNotNull(normalizedTask);
        assertEquals("Normalize Task", normalizedTask.getTitle());
        assertTrue(normalizedTask.getTags().size() == 2);
        assertTrue(normalizedTask.getTags().contains("tag1"));
        assertTrue(normalizedTask.getTags().contains("tag2"));
    }

    @Test
    public void testReset() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 5, null);

        // Reset
        api.reset();

        // Verify store is empty
        assertTrue(api.all().isEmpty());
    }

    private List<Main.Task> all() {
        return api.all();
    }

    private Optional<Main.Task> findById(int id) {
        return api.findById(id);
    }
}