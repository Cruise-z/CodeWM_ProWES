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
        // Initialize API for each test
        api = new Main.API();
        api.reset(); // Reset repository and IdGenerator
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Validate creation
        Main.TaskView taskView1 = new Main.TaskView(api.findById(taskId1).orElse(null));
        Main.TaskView taskView2 = new Main.TaskView(api.findById(taskId2).orElse(null));
        assertNotNull(taskView1);
        assertNotNull(taskView2);
        assertEquals(1, taskView1.id);
        assertEquals("task a", taskView1.title);
        assertEquals(2, taskView1.priority);
        assertNotNull(taskView1.dueIso);
        assertTrue(taskView1.tagsCsv.contains("work") && taskView1.tagsCsv.contains("urgent"));

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, null, "Work", "Updated");
        api.edit(taskId2, null, 3, "2024-02-10", "Home", "Updated");

        // Validate edit
        taskView1 = new Main.TaskView(api.findById(taskId1).orElse(null));
        taskView2 = new Main.TaskView(api.findById(taskId2).orElse(null));
        assertNotNull(taskView1);
        assertNotNull(taskView2);
        assertEquals(2, taskView1.priority);
        assertTrue(taskView1.tagsCsv.contains("updated") && taskView1.tagsCsv.contains("work") && taskView1.tagsCsv.contains("urgent"));
        assertNotNull(taskView2.dueIso);
        assertEquals(2, taskView2.priority);

        // Delete tasks
        api.delete(taskId1);
        api.delete(taskId2);

        // Validate deletion
        assertFalse(api.findById(taskId1).isPresent());
        assertFalse(api.findById(taskId2).isPresent());
    }

    @Test
    public void testSetCompleted() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task B", 5, null, "home");

        // Mark tasks as completed
        api.setCompleted(taskId1, true);

        // Validate completion status
        Main.TaskView taskView1 = new Main.TaskView(api.findById(taskId1).orElse(null));
        Main.TaskView taskView2 = new Main.TaskView(api.findById(taskId2).orElse(null));
        assertNotNull(taskView1);
        assertNotNull(taskView2);
        assertTrue(taskView1.completed);
        assertFalse(taskView2.completed);
    }

    @Test
    public void testFiltersAndSorters() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home");
        api.create("Task C", 5, "2024-01-10", "Work");
        api.create("Task D", 2, "2024-01-10", "Home", "Updated");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, completedTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by date range
        List<Main.TaskView> dateFilteredTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-10", null);
        assertEquals(2, dateFilteredTasks.size());

        // Sort tasks
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        String expectedSummary = 
                "1|task a|3|2024-01-10|false|work,urgent\n" +
                "3|task c|5|2024-01-10|false|work\n" +
                "4|task d|2|2024-01-10|false|updated,home\n" +
                "2|task b|2|2024-01-11|false|home";
        String actualSummary = api.summarize(sortedTasks);
        assertEquals(expectedSummary, actualSummary);
    }

    @Test
    public void testSummarization() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home");
        
        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        
        // Generate summary
        String expectedSummary = 
                "1|task a|3|2024-01-10|false|work,urgent\n" +
                "2|task b|2|2024-01-11|false|home";
        String actualSummary = api.summarize(taskViews);

        // Validate summary
        assertEquals(expectedSummary, actualSummary);
    }

    @Test
    public void testInvalidInputHandling() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        // Invalid date format
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "Invalid Date", "Work", "Urgent");
        });
        assertEquals("Due date must be in YYYY-MM-DD format", e2.getMessage());

        // Invalid task id for edit
        Exception e3 = assertThrows(RuntimeException.class, () -> {
            api.edit(5, "Valid Title", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Task not found", e3.getMessage());

        // Invalid task id for set completed
        Exception e4 = assertThrows(RuntimeException.class, () -> {
            api.setCompleted(5, true);
        });
        assertEquals("Task not found", e4.getMessage());

        // Invalid task id for deletion
        Exception e5 = assertThrows(RuntimeException.class, () -> {
            api.delete(5);
        });
        assertEquals("Task not found", e5.getMessage());

        // Validations during edits
        Exception e6 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(2, "", 3, "Invalid Date", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", e6.getMessage());

        Exception e7 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(2, "Valid Title", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", e7.getMessage());

        Exception e8 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(2, "Valid Title", 3, "Invalid Date", "Work", "Urgent");
        });
        assertEquals("Due date must be in YYYY-MM-DD format", e8.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.findById(id);
    }
}