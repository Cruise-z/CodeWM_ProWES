import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Arrays;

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

        // Validate IDs are unique and immutable
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-12");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-12");
        });
        assertTrue(exception.getMessage().contains("Title cannot be blank"));

        // Attempt to create task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 3, "2024-01-32");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        // Edit task with new values
        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Personal", "Important");
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == taskId1).findFirst().orElseThrow();
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-01-15", editedTask.dueIso);
        assertTrue(editedTask.tagsCsv.contains("personal"));
        assertTrue(editedTask.tagsCsv.contains("important"));

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> tasksAfterDelete = api.list(null, null, null, null, null, null, null);
        assertFalse(tasksAfterDelete.stream().anyMatch(task -> task.id == taskId2));

        // Ensure id immutability
        Exception editException = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(3, "Task C", 3, "2024-01-12");
        });
        assertTrue(editException.getMessage().contains("Task with id 3 not found"));
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks for testing
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, "2023-12-31", "Home");
        int taskId3 = api.create("Task C", 2, "2023-01-01", "Personal", "Fun");

        // Toggle completion
        api.setCompleted(taskId2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> mediumHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> tasksIn2023 = api.list(null, null, null, null, "2023-12-31", "2023-01-01", null);
        assertEquals(2, tasksIn2023.size());

        // Default sorting
        List<Main.TaskView> tasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksSorted.size());
        assertEquals(3, tasksSorted.get(0).id); // Personal, due 2023-01-01
        assertEquals(2, tasksSorted.get(1).id); // Home, due 2023-12-31
        assertEquals(1, tasksSorted.get(2).id); // Work, due 2024-01-10
    }

    @Test
    public void testDeterministicSummarizer() {
        // Create tasks for summarizing
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2023-01-01", "Personal", "Fun");

        // Toggle completion for some tasks
        api.setCompleted(taskId2, true);

        // Generate summary
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "3|Task C|2|2023-01-01|false|fun,personal",
                "2|Task B|5|null|true|home",
                "1|Task A|3|2024-01-10|false|urgent,work"
        );

        assertEquals(expectedSummary, summary);
    }
}