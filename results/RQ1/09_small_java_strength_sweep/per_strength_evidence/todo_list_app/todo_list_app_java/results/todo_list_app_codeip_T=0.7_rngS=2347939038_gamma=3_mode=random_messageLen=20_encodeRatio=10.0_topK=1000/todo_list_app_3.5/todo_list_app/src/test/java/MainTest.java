import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final Main.API api = new Main.API();

    @BeforeEach
    void setUp() {
        // Initialize before each test
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks with valid data
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1, "Task ID should start from 1");

        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2, "Next Task ID should be 2");

        // Attempt to create with invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2024-01-11", "Invalid");
        });

        // Attempt to create with invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "2024-13-11", "Invalid");
        });

        // Attempt to create with invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-12-11", "Invalid");
        });

        // Edit task and verify changes
        api.edit(taskId1, "Task A Edited", 2, null, "Important", "Workshop");
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null)
                                        .stream()
                                        .filter(tv -> tv.getId() == taskId1)
                                        .findFirst()
                                        .orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Task A Edited", editedTask.getTitle());
        assertEquals(2, editedTask.getPriority());
        assertTrue(editedTask.getTagsCsv().matches("important,workshop|workshop,important"));

        // Delete task and verify its absence
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).getId());

        // Attempt to delete non-existing task
        assertDoesNotThrow(() -> {
            api.delete(taskId2);
        });
    }

    @Test
    void testSetCompleted() {
        // Create tasks for testing
        int taskId1 = api.create("Complete Task A", 3, "2024-03-10", "Workshop");
        int taskId2 = api.create("Complete Task B", 4, null, "Urgent");

        // Verify initial completion status
        Main.TaskView taskView1 = getTaskViewById(taskId1);
        Main.TaskView taskView2 = getTaskViewById(taskId2);

        assertFalse(taskView1.isCompleted(), "Task A should initially be incomplete");
        assertFalse(taskView2.isCompleted(), "Task B should initially be incomplete");

        // Set completion status to true for Task A
        api.setCompleted(taskId1, true);
        taskView1 = getTaskViewById(taskId1);
        assertTrue(taskView1.isCompleted(), "Task A should now be marked as completed");

        // Set completion status to true for Task B
        api.setCompleted(taskId2, true);
        taskView2 = getTaskViewById(taskId2);
        assertTrue(taskView2.isCompleted(), "Task B should now be marked as completed");

        // Attempt to set completion status to true for non-existing task
        assertDoesNotThrow(() -> {
            api.setCompleted(taskId2 + 1, true);
        });
    }

    @Test
    void testFiltering() {
        // Create tasks for testing
        int taskId1 = api.create("Filtered Task A", 3, "2024-12-10", "Workshop", "Important");
        int taskId2 = api.create("Filtered Task B", 5, "2024-12-11", "Urgent");
        int taskId3 = api.create("Filtered Task C", 4, "2024-12-12", "Workshop", "Urgent");

        // Filter by completed (false)
        List<Main.TaskView> filteredTasks1 = api.list(false, null, null, null, null, null, null);
        assertEquals(3, filteredTasks1.size());
        assertTrue(filteredTasks1.stream().noneMatch(Main.TaskView::isCompleted), "All filtered tasks should be incomplete");

        // Filter by tag (lowercase 'workshop')
        List<Main.TaskView> filteredTasks2 = api.list(null, null, null, "workshop", null, null, null);
        assertEquals(2, filteredTasks2.size());
        assertTrue(filteredTasks2.stream().allMatch(tv -> tv.getTagsCsv().matches("workshop,.+|.+,.+,workshop")), "All filtered tasks should have 'workshop' tag");

        // Filter by priority range (3-5)
        List<Main.TaskView> filteredTasks3 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, filteredTasks3.size());
        assertTrue(filteredTasks3.stream().allMatch(tv -> tv.getPriority() >= 3 && tv.getPriority() <= 5), "All filtered tasks should have priority in range [3-5]");

        // Filter by due bounds (inclusive)
        List<Main.TaskView> filteredTasks4 = api.list(null, null, null, null, "2024-12-11", "2024-12-11", null);
        assertEquals(1, filteredTasks4.size());
        assertEquals(taskId2, filteredTasks4.get(0).getId());

        // Combined filters
        List<Main.TaskView> filteredTasks5 = api.list(false, 4, null, "Urgent", "2024-12-13", "2024-12-11", null);
        assertEquals(1, filteredTasks5.size());
        assertEquals(taskId2, filteredTasks5.get(0).getId());

        // Attempt to filter by non-existing tag
        List<Main.TaskView> filteredTasks6 = api.list(null, null, null, "NonExistingTag", null, null, null);
        assertEquals(0, filteredTasks6.size());
    }

    @Test
    void testSorting() {
        // Create tasks for testing
        int taskId1 = api.create("Sorting Task A", 3, "2024-12-10", "Workshop", "Important");
        int taskId2 = api.create("Sorting Task B", 5, null, "Urgent");
        int taskId3 = api.create("Sorting Task C", 4, "2024-12-12", "Workshop", "Urgent");
        int taskId4 = api.create("Sorting Task D", 4, "2024-12-12", "Workshop", "Urgent");

        // Sort by default comparator
        List<Main.TaskView> sortedTasks1 = api.list(null, null, null, null, null, null, null);

        assertEquals(taskId2, sortedTasks1.get(0).getId()); // Null due date, highest priority
        assertEquals(taskId1, sortedTasks1.get(1).getId()); // Lowest priority
        assertEquals(taskId3, sortedTasks1.get(2).getId()); // Highest priority, lowest id first
        assertEquals(taskId4, sortedTasks1.get(3).getId()); // Highest priority, higher id second

        // Attempt to provide a custom sort spec (not implemented, uses default)
        List<Main.TaskView> sortedTasks2 = api.list(null, null, null, null, null, null, "CustomSpec");

        assertEquals(taskId2, sortedTasks2.get(0).getId()); // Same order expected, default comparator used
        assertEquals(taskId1, sortedTasks2.get(1).getId());
        assertEquals(taskId3, sortedTasks2.get(2).getId());
        assertEquals(taskId4, sortedTasks2.get(3).getId());

        // Verify default sorting behavior remains consistent across tests
        assertEquals(sortedTasks1, sortedTasks2);
    }

    @Test
    void testSummarize() {
        // Create tasks for testing
        int taskId1 = api.create("Summary Task A", 3, "2024-12-10", "Workshop", "Important");
        int taskId2 = api.create("Summary Task B", 5, null, "Urgent");

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Build expected summary strings
        StringBuilder expectedSummaryBuilder = new StringBuilder();
        expectedSummaryBuilder.append(taskId2).append("|Summary Task B|5||false|urgent").append(System.lineSeparator()); // Task A has a null due date, Task B should come first
        expectedSummaryBuilder.append(taskId1).append("|Summary Task A|3|2024-12-10|false|important,workshop").append(System.lineSeparator());

        // Get actual summary and verify against expected
        String expectedSummary = expectedSummaryBuilder.toString().stripTrailing();
        String actualSummary = api.summarize(allTasks).stripTrailing();

        assertEquals(expectedSummary, actualSummary, "Summaries should match exactly");
    }

    private Main.TaskView getTaskViewById(int taskId) {
        return api.list(null, null, null, null, null, null, null)
                  .stream()
                  .filter(tv -> tv.getId() == taskId)
                  .findFirst()
                  .orElseThrow(() -> new AssertionError("Task with ID " + taskId + " was not found"));
    }
}