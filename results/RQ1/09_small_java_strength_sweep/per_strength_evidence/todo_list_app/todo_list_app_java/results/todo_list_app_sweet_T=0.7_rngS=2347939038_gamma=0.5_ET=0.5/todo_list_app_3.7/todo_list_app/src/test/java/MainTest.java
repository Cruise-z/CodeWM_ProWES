import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the runtime
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        Main.TaskView taskA = findTaskById(tasks, id1);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertTrue(taskA.getTagsCsv().contains("work"));
        assertTrue(taskA.getTagsCsv().contains("urgent"));

        Main.TaskView taskB = findTaskById(tasks, id2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(taskB.getTagsCsv().contains("home"));
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "Tag2", "Tag3");

        // List tasks to verify update
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask = findTaskById(tasks, id);
        assertNotNull(updatedTask);
        assertEquals("Updated Title", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals("2024-02-20", updatedTask.getDueIso());
        assertTrue(updatedTask.getTagsCsv().contains("tag2"));
        assertTrue(updatedTask.getTagsCsv().contains("tag3"));
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Task to Delete", 1, "2024-03-01", "TagToDelete");

        // Delete the task
        api.delete(id);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertNull(findTaskById(tasks, id));
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Complete Me", 3, "2024-04-01", "Important");

        // Set task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView completedTask = findTaskById(tasks, id);
        assertNotNull(completedTask);
        assertTrue(completedTask.isCompleted());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task with Tag1", 2, "2024-05-01", "Tag1");
        api.create("Task with Tag2", 4, "2024-05-02", "Tag2");
        api.create("Task with Both Tags", 3, "2024-05-03", "Tag1", "Tag2");

        // List tasks filtered by Tag1
        List<Main.TaskView> filteredTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(2, filteredTasks.size());

        // Verify filtered tasks
        assertTrue(filteredTasks.stream().anyMatch(task -> task.getId() == 1));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.getId() == 3));
    }

    @Test
    void testSortByPriorityAndId() {
        // Create tasks
        api.create("Low Priority", 1, "2024-06-01");
        api.create("High Priority", 5, "2024-06-02");
        api.create("Medium Priority", 3, "2024-06-03");
        api.create("Another Medium Priority", 3, "2024-06-04");

        // List tasks sorted by default comparator (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());

        // Verify sort order
        assertEquals(1, sortedTasks.get(0).getId()); // Low Priority
        assertEquals(5, sortedTasks.get(1).getId()); // High Priority
        assertEquals(3, sortedTasks.get(2).getId()); // Medium Priority
        assertEquals(4, sortedTasks.get(3).getId()); // Another Medium Priority
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Summary Task 1", 2, "2024-07-01", "TagA");
        api.create("Summary Task 2", 4, "2024-07-02", "TagB");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary content
        assertEquals("1|Summary Task 1|2|2024-07-01|false|taga\n2|Summary Task 2|4|2024-07-02|false|tagb", summary);
    }

    @Test
    void testValidationFailures() {
        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Due Date", 2, "invalid-date"));
        assertEquals("Due date must be in ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        for (Main.TaskView task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}