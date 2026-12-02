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

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-15", "Work", "Important");

        // Delete task
        api.delete(taskId2);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.edit(taskId2, "Should Fail", 5, "2024-01-20"));
        assertEquals("Task not found", exception.getMessage());

        // Validation failures
        Exception invalidTitleException = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-20"));
        assertEquals("Title cannot be null or blank", invalidTitleException.getMessage());

        Exception invalidPriorityException = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-20"));
        assertEquals("Priority must be between 1 and 5", invalidPriorityException.getMessage());

        Exception invalidDateException = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));
        assertEquals("Invalid date format: invalid-date", invalidDateException.getMessage());

        // Assert id immutability
        assertEquals(taskId1, api.list(null, null, null, null, null, null, null).get(0).id);
    }

    @Test
    public void testCompletionAndFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-05", "Work", "Personal");

        // Toggle completion
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-11", null);
        assertEquals(1, dueBoundTasks.size());
        assertEquals(1, dueBoundTasks.get(0).id);
    }

    @Test
    public void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-05", "Work", "Personal");

        // Default sorting
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, defaultSortedTasks.size());
        assertEquals(3, defaultSortedTasks.get(0).id); // Due date 2024-01-05
        assertEquals(1, defaultSortedTasks.get(1).id); // Due date 2024-01-10
        assertEquals(2, defaultSortedTasks.get(2).id); // Null due date

        // Custom sorting
        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "priority,asc,id,desc");
        assertEquals(3, customSortedTasks.size());
        assertEquals(2, customSortedTasks.get(0).id); // Priority 5
        assertEquals(1, customSortedTasks.get(1).id); // Priority 3
        assertEquals(3, customSortedTasks.get(2).id); // Priority 2
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-05", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "3|Task C|2|2024-01-05|false|personal,work\n" +
                                 "1|Task A|3|2024-01-10|false|urgent,work\n" +
                                 "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }
}