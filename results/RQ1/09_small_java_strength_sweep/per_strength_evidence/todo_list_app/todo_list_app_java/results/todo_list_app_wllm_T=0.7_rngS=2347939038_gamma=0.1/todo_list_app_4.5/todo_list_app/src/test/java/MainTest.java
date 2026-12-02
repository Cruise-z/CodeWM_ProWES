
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
    public void testCRUDOperations() {
        // Create Task
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A not found");
        assertNotNull(api.findById(id2).orElse(null), "Task B not found");

        // Edit Task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");
        assertNotNull(api.findById(id1).orElse(null), "Updated Task A not found");
        assertEquals("Updated Task A", api.findById(id1).get().getTitle(), "Title of Task A not updated correctly");
        assertEquals(LocalDate.parse("2024-02-15"), api.findById(id1).get().getDueDate(), "Due date of Task A not updated correctly");
        assertTrue(api.findById(id1).get().getTags().contains("updated"));
        assertTrue(api.findById(id1).get().getTags().contains("normal"));

        // Delete Task
        api.delete(id2);
        assertNull(api.findById(id2).orElse(null), "Task B should be deleted");
    }

    @Test
    public void testCompletionToggle() {
        int id = api.create("Task C", 2, "2024-02-01", "Study");

        // Verify creation
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertFalse(api.findById(id).get().isCompleted(), "Task C should not be completed initially");

        // Set to completed
        api.setCompleted(id, true);
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertTrue(api.findById(id).get().isCompleted(), "Task C should be completed now");

        // Set to not completed
        api.setCompleted(id, false);
        assertNotNull(api.findById(id).orElse(null), "Task C not found");
        assertFalse(api.findById(id).get().isCompleted(), "Task C should not be completed now");
    }

    @Test
    public void testFilterOperations() {
        int id1 = api.create("Task D", 4, "2024-02-25", "Travel");
        int id2 = api.create("Task E", 1, "2024-02-30", "Travel", "Urgent");
        int id3 = api.create("Task F", 2, null, "Study");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task D not found");
        assertNotNull(api.findById(id2).orElse(null), "Task E not found");
        assertNotNull(api.findById(id3).orElse(null), "Task F not found");

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size(), "There should be 3 incomplete tasks");

        // Filter by tag
        List<Main.TaskView> travelTasks = api.list(null, null, null, "Travel", null, null, null);
        assertEquals(2, travelTasks.size(), "There should be 2 tasks tagged with Travel");

        // Filter by priority range
        List<Main.TaskView> priority1to3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1to3Tasks.size(), "There should be 2 tasks with priority between 1 and 3");

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-30", null, null);
        assertEquals(2, dueBeforeTasks.size(), "There should be 2 tasks due before 2024-02-30");

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-25", null);
        assertEquals(2, dueAfterTasks.size(), "There should be 2 tasks due after 2024-02-25");
    }

    @Test
    public void testSortingOperations() {
        int id1 = api.create("Task G", 4, "2024-02-25", "Travel");
        int id2 = api.create("Task H", 4, "2024-02-30", "Travel");
        int id3 = api.create("Task I", 4, "2024-02-30", "Study");
        int id4 = api.create("Task J", 4, null, "Travel");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task G not found");
        assertNotNull(api.findById(id2).orElse(null), "Task H not found");
        assertNotNull(api.findById(id3).orElse(null), "Task I not found");
        assertNotNull(api.findById(id4).orElse(null), "Task J not found");

        // Verify sort order: dueDate asc (nulls last), priority desc, id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size(), "There should be 4 tasks sorted correctly");
        assertEquals(id4, sortedTasks.get(0).getId(), "Task J should be first due to null due date");
        assertEquals(id1, sortedTasks.get(1).getId(), "Task G should be second");
        assertEquals(id2, sortedTasks.get(2).getId(), "Task H should be third");
        assertEquals(id3, sortedTasks.get(3).getId(), "Task I should be last");
    }

    @Test
    public void testSummarizeOperation() {
        int id1 = api.create("Task K", 4, "2024-02-25", "Travel");
        int id2 = api.create("Task L", 4, "2024-02-30", "Travel");
        int id3 = api.create("Task M", 4, null, "Study");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task K not found");
        assertNotNull(api.findById(id2).orElse(null), "Task L not found");
        assertNotNull(api.findById(id3).orElse(null), "Task M not found");

        // Verify list summarization
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertNotNull(summary, "Summary should not be null");
        assertEquals(
            "1|Task K|4|2024-02-25|false|travel\n" +
            "2|Task L|4|2024-02-30|false|travel\n" +
            "3|Task M|4||false|study",
            summary,
            "Summary string does not match expected output"
        );
    }

    @Test
    public void testValidationFailures() {
        // Invalid Title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 4, "2024-02-30"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid Due Date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 4, "invalid-date"));
        assertEquals("Invalid date format, expected ISO-8601 yyyy-MM-dd", exception.getMessage());

        // Invalid Priority
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task P", 6, "2024-02-31"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Tag Normalization with empty tags
        assertEquals(
            Collections.emptySortedSet(),
            new Main.Validator().normalizeTags(), // Passing no tags to check normalization
            "Normalizing empty tags should result in an empty Set"
        );

        // Tag Normalization with null tags
        assertEquals(
            Collections.emptySortedSet(),
            new Main.Validator().normalizeTags((String[])null), // Passing null as a variable argument
            "Normalizing null tags should result in an empty Set"
        );
    }

    private Optional<Main.Task> findById(int id) {
        return api.all().stream().filter(task -> task.getId() == id).findFirst();
    }
}