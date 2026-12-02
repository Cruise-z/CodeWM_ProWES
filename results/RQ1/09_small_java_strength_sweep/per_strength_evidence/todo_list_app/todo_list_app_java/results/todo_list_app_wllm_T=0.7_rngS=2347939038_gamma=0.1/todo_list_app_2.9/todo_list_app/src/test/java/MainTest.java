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
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertNotNull(api.findById(id1).orElse(null), "Task A should exist");
        assertNotNull(api.findById(id2).orElse(null), "Task B should exist");

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated");
        Main.Task taskA = api.findById(id1).orElseThrow(() -> new AssertionError("Task A not found after update"));
        assertEquals("Updated Task A", taskA.getTitle(), "Task A title should be updated");
        assertEquals(4, taskA.getPriority(), "Task A priority should be updated");
        assertEquals(LocalDate.parse("2024-02-15"), taskA.getDueDate(), "Task A due date should be updated");
        assertTrue(taskA.getTags().contains("updated"), "Task A should contain updated tag");

        // Delete task
        api.delete(id2);
        assertFalse(api.findById(id2).isPresent(), "Task B should be deleted");
    }

    @Test
    public void testCompletionToggle() {
        int id = api.create("Task C", 2, "2024-02-20", "Chore");

        // Initially not completed
        assertFalse(api.findById(id).orElseThrow(() -> new AssertionError("Task C not found")).isCompleted(), "Task C should not be completed initially");

        // Set completed
        api.setCompleted(id, true);
        assertTrue(api.findById(id).orElseThrow(() -> new AssertionError("Task C not found")).isCompleted(), "Task C should be completed after setCompleted(true)");

        // Set incomplete
        api.setCompleted(id, false);
        assertFalse(api.findById(id).orElseThrow(() -> new AssertionError("Task C not found")).isCompleted(), "Task C should not be completed after setCompleted(false)");
    }

    @Test
    public void testFilteringAndSorting() {
        api.create("Task D", 3, "2024-02-15", "Work");
        api.create("Task E", 4, "2024-02-20", "Home");
        api.create("Task F", 4, "2024-02-20", "Chore");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(0, completedTasks.size(), "There should be no completed tasks");

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size(), "There should be one task with tag 'work'");
        assertEquals("Task D", workTasks.get(0).getTitle(), "Task D should match tag 'work'");

        // Filter by priority range
        List<Main.TaskView> priority4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(2, priority4Tasks.size(), "There should be two tasks with priority 4");

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-19", null, null);
        assertEquals(1, dueBeforeTasks.size(), "There should be one task due before 2024-02-19");
        assertEquals("Task D", dueBeforeTasks.get(0).getTitle(), "Task D should match due date before 2024-02-19");

        // Default sorting (dueDate asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size(), "There should be three tasks in total");
        assertEquals("Task D", sortedTasks.get(0).getTitle(), "Task D should be first due to earlier due date");
        assertEquals("Task E", sortedTasks.get(1).getTitle(), "Task E should be second due to same due date and higher priority");
        assertEquals("Task F", sortedTasks.get(2).getTitle(), "Task F should be last due to same due date and same priority but larger id");
    }

    @Test
    public void testSummarizer() {
        api.create("Task G", 5, "2024-03-10", "Study");
        api.create("Task H", 3, "2024-03-15", "Study", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task G|5|2024-03-10|false|study\n" +
                                "2|Task H|3|2024-03-15|false|important,study";
        assertEquals(expectedSummary, summary, "Summary should match expected format");
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        // Invalid priority
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> api.create("Task I", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        // Invalid due date
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> api.create("Task J", 3, "2024-31-02"));
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception3.getMessage());

        // Tag normalization
        int id = api.create("Task K", 4, "2024-02-25", "Study ", "Important ", "Study ");
        Main.Task taskK = api.findById(id).orElseThrow(() -> new AssertionError("Task K not found"));
        assertTrue(taskK.getTags().contains("study"), "Tag should be normalized to 'study'");
        assertTrue(taskK.getTags().contains("important"), "Tag should be normalized to 'important'");
    }
}