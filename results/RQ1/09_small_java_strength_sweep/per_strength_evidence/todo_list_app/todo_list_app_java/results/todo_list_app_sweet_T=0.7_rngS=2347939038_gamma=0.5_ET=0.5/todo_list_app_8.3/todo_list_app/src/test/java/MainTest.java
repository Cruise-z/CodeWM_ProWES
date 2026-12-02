import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Initialize without side effects
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testLifecycle() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incremental
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "UpdatedWork");
        Main.Task updatedTaskA = api.repository.findById(id1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTaskA.getTitle());
        assertEquals(4, updatedTaskA.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTaskA.getDueDate());
        assertTrue(updatedTaskA.getTags().contains("updatedwork"));

        // Complete a task
        api.setCompleted(id2, true);
        Main.Task completedTaskB = api.repository.findById(id2).orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(completedTaskB.isCompleted());

        // Delete a task
        api.delete(id1);
        assertFalse(api.repository.findById(id1).isPresent());

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, "UpdatedWork", null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals(id2, taskViews.get(0).id); // Note: id2 is not deleted

        // Summarize tasks
        String summary = api.summarize(taskViews);
        assertEquals("2|Task B|5||true|home", summary);
    }

    @Test
    void testValidation() {
        // Validate priority range
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 0, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate empty title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 2, null));
        assertEquals("Title cannot be blank", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 2, "invalid-date"));
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    @Test
    void testFilteringAndSorting() {
        // Create tasks
        api.create("Low Priority", 1, "2024-02-15", "Personal");
        api.create("Mid Priority", 3, "2024-02-14", "Work");
        api.create("High Priority", 5, null, "Urgent");
        api.create("Completed Task", 2, "2024-02-15", "Completed");
        api.setCompleted(4, true);

        // List tasks by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(false, completedTasks.get(0).completed);

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "worK", null, null, null);
        assertEquals(1, workTasks.size());
        assertTrue(workTasks.get(0).tagsCsv.contains("work"));

        // List tasks by priority range
        List<Main.TaskView> lowToMidPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMidPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> withinDueTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(2, withinDueTasks.size());

        // List tasks sorted by default comparator (dueDate ASC, priority DESC, id ASC)
        List<Main.TaskView> allSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(LocalDate.parse("2024-02-14"), LocalDate.parse(allSortedTasks.get(0).dueIso));
        assertEquals(LocalDate.parse("2024-02-15"), LocalDate.parse(allSortedTasks.get(1).dueIso));
        assertEquals(LocalDate.parse("2024-02-15"), LocalDate.parse(allSortedTasks.get(2).dueIso));
        assertEquals(null, allSortedTasks.get(3).dueIso);
        assertEquals(5, allSortedTasks.get(3).priority);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("First Task", 2, "2024-02-14", "Tag1");
        api.create("Second Task", 4, "2024-02-15", "Tag2");  // Complete this task for testing
        api.setCompleted(2, true);
        api.create("Third Task", 2, null, "Tag3");

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(taskViews);
        String expectedSummary = "1|First Task|2|2024-02-14|false|tag1\n" +
                               "2|Second Task|4|2024-02-15|true|tag2\n" +
                               "3|Third Task|2||false|tag3";
        assertEquals(expectedSummary, summary);
    }
}