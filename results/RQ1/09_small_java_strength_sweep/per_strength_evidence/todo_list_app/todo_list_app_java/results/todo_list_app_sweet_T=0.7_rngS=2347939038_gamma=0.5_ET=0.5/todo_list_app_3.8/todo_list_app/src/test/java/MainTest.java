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
        api.create("Medium Priority", 3, "2024-06-02"); // Same date, lower priority

        // List tasks sorted by default order (dueDate ascending, priority descending, id ascending)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Verify sort order
        assertEquals(1, tasks.get(0).getId()); // Low Priority, earlier date
        assertEquals(2, tasks.get(1).getId()); // High Priority, same date, higher priority
        assertEquals(3, tasks.get(2).getId()); // Medium Priority, same date, lower priority
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Summary Task 1", 2, "2024-07-01", "TagA");
        api.create("Summary Task 2", 4, "2024-07-02", "TagB");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary format
        String expectedSummary = "1|Summary Task 1|2|2024-07-01|false|taga\n" +
                               "2|Summary Task 2|4|2024-07-02|false|tagb";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationFailures() {
        // Validate empty title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-08-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate null due date (no exception should be thrown)
        api.create("Valid Task with Null Due Date", 2, null);

        // Validate invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 6, "2024-08-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Due Date", 3, "invalid-date");
        });
        assertEquals("Due date must be in ISO format (yyyy-MM-dd)", exception.getMessage());

        // Validate tag normalization
        List<Main.TaskView> tasks = api.create("Normalize Tags", 4, "2024-08-02", "  TaG1  ", "  TaG1  ", "taG2 ");
        List<Main.TaskView> filteredTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertTrue(filteredTasks.get(0).getTagsCsv().contains("tag1"));
        assertTrue(filteredTasks.get(0).getTagsCsv().contains("tag2"));
        assertFalse(filteredTasks.get(0).getTagsCsv().matches("(tag1,tag2)|(tag2,tag1).*")); // Ensure no duplicates
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                   .filter(task -> task.getId() == id)
                   .findFirst()
                   .orElse(null);
    }
}