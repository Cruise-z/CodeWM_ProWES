import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = Main.API.class;
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-01-11", "Workshop", "Important");

        // Delete task
        api.delete(taskId2);

        // Attempt to delete non-existing task
        assertThrows(IllegalArgumentException.class, () -> api.delete(taskId2));

        // Attempt to edit non-existing task
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Nonexistent Task", 1, "2024-01-12"));

        // Validation failures
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task D", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task E", 3, "invalid-date"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-12", "Workshop", "Important");

        // Set completion status
        api.setCompleted(1, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("work", taggedTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Updated Task A", priorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Updated Task A", dueTasks.get(0).title);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-12", "Workshop", "Important");

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);
        assertEquals("1|Updated Task A|4|2024-01-11|true|important,workshop\n2|Task B|5||false|home\n3|Task C|2|2024-01-12|false|important,workshop", summary);
    }
}