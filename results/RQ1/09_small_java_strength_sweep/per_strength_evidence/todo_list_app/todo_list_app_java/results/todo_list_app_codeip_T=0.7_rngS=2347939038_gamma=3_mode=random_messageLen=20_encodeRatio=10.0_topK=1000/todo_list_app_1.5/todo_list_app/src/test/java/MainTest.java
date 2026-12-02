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
            api.create("Invalid Priority Task", 6, null);
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Attempt invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null);
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Attempt invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        int taskId3 = api.create("Task C", 1, "2024-01-11", "Work");

        // Set completion status
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId2, completedTasks.get(0).id);

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertTrue(workTasks.stream().anyMatch(t -> t.id == taskId1));
        assertTrue(workTasks.stream().anyMatch(t -> t.id == taskId3));

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertTrue(priorityTasks.stream().anyMatch(t -> t.id == taskId1));
        assertTrue(priorityTasks.stream().anyMatch(t -> t.id == taskId3));

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals(taskId3, dueTasks.get(0).id);

        // Default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(taskId2, sortedTasks.get(0).id); // Completed first
        assertEquals(taskId1, sortedTasks.get(1).id); // Higher priority
        assertEquals(taskId3, sortedTasks.get(2).id); // Lower priority, later due date
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(allTasks);
        assertEquals("2|Task B|5||done|home\n1|Task A|3|2024-01-10|||urgent,work", summary);
    }
}