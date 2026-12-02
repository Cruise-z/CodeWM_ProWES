import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;
    private final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Initialize the runtime
        api = new Main.API();       // Initialize API
        api.reset();                // Ensure clean state before each test
    }

    @Test
    void testCrudAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "home");

        // Validate IDs
        assertEquals(1, id1, "First task should have ID 1");
        assertEquals(2, id2, "Second task should have ID 2");

        // Edit tasks
        api.edit(id1, "Updated Task A", null, "2024-02-15", "UpdatedTag");
        Main.Task updatedTaskA = api.repository.findById(id1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("updated task a", updatedTaskA.getTitle(), "Title should be updated and normalized");
        assertEquals(LocalDate.of(2024, 2, 15), updatedTaskA.getDueDate(), "Due date should be updated");
        assertTrue(updatedTaskA.getTags().contains("updatedtag"), "Tag should be added and normalized");

        // Delete a task
        api.delete(id2);
        Optional<Main.Task> deletedTask = api.repository.findById(id2);
        assertTrue(deletedTask.isEmpty(), "Deleted task should not be found");

        // Validate invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-11"));

        // Validate invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id1, "Updated Task A", null, "invalid-date", "UpdatedTag"));

        // Validate invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-11"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id1, "", null, null, "UpdatedTag"));

        // Validate id immutability
        assertEquals(id1, updatedTaskA.getId(), "Task ID should remain unchanged after update");
    }

    @Test
    void testCompletionToggleAndFilterSorting() {
        // Create tasks
        int id1 = api.create("Task C", 4, "2024-02-20", "Office");
        int id2 = api.create("Task D", 2, "2024-02-19", "Office");
        int id3 = api.create("Task E", 4, null, "Personal");

        // Complete tasks
        api.setCompleted(id1, true);
        api.setCompleted(id2, true);

        // List tasks
        List<Main.TaskView> filteredTasks = api.list(
                null,                  // completed
                2,                     // minPriority
                4,                     // maxPriority
                "office",              // tag
                null,                  // dueBeforeIso
                null,                  // dueAfterIso
                null                   // sortSpec
        );

        assertEquals(2, filteredTasks.size(), "Two office tasks should be returned");

        // Validate sort order: completed true, due date asc (with nulls last), priority desc, id asc
        assertEquals(id2, filteredTasks.get(0).id, "Task with earlier due date should be first");
        assertEquals(id1, filteredTasks.get(1).id, "Task with later due date should be second");

        // Summarize tasks
        String summary = api.summarize(filteredTasks);
        assertEquals(
                id2 + "|Task D|2|2024-02-19|true|office" + "\n" +
                id1 + "|updated task a|4|2024-02-15|true|updatedtag",
                summary,
                "Summarized output does not match expected output"
        );
    }
}