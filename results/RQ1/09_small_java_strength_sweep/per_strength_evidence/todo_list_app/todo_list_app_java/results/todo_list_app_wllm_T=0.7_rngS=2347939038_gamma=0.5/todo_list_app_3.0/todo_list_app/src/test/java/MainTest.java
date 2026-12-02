import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, taskId1, "First task should have ID 1");
        assertEquals(2, taskId2, "Second task should have ID 2");

        // Edit task
        api.edit(taskId1, "Updated Task A", 2, "2024-02-15", "Updated Tag");

        // Verify edit
        List<Main.TaskView> updatedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2|Updated Task A|2|2024-02-15|false|updated tag", updatedTasks.get(0).toString());

        // Delete task
        api.delete(taskId1);

        // Verify deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size(), "Only one task should remain after deletion");
        assertEquals("2|Task B|5|null|false|home", remainingTasks.get(0).toString());

        // Validate invalid creation
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 6, "invalid-date", "InvalidTag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank") ||
                   exception.getMessage().contains("Priority must be between 1 and 5") ||
                   exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testCompletionToggleFilteringSorting() {
        // Create tasks
        api.create("Task C", 4, "2024-02-01", "Personal");
        api.create("Task D", 2, "2024-02-02", "Work");
        api.create("Task E", 4, "2024-02-02", "Personal", "Important");

        // Toggle completion
        api.setCompleted(2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size(), "Only one task should be marked as completed");
        assertEquals("2|Task D|2|2024-02-02|true|work", completedTasks.get(0).toString());

        // List tasks by tag and due date bounds
        List<Main.TaskView> filteredTasks = api.list(null, 4, 4, "Personal", "2024-02-02", "2024-02-02", null);
        assertEquals(2, filteredTasks.size(), "Two tasks should match the filter criteria");
        assertEquals("3|Task E|4|2024-02-02|false|personal,important", filteredTasks.get(0).toString());

        // List tasks by default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("3|Task E|4|2024-02-02|false|personal,important", sortedTasks.get(0).toString());
        assertEquals("1|Task C|4|2024-02-01|false|personal", sortedTasks.get(1).toString());
        assertEquals("2|Task D|2|2024-02-02|true|work", sortedTasks.get(2).toString());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Summary Task A", 1, "2024-01-31");
        api.create("Summary Task B", 2, "2024-02-01");
        api.create("Summary Task C", 3, null);
        api.create("Summary Task D", 4, "2024-02-02");

        // List tasks
        List<Main.TaskView> taskViews = api.list(null, 1, 4, null, null, null, null);
        assertEquals(4, taskViews.size(), "Four tasks should be in the list");

        // Summarize
        String summary = api.summarize(taskViews);
        String expectedSummary = "1|Summary Task A|1|2024-01-31|false|\n"
                               + "2|Summary Task B|2|2024-02-01|false|\n"
                               + "3|Summary Task C|3|null|false|\n"
                               + "4|Summary Task D|4|2024-02-02|false|";

        assertEquals(expectedSummary, summary, "The summary string should match the expected output");
    }
}