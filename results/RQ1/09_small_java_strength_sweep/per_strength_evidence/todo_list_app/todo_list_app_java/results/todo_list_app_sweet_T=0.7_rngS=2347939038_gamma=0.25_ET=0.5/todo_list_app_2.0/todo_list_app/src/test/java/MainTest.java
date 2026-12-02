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
        assertFalse(Main.API.list(null, null, null, null, null, null, null).stream()
                .anyMatch(taskView -> taskView.id == taskId2));

        // Verify task update
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.stream().anyMatch(taskView -> taskView.id == taskId1 &&
                                                      taskView.title.equals("Updated Task A") &&
                                                      taskView.priority == 2 &&
                                                      taskView.dueIso.equals("2024-02-10") &&
                                                      taskView.tagsCsv.equals("updatedtag")));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks for testing
        Main.API.create("Task C", 3, "2024-01-15", "Work");
        Main.API.create("Task D", 4, "2024-02-15", "Personal");
        Main.API.create("Task E", 2, null, "Work");

        // Toggle completion
        Main.API.setCompleted(1, true);
        Main.API.setCompleted(2, false);

        // Filter by completed status
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBeforeFebTasks = Main.API.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(1, dueBeforeFebTasks.size());

        // Complex filter
        List<Main.TaskView> complexFilteredTasks = Main.API.list(false, 1, 4, "personal", "2024-02-15", "2024-02-15", null);
        assertEquals(1, complexFilteredTasks.size());
        assertEquals(2, complexFilteredTasks.get(0).id);
    }

    @Test
    void testSorting() {
        // Create tasks for testing
        Main.API.create("Task F", 3, "2024-01-20", "Urgent");
        Main.API.create("Task G", 4, "2024-01-15", "Normal");
        Main.API.create("Task H", 4, "2024-01-15", "High");
        Main.API.create("Task I", 2, null, "Low");

        // Default sort order: dueDate (asc, nulls last), priority (desc), id (asc)
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("2024-01-15", sortedTasks.get(0).dueIso);
        assertEquals(4, sortedTasks.get(0).priority);
        assertEquals(2, sortedTasks.get(0).id);

        assertEquals("2024-01-15", sortedTasks.get(1).dueIso);
        assertEquals(4, sortedTasks.get(1).priority);
        assertEquals(3, sortedTasks.get(1).id);

        assertEquals("2024-01-20", sortedTasks.get(2).dueIso);
        assertEquals(3, sortedTasks.get(2).priority);
        assertEquals(4, sortedTasks.get(2).id);

        assertNull(sortedTasks.get(3).dueIso);
        assertEquals(2, sortedTasks.get(3).priority);
        assertEquals(5, sortedTasks.get(3).id);
    }

    @Test
    void testSummarize() {
        // Create tasks for testing
        Main.API.create("Task J", 4, "2024-03-01", "Project", "Meeting");
        Main.API.create("Task K", 2, null, "Study");

        // Summarize tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Updated Task A|2|2024-02-10|true|updatedtag\n" +
                               "2|Task D|4|2024-02-15|false|personal\n" +
                               "3|Task E|2||false|work\n" +
                               "4|Task F|3|2024-01-20|false|urgent\n" +
                               "5|Task G|4|2024-01-15|false|normal\n" +
                               "6|Task H|4|2024-01-15|false|high\n" +
                               "7|Task I|2||false|low\n" +
                               "8|Task J|4|2024-03-01|false|meeting,project\n" +
                               "9|Task K|2||false|study";

        assertEquals(expectedSummary, summary);
    }
}