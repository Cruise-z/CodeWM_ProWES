import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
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

        // Verify updated task
        Main.Task modifiedTask = api.findById(id1).orElse(null);
        assertNotNull(modifiedTask);
        assertEquals("Updated Task A", modifiedTask.getTitle());
        assertEquals(4, modifiedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), modifiedTask.getDueDate());
        assertTrue(modifiedTask.getTags().containsAll(Set.of("updatedtag1", "updatedtag2")));

        // Verify list ordering with null due date should go last
        List<Main.TaskView> list = api.list(null, null, null, null, null, null, null);
        assertEquals(2, list.size());
        assertEquals(id2, list.get(0).id); // id2 will have a null due date should go last based on comparator

        // Verify filtering by completed
        api.setCompleted(id2, true);
        list = api.list(true, null, null, null, null, null, null);
        assertEquals(1, list.size());
        assertEquals(id2, list.get(0).id);

        // Verify filtering by tag
        list = api.list(null, null, null, "UpdatedTag1", null, null, null);
        assertEquals(1, list.size());
        assertEquals(id1, list.get(0).id);

        // Verify filtering by priority range
        list = api.list(null, 4, 4, null, null, null, null);
        assertEquals(1, list.size());
        assertEquals(id1, list.get(0).id);

        // Verify filtering by dueBefore and dueAfter
        list = api.list(null, null, null, null, "2024-02-15", "2024-01-31", null);
        assertEquals(1, list.size());
        assertEquals(id1, list.get(0).id);

        // Verify deterministic summarization
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals("3|Updated Task A|4|2024-02-15|false|updatedtag1,updatedtag2\n2|Task B|5|null|true|home", summary);

        // Delete task
        api.delete(id1);
        assertNotNull(api.findById(id2).orElse(null));
        assertNull(api.findById(id1).orElse(null));
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 4, "not_a_date", "UpdatedTag1", "UpdatedTag2");
        });
        assertEquals("Invalid date format, expected isoLocalDate. Provided: not_a_date", exception.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.all().stream().filter(task -> task.getId() == id).findFirst();
    }
}