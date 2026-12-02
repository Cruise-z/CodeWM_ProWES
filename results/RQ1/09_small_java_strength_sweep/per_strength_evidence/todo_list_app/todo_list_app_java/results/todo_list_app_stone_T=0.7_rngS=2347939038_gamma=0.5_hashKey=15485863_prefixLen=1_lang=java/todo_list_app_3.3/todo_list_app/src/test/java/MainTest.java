import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API(); // Get the API instance
        api.reset(); // Reset the repository to ensure a clean state
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate created task IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");

        // Delete task
        api.delete(taskId2);

        // Attempt to delete a non-existing task
        assertThrows(IllegalArgumentException.class, () -> api.delete(taskId2));

        // Validate remaining tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(1, taskViews.size());
        assertEquals("Updated Task A", taskViews.get(0).title);
        assertEquals(2, taskViews.get(0).priority);
        assertEquals("2024-01-11", taskViews.get(0).dueIso);
    }

    @Test
    public void testSetCompletion() {
        int taskId = api.create("Task C", 4, "2024-01-12", "Personal");
        assertFalse(api.list(true, null, null, null, null, null, null).isEmpty()); // Initially not completed

        api.setCompleted(taskId, true);
        assertTrue(api.list(true, null, null, null, null, null, null).size() > 0); // Now completed

        api.setCompleted(taskId, false);
        assertFalse(api.list(true, null, null, null, null, null, null).isEmpty()); // Again not completed
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("Task D", 3, "2024-01-13", "Work");
        int taskId2 = api.create("Task E", 5, "2024-01-14", "Home", "Important");
        int taskId3 = api.create("Task F", 1, null, "Work"); // No due date

        List<Main.TaskView> filteredByCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(3, filteredByCompleted.size());

        List<Main.TaskView> filteredByTag = api.list(false, null, null, "home", null, null, null);
        assertEquals(1, filteredByTag.size());
        assertEquals(taskId2, filteredByTag.get(0).id);

        List<Main.TaskView> filteredByPriorityRange = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, filteredByPriorityRange.size());
        assertEquals(taskId1, filteredByPriorityRange.get(0).id);

        List<Main.TaskView> filteredByDueBounds = api.list(false, null, null, null, "2024-01-13", null, null);
        assertEquals(1, filteredByDueBounds.size());
        assertEquals(taskId1, filteredByDueBounds.get(0).id);

        List<Main.TaskView> filteredByMultipleCriteria = api.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, filteredByMultipleCriteria.size());
        assertEquals(taskId1, filteredByMultipleCriteria.get(0).id);
    }

    @Test
    public void testSorting() {
        int taskId1 = api.create("Task G", 3, "2024-01-16", "Work");
        int taskId2 = api.create("Task H", 5, "2024-01-15", "Home", "Important");
        int taskId3 = api.create("Task I", 1, null, "Work"); // No due date

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(3, taskViews.size());
        assertEquals(taskId3, taskViews.get(0).id); // Null due date first
        assertEquals(taskId1, taskViews.get(1).id); // Lower due date
        assertEquals(taskId2, taskViews.get(2).id); // Higher due date and higher priority

        List<Main.TaskView> taskViewsByPriority = api.list(false, null, null, null, null, null, "-priority");
        assertEquals(3, taskViewsByPriority.size());
        assertEquals(taskId3, taskViewsByPriority.get(2).id); // Null due date last
        assertEquals(taskId1, taskViewsByPriority.get(1).id); // Lower due date, lower priority
        assertEquals(taskId2, taskViewsByPriority.get(0).id); // Higher due date, highest priority

        List<Main.TaskView> taskViewsById = api.list(false, null, null, null, null, null, "-id");
        assertEquals(3, taskViewsById.size());
        assertEquals(taskId3, taskViewsById.get(2).id); // Higher ID last
        assertEquals(taskId1, taskViewsById.get(1).id); //
        assertEquals(taskId2, taskViewsById.get(0).id); //
    }

    @Test
    public void testSummarizer() {
        int taskId1 = api.create("Task J", 3, "2024-01-18", "Work");
        int taskId2 = api.create("Task K", 5, "2024-01-18", "Home", "Important");
        int taskId3 = api.create("Task L", 1, null, "Work"); // No due date

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);
        String expectedSummary =
                taskId3 + "|Task L|1||false|\n" +
                taskId1 + "|Task J|3|2024-01-18|false|work\n" +
                taskId2 + "|Task K|5|2024-01-18|false|important,home";
        assertEquals(expectedSummary, summary);

        api.setCompleted(taskId1, true);
        taskViews = api.list(true, null, null, null, null, null, null);
        summary = api.summarize(taskViews);
        expectedSummary = taskId1 + "|Task J|3|2024-01-18|true|work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task M", 0, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task N", 6, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task O", 3, "invalid-date"));

        int taskId = api.create("Task P", 3, "2024-01-18");
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "", 3, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task Q", 0, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task R", 6, "2024-01-18"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, "Task S", 3, "invalid-date"));

        assertDoesNotThrow(() -> api.edit(taskId, "Task T", 3, "2024-01-18", "Home", "Important"));
    }

    private void assertFalse(boolean condition) {
        assertEquals(false, condition);
    }

    private void assertTrue(boolean condition) {
        assertEquals(true, condition);
    }

    private void assertDoesNotThrow(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            throw new AssertionError("Expected to run without exception but got " + e.getMessage());
        }
    }
}