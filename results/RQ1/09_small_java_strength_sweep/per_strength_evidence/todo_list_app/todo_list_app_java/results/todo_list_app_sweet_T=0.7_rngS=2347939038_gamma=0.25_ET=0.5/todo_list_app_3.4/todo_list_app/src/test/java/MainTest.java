import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create valid tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task IDs are unique
        assertNotEquals(taskId1, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-11");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt to create a task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Date Task", 4, "invalid-date");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());

        // Edit task with valid data
        Main.API.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Updated Tag");

        // Verify edit operation
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = tasks.stream()
                                         .filter(task -> task.id == taskId1)
                                         .findFirst()
                                         .orElseThrow(() -> new AssertionError("Task not found"));

        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(taskId2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertFalse(tasks.stream().anyMatch(task -> task.id == taskId2));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Set task 2 as completed
        Main.API.setCompleted(taskId2, true);

        // Verify task 2 is completed
        Main.TaskView task2 = Main.API.list(null, null, null, null, null, null, null).stream()
                                       .filter(task -> task.id == taskId2)
                                       .findFirst()
                                       .orElseThrow(() -> new AssertionError("Task not found"));
        assertTrue(task2.completed);

        // Filter by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> taggedTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals(taskId1, taggedTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priorityFilteredTasks = Main.API.list(null, 3, 4, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(taskId1, priorityFilteredTasks.get(0).id);

        // Filter by due date bounds
        List<Main.TaskView> dueDateFilteredTasks = Main.API.list(null, null, null, null, "2024-01-31", "2023-12-31", null);
        assertEquals(1, dueDateFilteredTasks.size());
        assertEquals(taskId1, dueDateFilteredTasks.get(0).id);
    }

    @Test
    void testSortingAndSummarization() {
        // Create tasks
        Main.API.create("Task C", 4, "2024-02-15", "Study");
        Main.API.create("Task D", 4, "2024-02-15", "Study");
        Main.API.create("Task E", 4, null, "Study");
        Main.API.create("Task F", 4, "2024-02-15", "Study");

        // List tasks and verify default sorting (dueDate ascending, nulls last, priority descending, id ascending)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("3|Task E||4|false|study", Main.API.summarize(tasks.get(0)));
        assertEquals("1|Task C|4|2024-02-15|false|study", Main.API.summarize(tasks.get(1)));
        assertEquals("4|Task F|4|2024-02-15|false|study", Main.API.summarize(tasks.get(2)));
        assertEquals("2|Task D|4|2024-02-15|false|study", Main.API.summarize(tasks.get(3)));

        // Summarize all tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "3|Task E||4|false|study\n" +
                                "1|Task C|4|2024-02-15|false|study\n" +
                                "4|Task F|4|2024-02-15|false|study\n" +
                                "2|Task D|4|2024-02-15|false|study";
        assertEquals(expectedSummary, summary);
    }
}