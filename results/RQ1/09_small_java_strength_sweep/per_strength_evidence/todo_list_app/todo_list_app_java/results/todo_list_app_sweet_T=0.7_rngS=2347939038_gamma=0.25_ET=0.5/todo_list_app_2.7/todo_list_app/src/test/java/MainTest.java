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

        // Validate task IDs are unique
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
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        // Edit task
        Main.API.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Updated Tag");

        // Verify task is updated
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = tasks.stream().filter(task -> task.id == taskId1).findFirst().orElse(null);
        assertNotNull(updatedTask);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-02-10", updatedTask.dueIso);
        assertEquals("updated tag", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(taskId2);

        // Verify task is deleted
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertFalse(tasks.stream().anyMatch(task -> task.id == taskId2));

        // Verify task 1 still exists
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        int taskId1 = Main.API.create("Task C", 2, "2024-01-15", "Work");
        int taskId2 = Main.API.create("Task D", 4, "2024-02-20", "Home");
        Main.API.setCompleted(taskId1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeMarch15Tasks = Main.API.list(null, null, null, null, "2024-03-15", null, null);
        assertEquals(2, dueBeforeMarch15Tasks.size());

        List<Main.TaskView> dueAfterJanuary15Tasks = Main.API.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, dueAfterJanuary15Tasks.size());

        // Combine filters
        List<Main.TaskView> filteredTasks = Main.API.list(true, 2, 4, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals(taskId1, filteredTasks.get(0).id);
    }

    @Test
    void testSorting() {
        Main.API.create("Task E", 3, "2024-02-20", "Tag1");
        Main.API.create("Task F", 4, null, "Tag2");
        Main.API.create("Task G", 4, "2024-02-20", "Tag3");
        Main.API.create("Task H", 1, "2024-02-20", "Tag4");

        // Default sorting: due asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals(2, sortedTasks.get(0).id); // Task B (null due date)
        assertEquals(4, sortedTasks.get(1).id); // Task G (same due date, higher priority)
        assertEquals(1, sortedTasks.get(2).id); // Task A (same due date, lower priority but higher id)
        assertEquals(3, sortedTasks.get(3).id); // Task E (same due date, lower priority but lower id)

        // Custom sortSpec can be added here if needed
    }

    @Test
    void testSummarize() {
        Main.API.create("Task I", 2, "2024-01-30", "TagA");
        Main.API.create("Task J", 4, "2024-02-30", "TagB");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|4|2024-02-10|true|updated tag\n" +
                               "2|Task B|5||true|home\n" +
                               "3|Task C|2|2024-01-15|true|work\n" +
                               "4|Task D|4|2024-02-20|false|home\n" +
                               "5|Task E|3|2024-02-20|false|tag1\n" +
                               "6|Task F|4||false|tag2\n" +
                               "7|Task G|4|2024-02-20|false|tag3\n" +
                               "8|Task H|1|2024-02-20|false|tag4\n" +
                               "9|Task I|2|2024-01-30|false|taga\n" +
                               "10|Task J|4|2024-02-30|false|tagb";
        assertEquals(expectedSummary, summary);
    }
}