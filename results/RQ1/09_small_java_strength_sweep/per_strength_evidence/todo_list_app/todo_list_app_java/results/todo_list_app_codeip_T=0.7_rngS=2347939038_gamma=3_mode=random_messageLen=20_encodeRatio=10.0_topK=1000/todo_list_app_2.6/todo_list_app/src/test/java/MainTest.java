import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Verify IDs are immutable
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Task A Edited", 2, "2024-02-10", "Work", "Important");
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task A Edited", editedTask.title);
        assertEquals(2, editedTask.priority);
        assertEquals("2024-02-10", editedTask.dueIso);
        assertEquals("important,work", editedTask.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertNotEquals(taskId2, remainingTasks.get(0).id);

        // Validation failures
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
    }

    @Test
    void testCompletionAndFilters() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-03-10", "Work");

        // Toggle completion
        api.setCompleted(1, true);
        Main.TaskView completedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(1, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTaggedTasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(2, workTaggedTasks.size());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals("Task A Edited", lowPriorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-10", "2024-03-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Task C", dueTasks.get(0).title);
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-03-10", "Work");

        // List all tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());
        assertEquals("Task B", sortedTasks.get(0).title); // null dueDate, highest priority, lowest id
        assertEquals("Task A", sortedTasks.get(1).title); // 2024-01-10, middle priority
        assertEquals("Task C", sortedTasks.get(2).title); // 2024-03-10, lowest priority
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(1, true);

        // List all tasks with default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|true|urgent,work\n2|Task B|5|null|false|home", summary);
    }
}