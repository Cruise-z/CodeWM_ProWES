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

        // Assert deterministic IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-11", "Shopping");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create task with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-12", "Travel");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt to create task with invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 2, "invalid-date", "Workout");
        });
        assertEquals("Invalid date format", exception.getMessage());

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-01-15", "Work", "Important");
        Main.Task updatedTask = api.repository.findById(taskId1).orElseThrow(() -> new AssertionError("Task not found"));
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(2, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-01-15"), updatedTask.getDueDate());
        assertEquals(Set.of("important", "work"), updatedTask.getTags());

        // Delete task
        api.delete(taskId2);
        assertFalse(api.repository.findById(taskId2).isPresent());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-12", "Shopping");
        api.create("Task D", 1, "2024-01-09", "Travel");

        // Toggle completion
        api.setCompleted(2, true);
        assertTrue(api.repository.findById(2).orElseThrow(() -> new AssertionError("Task not found")).isCompleted());

        // Filter and sort tasks
        List<Main.TaskView> tasks = api.list(false, 2, 5, "work", "2024-01-15", "2024-01-09", null);

        // Assert correct ordering and filtering
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals(false, taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-12", "Shopping");
        api.create("Task D", 1, "2024-01-09", "Travel");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert deterministic summary format
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n" +
                               "2|Task B|5|null|false|home\n" +
                               "3|Task C|2|2024-01-12|false|shopping\n" +
                               "4|Task D|1|2024-01-09|false|travel";
        assertEquals(expectedSummary, summary);
    }
}