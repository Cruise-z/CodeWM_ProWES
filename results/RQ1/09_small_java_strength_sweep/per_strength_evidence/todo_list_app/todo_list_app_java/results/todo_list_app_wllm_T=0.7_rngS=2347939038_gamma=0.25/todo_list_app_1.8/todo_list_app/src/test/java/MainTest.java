import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateEditDelete() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Tag");
        api.edit(id2, null, 3, null, "Another Tag");

        // Verify edit
        Main.TaskView updatedTaskA = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task A not found"));

        Main.TaskView updatedTaskB = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id2)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task B not found"));

        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("updated tag", updatedTaskA.tagsCsv);

        assertEquals("Task B", updatedTaskB.title);
        assertEquals(3, updatedTaskB.priority);
        assertNull(updatedTaskB.dueIso);
        assertEquals("another tag", updatedTaskB.tagsCsv);

        // Delete task
        api.delete(id1);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == id1));
    }

    @Test
    void testSetCompletedAndFilter() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Set completion
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // Filter by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertFalse(incompleteTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertTrue(workTasks.get(0).tagsCsv.contains("work"));

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(5, highPriorityTasks.get(0).priority);

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-01-31", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-01-09", null);
        assertEquals(2, dueAfterTasks.size());

        // Combine filters
        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "home", "2024-02-01", "2024-01-01", null);
        assertEquals(1, filteredTasks.size());
        assertFalse(filteredTasks.get(0).completed);
        assertEquals(3, filteredTasks.get(0).priority);
        assertTrue(filteredTasks.get(0).tagsCsv.contains("home"));
        assertNull(filteredTasks.get(0).dueIso);
    }

    @Test
    void testSorting() {
        // Create tasks with varying attributes
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Personal");
        api.create("Task D", 4, "2024-01-10", "Work");

        // List tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify default sorting order: dueDate (asc, nulls last), priority (desc), id (asc)
        assertEquals("2024-01-09", tasks.get(0).dueIso);
        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(4, tasks.get(1).priority);
        assertEquals("2024-01-10", tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);
        assertNull(tasks.get(3).dueIso);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);

        // Summarize with completed task
        api.setCompleted(1, true);
        summary = api.summarize(api.list(null, null, null, null, null, null, null));
        expectedSummary = "1|Task A|3|2024-01-10|true|work,urgent\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format, expected ISO format yyyy-MM-dd"));

        // Test empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test tag normalization
        int id = api.create("Normalize Tags Task", 3, "2024-01-10", "Tag1 ", " tag2", " TAG3");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).stream()
                .filter(t -> t.id == id)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals("tag1,tag2,tag3", task.tagsCsv);

        // Test non-existent task edit
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Non-existent Task", 3, "2024-01-10");
        });
        assertEquals("Task not found", exception.getMessage());

        // Test non-existent task delete
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found", exception.getMessage());

        // Test non-existent task set completed
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.setCompleted(999, true);
        });
        assertEquals("Task not found", exception.getMessage());
    }
}