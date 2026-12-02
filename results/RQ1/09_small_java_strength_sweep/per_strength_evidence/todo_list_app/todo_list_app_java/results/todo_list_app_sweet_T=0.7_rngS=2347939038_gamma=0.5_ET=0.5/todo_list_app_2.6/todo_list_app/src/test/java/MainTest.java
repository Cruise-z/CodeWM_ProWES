import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testCrudOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "UpdatedTag");
        Main.TaskView editedTaskA = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.title);
        assertEquals(2, editedTaskA.priority);
        assertEquals("2024-02-15", editedTaskA.dueIso);
        assertEquals("updatedtag", editedTaskA.tagsCsv);

        // Delete task
        Main.API.delete(id2);
        List<Main.TaskView> tasksAfterDelete = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());
        assertEquals(id1, tasksAfterDelete.get(0).id);

        // Attempt to delete non-existent task
        Main.API.delete(999); // No exception should be thrown
    }

    @Test
    void testCompletionToggle() {
        // Create tasks
        int id1 = Main.API.create("Task C", 4, "2024-01-15", "Personal");
        int id2 = Main.API.create("Task D", 2, "2024-02-20", "Work");

        // Check initial state
        assertFalse(Main.API.list(null, null, null, null, null, null, null).get(0).completed);
        assertFalse(Main.API.list(null, null, null, null, null, null, null).get(1).completed);

        // Set completion
        Main.API.setCompleted(id1, true);
        assertTrue(Main.API.list(null, true, null, null, null, null, null).get(0).completed);

        // Unset completion
        Main.API.setCompleted(id2, true);
        Main.API.setCompleted(id2, false);
        assertFalse(Main.API.list(null, true, null, null, null, null, null).get(0).completed);
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        Main.API.create("Task E", 1, "2024-01-15", "Personal");
        Main.API.create("Task F", 3, "2024-02-15", "Work");
        Main.API.create("Task G", 2, "2024-02-15", "Personal", "Important");
        Main.API.create("Task H", 4, "2024-02-15", "Work");
        Main.API.create("Task I", 5, null, "Personal");
        Main.API.create("Task J", 2, "2024-02-15", "Personal", "Important");
        Main.API.create("Task K", 2, "2024-02-15", "Personal");

        // Filter by completed
        Main.API.setCompleted(2, true);
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2to4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(4, priority2to4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueTasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(4, dueTasks.size());

        // Default sort order: due date asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> allTasksSorted = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(7, allTasksSorted.size());
        assertEquals("2024-01-15", allTasksSorted.get(0).dueIso); // Task E
        assertEquals(null, allTasksSorted.get(6).dueIso);       // Task I
        assertEquals(5, allTasksSorted.get(6).priority);
    }

    @Test
    void testSummarize() {
        // Create tasks
        Main.API.create("Task L", 1, "2024-01-15", "Personal");
        Main.API.create("Task M", 3, "2024-02-15", "Work");
        Main.API.create("Task N", 2, "2024-02-15", "Personal", "Important");

        // List and summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        // Expected summary format: "id|title|priority|due|done|tags..."
        String expectedSummary = "1|Task L|1|2024-01-15|false|personal\n" +
                               "2|Task M|3|2024-02-15|false|work\n" +
                               "3|Task N|2|2024-02-15|false|important,personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () ->
                Main.API.create("Invalid Task", 6, "2024-01-15"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid due date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () ->
                Main.API.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected ISO format (yyyy-MM-dd)", dateException.getMessage());

        // Empty title
        Exception emptyTitleException = assertThrows(IllegalArgumentException.class, () ->
                Main.API.create("", 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", emptyTitleException.getMessage());

        // Null title
        Exception nullTitleException = assertThrows(IllegalArgumentException.class, () ->
                Main.API.create(null, 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", nullTitleException.getMessage());
    }
}