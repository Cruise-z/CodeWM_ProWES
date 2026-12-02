import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCRUDAndValidation() {
        // Create valid tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Assert ids are unique
        assertNotEquals(taskId1, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Invalid Priority");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-12", "Invalid Title");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date", "Invalid Date");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Updated");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(taskView -> taskView.id == taskId1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));

        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-01-15", updatedTask.dueIso);
        assertEquals("updated,work", updatedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).id);

        // Attempt to edit deleted task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId2, "Deleted Task", 3, "2024-01-20");
        });
        assertEquals("Task not found", exception.getMessage());

        // Attempt to delete non-existing task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.delete(999);
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2024-01-11", "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertTrue(workTasks.stream().anyMatch(taskView -> taskView.id == taskId1));
        assertTrue(workTasks.stream().anyMatch(taskView -> taskView.id == taskId3));

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertTrue(priorityTasks.stream().anyMatch(taskView -> taskView.id == taskId1));
        assertTrue(priorityTasks.stream().anyMatch(taskView -> taskView.id == taskId3));

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-10", "2024-01-11", null);
        assertEquals(2, dueTasks.size());
        assertTrue(dueTasks.stream().anyMatch(taskView -> taskView.id == taskId1));
        assertTrue(dueTasks.stream().anyMatch(taskView -> taskView.id == taskId2));

        // Default sorting (due asc, nulls last; then priority desc; then id asc)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals(taskId3, sortedTasks.get(0).id);
        assertEquals(taskId1, sortedTasks.get(1).id);
        assertEquals(taskId2, sortedTasks.get(2).id);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-09", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Task C|2|2024-01-09|false|work\n" +
                               "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|5|null|true|home";

        assertEquals(expectedSummary, summary);
    }
}