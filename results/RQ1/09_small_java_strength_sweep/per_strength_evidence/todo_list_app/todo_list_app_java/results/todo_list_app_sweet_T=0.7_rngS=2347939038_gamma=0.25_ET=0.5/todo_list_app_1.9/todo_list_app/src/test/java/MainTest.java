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
        assertEquals("Invalid date format, must be ISO yyyy-MM-dd", exception.getMessage());

        // Edit task with new details
        Main.API.edit(taskId1, "Updated Task A", 2, "2024-02-10", "UpdatedTag");

        // Delete a task
        Main.API.delete(taskId2);

        // Verify task deletion
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("updatedtag", tasks.get(0).tagsCsv);
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks for testing
        Main.API.create("Task C", 3, "2024-01-15", "School");
        Main.API.create("Task D", 4, "2024-01-20", "Work");
        Main.API.create("Task E", 2, "2024-01-12", "Home");

        // Set completion status
        Main.API.setCompleted(1, true);
        Main.API.setCompleted(2, false);

        // Filter by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task D", workTasks.get(0).title);

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBefore15Tasks = Main.API.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(1, dueBefore15Tasks.size());
        assertEquals("Task E", dueBefore15Tasks.get(0).title);

        List<Main.TaskView> dueAfter15Tasks = Main.API.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, dueAfter15Tasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks for sorting
        Main.API.create("Task F", 3, "2024-01-15", "School");
        Main.API.create("Task G", 4, "2024-01-20", "Work");
        Main.API.create("Task H", 2, "2024-01-12", "Home");
        Main.API.create("Task I", 3, null, "Personal"); // No due date

        // List tasks with default sorting (dueDate ascending, nulls last, priority descending, id ascending)
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task H", sortedTasks.get(0).title); // 2024-01-12, priority 2
        assertEquals("Task F", sortedTasks.get(1).title); // 2024-01-15, priority 3
        assertEquals("Task G", sortedTasks.get(2).title); // 2024-01-20, priority 4
        assertEquals("Task I", sortedTasks.get(3).title); // null due date, priority 3
    }

    @Test
    void testSummarize() {
        // Create tasks for summarizing
        Main.API.create("Task J", 3, "2024-01-15", "School");
        Main.API.create("Task K", 4, "2024-01-20", "Work");
        Main.API.create("Task L", 2, "2024-01-12", "Home");

        // List tasks with default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "3|Task L|2|2024-01-12|false|home\n" +
                                "1|Task J|3|2024-01-15|false|school\n" +
                                "2|Task K|4|2024-01-20|false|work";
        assertEquals(expectedSummary, summary);
    }
}