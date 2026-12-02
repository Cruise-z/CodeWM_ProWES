import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Ensure a clean state for each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("home", tasks.get(1).tagsCsv);

        assertEquals(id2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertFalse(tasks.get(1).completed);
        assertEquals("", tasks.get(1).tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-15", "OldTag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-20", "NewTag");

        // Retrieve and verify the updated task
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertFalse(task.completed);
        assertEquals("newtag", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = api.create("Task to Delete", 1, "2024-01-01", "Temp");

        // Delete the task
        api.delete(id);

        // List tasks and verify the task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Complete Me", 5, "2024-01-01", "Personal");

        // Set the task as completed
        api.setCompleted(id, true);

        // Verify the task is completed
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.setCompleted(api.create("Task 3", 4, "2024-02-15", "Urgent"), true);

        // Filter completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, completedTasks.size());
        assertEquals("Task 3", completedTasks.get(0).title);
        assertTrue(completedTasks.get(0).completed);
    }

    @Test
    public void testFilterTasksByTag() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2024-02-15", "Work");

        // Filter tasks by tag "Work"
        List<Main.TaskView> workTasks = api.list(null, null, null, "Work", null, null, null);

        // Assertions
        assertEquals(2, workTasks.size());
        assertEquals("Task 1", workTasks.get(0).title);
        assertEquals("Task 3", workTasks.get(1).title);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        // Create tasks
        api.create("Task 1", 1, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 3, "2024-02-15", "Urgent");

        // Filter tasks by priority range 2 to 4
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, priorityTasks.size());
        assertEquals("Task 3", priorityTasks.get(0).title);
        assertEquals(3, priorityTasks.get(0).priority);
    }

    @Test
    public void testFilterTasksByDueBounds() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, "2024-02-15", "Home");
        api.create("Task 3", 4, "2024-01-20", "Urgent");

        // Filter tasks by due date between 2024-01-15 and 2024-02-01
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-01", "2024-01-15", null);

        // Assertions
        assertEquals(2, dueTasks.size());
        assertEquals("Task 1", dueTasks.get(0).title);
        assertEquals("Task 3", dueTasks.get(1).title);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2024-01-10", "Urgent");
        api.create("Task 4", 4, "2024-01-10", "Personal");

        // List tasks and verify default sort order (dueDate asc, priority desc, id asc)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(4, tasks.size());
        assertEquals("Task 2", tasks.get(0).title); // null dueDate comes first
        assertEquals("Task 1", tasks.get(1).title); // same dueDate, higher priority
        assertEquals("Task 3", tasks.get(2).title); // same dueDate, same priority, lower id
        assertEquals("Task 4", tasks.get(3).title); // same dueDate, same priority, higher id
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.setCompleted(api.create("Task 3", 4, "2024-02-15", "Urgent"), true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Expected summary
        String expectedSummary = "1|Task 1|3|2024-01-10|false|work\n" +
                               "2|Task 2|5||false|home\n" +
                               "3|Task 3|4|2024-02-15|true|urgent";

        // Assertion
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority", 0, null);
        });
        assertEquals("Priority must be between 1 and 5", exception1.getMessage());

        // Invalid title
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null);
        });
        assertEquals("Title cannot be null or blank", exception2.getMessage());

        // Invalid date format
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date", 3, "invalid-date");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format"));

        // Tag normalization
        int id = api.create("Normalize Tags", 3, "2024-01-10", "  Work  ", "  Home  ");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("home,work", task.tagsCsv);
    }
}