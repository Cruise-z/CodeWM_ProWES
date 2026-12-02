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
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated Urgent");
        Main.Task updatedTask = api.findById(id1).orElseThrow(() -> new AssertionError("Task A not found"));
        assertEquals("Updated Task A", updatedTask.getTitle(), "Task A title should be updated");
        assertEquals(4, updatedTask.getPriority(), "Task A priority should be updated");
        assertEquals(LocalDate.parse("2024-02-15"), updatedTask.getDueDate(), "Task A due date should be updated");
        assertTrue(updatedTask.getTags().contains("updated urgent"), "Task A tags should be updated");

        // Delete task
        api.delete(id2);
        assertFalse(api.findById(id2).isPresent(), "Task B should be deleted");

        // Verify list empty
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty(), "List should be empty after deletion");
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-15", "Study"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage(), "Should throw exception for invalid priority");

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 3, "invalid-date", "Travel"));
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage(), "Should throw exception for invalid date format");

        // Blank title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-20", "Travel"));
        assertEquals("Title cannot be null or blank", exception.getMessage(), "Should throw exception for blank title");

        // Tag normalization
        int id = api.create("Task E", 2, null, " Clean ", " Exercise  ");
        Main.Task task = api.findById(id).orElseThrow(() -> new AssertionError("Task E not found"));
        assertTrue(task.getTags().contains("clean"), "Tag should be normalized to lower case");
        assertTrue(task.getTags().contains("exercise"), "Tag should be trimmed");
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        int id1 = api.create("Task F", 3, "2024-01-15", "Fitness");
        int id2 = api.create("Task G", 5, "2024-02-20", "Fitness");
        int id3 = api.create("Task H", 4, "2024-02-25", "Travel");

        // Set completion
        api.setCompleted(id1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "Only one task should be completed");
        assertEquals(id1, completedTasks.get(0).id, "Completed task should match");

        // Filter by tag
        List<Main.TaskView> fitnessTasks = api.list(null, null, null, "fitness", null, null, null);
        assertEquals(2, fitnessTasks.size(), "Two tasks should match tag 'Fitness'");

        // Filter by priority range
        List<Main.TaskView> priority4to5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, priority4to5Tasks.size(), "Two tasks should match priority range 4 to 5");

        // Filter by due bounds
        List<Main.TaskView> dueBeforeTasks = api.list(null, null, null, null, "2024-02-21", null, null);
        assertEquals(2, dueBeforeTasks.size(), "Two tasks should match due date before 2024-02-21");

        List<Main.TaskView> dueAfterTasks = api.list(null, null, null, null, null, "2024-02-19", null);
        assertEquals(2, dueAfterTasks.size(), "Two tasks should match due date after 2024-02-19");
    }

    @Test
    public void testSorting() {
        // Create tasks
        int id1 = api.create("Task I", 3, "2024-02-15", "Study");
        int id2 = api.create("Task J", 4, "2024-02-15", "Study");
        int id3 = api.create("Task K", 4, "2024-02-15", "Travel");
        int id4 = api.create("Task L", 4, null, "Travel");

        // List and sort tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size(), "Four tasks should be listed");

        // Verify sort order: dueDate asc (nulls last), priority desc, id asc
        assertEquals(id1, tasks.get(0).id, "Task I should be first due to earliest due date");
        assertEquals(id2, tasks.get(1).id, "Task J should be second due to higher priority");
        assertEquals(id3, tasks.get(2).id, "Task K should be third due to lower priority");
        assertEquals(id4, tasks.get(3).id, "Task L should be last due to null due date");
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int id1 = api.create("Task M", 3, "2024-02-15", "Study");
        int id2 = api.create("Task N", 4, null, "Travel");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size(), "Two tasks should be listed");

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals(
                "1|Task M|3|2024-02-15|false|study\n" +
                "2|Task N|4||false|travel",
                summary, "Summary should match expected format"
        );
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.all().stream()
                .filter(task -> task.getId() == id)
                .findFirst();
    }
}