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
        api.reset(); // Reset repository and id generator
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
        Main.TaskView taskView1 = findTaskById(tasks, taskId1);
        Main.TaskView taskView2 = findTaskById(tasks, taskId2);
        assertNotNull(taskView1);
        assertNotNull(taskView2);
        assertEquals("Updated Task A", taskView1.title);
        assertEquals(2, taskView1.priority);
        assertEquals("2024-01-11", taskView1.dueIso);
        assertEquals("updated,work", taskView1.tagsCsv);
        assertEquals(3, taskView2.priority);

        // Delete tasks
        api.delete(taskId1);
        api.delete(taskId2);

        // Validate deletion
        tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedAndFilters() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        int taskId3 = api.create("Task C", 2, "2024-01-01", "Work");

        // Mark tasks as completed
        api.setCompleted(taskId2, true);

        // Validate completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, pendingTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> dueBoundsTasks = api.list(false, null, null, null, "2024-01-10", "2024-01-01", null);
        assertEquals(2, dueBoundsTasks.size());

        // Combine filters
        List<Main.TaskView> combinedTasks = api.list(false, 3, 3, "Work", null, null, null);
        assertEquals(1, combinedTasks.size());
    }

    @Test
    public void testSorters() {
        // Create tasks with different properties
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 2, "2024-01-01", "Home");
        int taskId3 = api.create("Task C", 3, null, "Work");
        int taskId4 = api.create("Task D", 2, "2024-01-10", "Home");
        int taskId5 = api.create("Task E", 3, "2024-01-10", "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Validate default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(taskId2, tasks.get(0).id); // 2024-01-01, highest priority 2
        assertEquals(taskId1, tasks.get(1).id); // 2024-01-10, highest priority 3
        assertEquals(taskId4, tasks.get(2).id); // 2024-01-10, second highest priority 2
        assertEquals(taskId5, tasks.get(3).id); // 2024-01-10, third highest priority 3
        assertEquals(taskId3, tasks.get(4).id); // null, highest priority 3
    }

    @Test
    public void testSummarize() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 2, null, "Home");
        api.setCompleted(taskId2, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);

        // Generate summary
        String summary = api.summarize(tasks);

        // Validate summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work";
        assertEquals(expectedSummary, summary.replaceAll("[\\s&&[\\r\\n]]", ""));
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        // Invalid date format
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in format yyyy-MM-dd", e2.getMessage());

        // Valid create
        int taskId = api.create("Valid Task", 3, "2024-01-10", "Work");
        assertNotNull(findTaskById(api.list(false, null, null, null, null, null, null), taskId));
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                   .filter(task -> task.id == id)
                   .findFirst()
                   .orElse(null);
    }
}