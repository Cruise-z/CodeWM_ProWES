import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work", "Updated Urgent");

        // Verify edit
        Main.TaskView taskA = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task A not found after edit"));
        assertEquals("Updated Task A", taskA.title);
        assertEquals(4, taskA.priority);
        assertEquals("2024-02-15", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("updated work"));
        assertTrue(taskA.tagsCsv.contains("updated urgent"));

        // Delete task
        api.delete(id2);

        // Verify deletion
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDelete.size());

        // Attempt to edit deleted task
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.edit(id2, "Should Fail", 3, "2024-01-01"));
        assertEquals("Task not found", exception.getMessage());

        // Attempt to set completed status on deleted task
        Exception deleteException = assertThrows(IllegalArgumentException.class, () -> api.setCompleted(id2, true));
        assertEquals("Task not found", deleteException.getMessage());
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-02-01", "Work");

        // Set completion status
        api.setCompleted(2, true);

        // Verify completion
        Main.TaskView taskB = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == 2)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task B not found after setting completed"));
        assertTrue(taskB.completed);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeFeb5Tasks = api.list(null, null, null, null, "2024-02-05", null, null);
        assertEquals(2, dueBeforeFeb5Tasks.size());

        // Filter by due bounds with null due date
        List<Main.TaskView> dueAfterJan1Tasks = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(2, dueAfterJan1Tasks.size());

        // Filter by multiple criteria
        List<Main.TaskView> filteredTasks = api.list(false, 1, 5, "work", "2024-02-29", "2024-01-01", null);
        assertEquals(2, filteredTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-02-01", "Work");

        // List tasks with default sorting
        List<Main.TaskView> tasksDefault = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksDefault.size());
        assertEquals(2, tasksDefault.get(0).id); // Null due date comes first
        assertEquals(1, tasksDefault.get(1).id); // 2024-01-10 comes second
        assertEquals(3, tasksDefault.get(2).id); // 2024-02-01 comes last

        // List tasks with custom sorting (default sorting is used here, as per design)
        List<Main.TaskView> tasksCustom = api.list(null, null, null, null, null, null, "customSortSpec");
        assertEquals(3, tasksCustom.size());
        assertEquals(2, tasksCustom.get(0).id); // Null due date comes first
        assertEquals(1, tasksCustom.get(1).id); // 2024-01-10 comes second
        assertEquals(3, tasksCustom.get(2).id); // 2024-02-01 comes last
    }

    @Test
    void testValidation() {
        // Invalid priority
        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, "2024-01-01"));
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        // Invalid date format
        Exception dateException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 3, "invalid-date"));
        assertEquals("Invalid date format", dateException.getMessage());

        // Valid task creation
        int id = api.create("Valid Task", 3, "2024-01-01", "Valid Tag");
        assertNotNull(id);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-02-01", "Work");

        // Set completion status
        api.setCompleted(2, true);

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Verify summary content
        String expectedSummary = "2|Task B|5||true|home\n1|Task A|3|2024-01-10|false|work,urgent\n3|Task C|1|2024-02-01|false|work";
        assertEquals(expectedSummary, summary);
    }
}