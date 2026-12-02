import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDOperationsAndValidation() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate creation
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit task
        api.edit(taskId1, "Updated Task A", 4, "2024-02-10", "Work", "Important");
        Main.TaskView updatedTask1 = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask1.title);
        assertEquals(4, updatedTask1.priority);
        assertEquals("2024-02-10", updatedTask1.dueIso);
        assertEquals("important,work", updatedTask1.tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(taskId1, remainingTasks.get(0).id);

        // Attempt invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2024-03-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage());
    }

    @Test
    void testCompletionAndFiltering() {
        // Create tasks
        api.create("Task C", 2, "2024-03-10", "Work");
        api.create("Task D", 1, null, "home");
        api.setCompleted(1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work", workTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(1, priorityTasks.get(0).priority);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-03-10", "2024-03-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("2024-03-10", dueTasks.get(0).dueIso);
    }

    @Test
    void testSorting() {
        // Create tasks with different attributes
        api.create("Task E", 3, "2024-03-10", "Work");
        api.create("Task F", 4, "2024-02-10", "home");
        api.create("Task G", 2, null, "Urgent");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-02-10", sortedTasks.get(0).dueIso);
        assertEquals("2024-03-10", sortedTasks.get(1).dueIso);
        assertEquals("", sortedTasks.get(2).dueIso);
        assertEquals(4, sortedTasks.get(0).priority);
        assertEquals(3, sortedTasks.get(1).priority);
        assertEquals(2, sortedTasks.get(2).priority);
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task H", 1, "2024-03-10", "Work");
        api.create("Task I", 2, "2024-02-10", "home");
        api.setCompleted(1, true);

        // List tasks and summarize
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task H|1|2024-03-10|done|work\n2|Task I|2|2024-02-10||home", summary);
    }
}