import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");
        api.edit(taskId2, null, 3, null, "Home", "Updated");

        // Validate edit
        tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView taskA = findTaskById(tasks, taskId1);
        Main.TaskView taskB = findTaskById(tasks, taskId2);
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-01-11", taskA.dueIso);
        assertEquals(2, taskA.tagsCsv.split(",").length);
        assertEquals(3, taskB.priority);

        // Delete tasks
        api.delete(taskId1);
        tasks = api.list(false, null, null, null, null, null, null);
        taskA = findTaskById(tasks, taskId1);
        taskB = findTaskById(tasks, taskId2);
        assertNull(taskA);
        assertNotNull(taskB);
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete me", 3, "2024-01-10");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Validate completion
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(tasks, taskId);
        assertNull(task, "Completed task should not appear in false completed tasks");

        tasks = api.list(true, null, null, null, null, null, null);
        task = findTaskById(tasks, taskId);
        assertNotNull(task, "Completed task should appear in true completed tasks");
        assertTrue(task.completed);
    }

    @Test
    public void testFiltersAndSorting() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 2, "2024-01-11");
        int taskId3 = api.create("Medium Priority", 3, null, "Home", "Urgent");
        
        api.setCompleted(taskId1, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size()); // Including the completed one

        // Filter by due dates
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueDateTasks.size());

        // Sort by default (due, then priority, then id)
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, sortedTasks.size()); // Excluding completed task
        Main.TaskView taskA = sortedTasks.get(0);
        Main.TaskView taskB = sortedTasks.get(1);
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertEquals(taskId2, taskA.id); // Lower priority due to same due date
        assertEquals(taskId3, taskB.id);

        // Sort by priority
        List<Main.TaskView> prioritySortedTasks = api.list(false, null, null, null, null, null, "priority");
        taskA = prioritySortedTasks.get(0);
        taskB = prioritySortedTasks.get(1);
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertEquals(taskId2, taskA.id); // Lower priority
        assertEquals(taskId3, taskB.id);

        // Sort by id
        List<Main.TaskView> idSortedTasks = api.list(false, null, null, null, null, null, "id");
        taskA = idSortedTasks.get(0);
        taskB = idSortedTasks.get(1);
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertEquals(taskId2, taskA.id);
        assertEquals(taskId3, taskB.id);

        // Sort by completed
        List<Main.TaskView> completedSortedTasks = api.list(false, null, null, null, null, null, "completed");
        taskA = completedSortedTasks.get(0);
        taskB = completedSortedTasks.get(1);
        assertNotNull(taskA);
        assertNotNull(taskB);
        assertFalse(taskA.completed);
        assertFalse(taskB.completed);
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 2, "2024-01-11");
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String expectedSummary = String.join("\n",
                "1|High Priority|5|2024-01-10|false|work",
                "2|Low Priority|2|2024-01-11|false|home,urgent"
        );
        String resultSummary = api.summarize(tasks);
        assertEquals(expectedSummary, resultSummary);
    }

    @Test
    public void testNormalizationAndValidation() {
        // Normalize title
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, null));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Parse date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "Invalid Date"));

        // Normalize tags
        int taskId = api.create("Normalize Tags", 3, null, "  Work  ", "   Home   ");
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(tasks, taskId);
        assertNotNull(task);
        assertEquals("home,work", task.tagsCsv);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                     .filter(task -> task.id == id)
                     .findFirst()
                     .orElse(null);
    }
}