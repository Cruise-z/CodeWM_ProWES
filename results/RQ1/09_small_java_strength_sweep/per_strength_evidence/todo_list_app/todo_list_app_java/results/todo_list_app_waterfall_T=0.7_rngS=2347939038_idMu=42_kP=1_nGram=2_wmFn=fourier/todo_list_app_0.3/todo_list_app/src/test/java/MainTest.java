import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCRUDAndValidation() {
        // Create tasks
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and correct
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task C", 6, "2024-01-11", "Personal");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Edit a task
        Main.API.edit(taskId1, "Updated Task A", 2, null, "Work", "Important");
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals("Updated Task A", tasks.get(0).title);
        assertEquals(2, tasks.get(0).priority);
        assertEquals("work,important", tasks.get(0).tagsCsv);

        // Delete a task
        Main.API.delete(taskId2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);

        // Attempt to edit a deleted task
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.edit(taskId2, "Task B Again", 5, null, "Home");
        });
        assertEquals("Task not found", exception.getMessage());
    }

    @Test
    public void testCompletionAndFilteringSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-01-15", "Personal");

        // Set completion status
        Main.API.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(false, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);
        assertEquals("work,urgent", workTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> highPriorityTasks = Main.API.list(false, 3, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals(1, highPriorityTasks.get(0).id);
        assertEquals(3, highPriorityTasks.get(0).priority);

        // Filter by due bounds
        List<Main.TaskView> dueTasks = Main.API.list(false, null, null, null, "2024-01-12", "2024-01-14", null);
        assertEquals(1, dueTasks.size());
        assertEquals(1, dueTasks.get(0).id);
        assertEquals("2024-01-10", dueTasks.get(0).dueIso);

        // Default sorting: dueDate asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size());
        assertEquals(1, sortedTasks.get(0).id); // Task A (due 2024-01-10)
        assertEquals(3, sortedTasks.get(1).id); // Task C (due 2024-01-15)
    }

    @Test
    public void testDeterministicSummarize() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 1, "2024-01-15", "Personal");

        // Set completion status
        Main.API.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10|false|work,urgent\n" +
                                 "2|Task B|5|null|true|home\n" +
                                 "3|Task C|1|2024-01-15|false|personal";

        assertEquals(expectedSummary, summary);
    }
}