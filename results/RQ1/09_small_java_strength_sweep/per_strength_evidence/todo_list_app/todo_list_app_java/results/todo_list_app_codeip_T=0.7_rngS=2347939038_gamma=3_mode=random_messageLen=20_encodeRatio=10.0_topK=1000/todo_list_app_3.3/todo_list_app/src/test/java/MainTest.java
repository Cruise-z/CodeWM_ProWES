import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final Main.API api = new Main.API();

    @BeforeEach
    void setUp() {
        // Initialize before each test
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks with valid data
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Attempt to create task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-10"));

        // Attempt to create task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));

        // Edit task with valid data
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Workshop", "Important");

        // Delete task
        api.delete(taskId2);

        // Verify tasks after operations
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Updated Task A", tasks.get(0).getTitle());
        assertEquals(4, tasks.get(0).getPriority());
        assertEquals("2024-01-11", tasks.get(0).getDueIso());
        assertEquals("important,workshop", tasks.get(0).getTagsCsv());
    }

    @Test
    void testCompletionAndFilters() {
        // Create tasks
        api.create("Task C", 2, "2024-02-10", "Work");
        api.create("Task D", 5, "2024-03-10", "Home");
        api.create("Task E", 3, "2024-03-10", "Work");

        // Toggle completion status
        api.setCompleted(1, true);
        api.setCompleted(3, true);

        // Filter tasks by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(Main.TaskView::isCompleted));

        // Filter tasks by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("Task E", taggedTasks.get(0).getTitle());

        // Filter tasks by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Updated Task A", priorityTasks.get(0).getTitle());

        // Filter tasks by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-10", "2024-03-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task D", dueTasks.get(0).getTitle());
    }

    @Test
    void testSortingAndSummarization() {
        // Create tasks with mixed due dates
        api.create("Task F", 3, "2024-03-10", "Work");
        api.create("Task G", 5, "2024-03-10", "Work");
        api.create("Task H", 2, null, "Work");  // Task without due date

        // List all tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("H", sortedTasks.get(0).getTitle());  // Task H has no due date, should be first
        assertEquals("F", sortedTasks.get(1).getTitle());  // Task F has higher priority than G
        assertEquals("G", sortedTasks.get(2).getTitle());  // Task G comes last due to lower priority

        // Verify summarization
        String summary = api.summarize(sortedTasks);
        assertEquals("3|Task H|2||false|work\n1|Task F|3|2024-03-10|false|work\n2|Task G|5|2024-03-10|false|work", summary);
    }
}