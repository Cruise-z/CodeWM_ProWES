import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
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

        // Validate IDs
        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Workshop");
        api.edit(taskId2, "Updated Task B", 4, null, "Home", "Essential");

        // Fetch and verify updated tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = findTaskById(tasks, taskId1);
        assertNotNull(task1);
        assertEquals("Updated Task A", task1.title);
        assertEquals(2, task1.priority);
        assertEquals("2024-01-11", task1.dueIso);
        assertEquals("essential,workshop", task1.tagsCsv);

        Main.TaskView task2 = findTaskById(tasks, taskId2);
        assertNotNull(task2);
        assertEquals("Updated Task B", task2.title);
        assertEquals(4, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("essential,home", task2.tagsCsv);

        // Delete tasks
        api.delete(taskId1);
        api.delete(taskId2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId1 = api.create("Task C", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task D", 2, null, "Home");

        // Mark tasks as completed
        api.setCompleted(taskId1, true);
        api.setCompleted(taskId2, true);

        // Verify completion status
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView task1 = findTaskById(tasks, taskId1);
        assertNotNull(task1);
        assertTrue(task1.completed);

        Main.TaskView task2 = findTaskById(tasks, taskId2);
        assertNotNull(task2);
        assertTrue(task2.completed);
    }

    @Test
    public void testFiltering() {
        api.create("Work Task", 3, "2024-01-10", "Work");
        api.create("High Priority", 5, "2024-01-11", "Important");
        api.create("Low Priority", 1, "2024-01-09", "Home");
        api.create("Past Due", 2, "2023-12-01", "Home");
        api.create("Completed Task", 3, "2024-01-10", "Work");
        api.setCompleted(5, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> midPriorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, midPriorityTasks.size());

        // Filter by due bounds
        List<Main.TaskView> currentTasks = api.list(false, null, null, null, "2024-01-11", "2024-01-09", null);
        assertEquals(4, currentTasks.size());

        // Filter by multiple criteria
        List<Main.TaskView> filteredTasks = api.list(false, 3, 3, "Work", "2024-01-11", "2024-01-09", null);
        assertEquals(1, filteredTasks.size());

        Main.TaskView task = filteredTasks.get(0);
        assertNotNull(task);
        assertEquals("Work Task", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("work", task.tagsCsv);
    }

    @Test
    public void testSorting() {
        api.create("Z Task", 3, "2024-01-10", "Work");
        api.create("B Task", 5, "2024-01-11", "Important");
        api.create("A Task", 1, null, "Home");
        api.create("C Task", 2, "2024-01-10", "Home");
        api.create("Past Due", 3, "2023-12-01", "Home");
        api.create("Current Due", 3, "2024-01-10", "Work");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(6, tasks.size());

        // Verify sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals("Past Due", tasks.get(0).title);
        assertEquals("A Task", tasks.get(1).title);
        assertEquals("C Task", tasks.get(2).title);
        assertEquals("Z Task", tasks.get(3).title);
        assertEquals("Current Due", tasks.get(4).title);
        assertEquals("B Task", tasks.get(5).title);
    }

    @Test
    public void testSummarize() {
        api.create("Work Task", 3, "2024-01-10", "Work");
        api.create("High Priority", 5, "2024-01-11", "Important");
        api.create("Low Priority", 1, "2024-01-09", "Home");
        api.create("Past Due", 2, "2023-12-01", "Home");
        api.create("Completed Task", 3, "2024-01-10", "Work");
        api.setCompleted(5, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        String summary = api.summarize(tasks);
        String expectedSummary =
                "1|Work Task|3|2024-01-10|false|work\n" +
                "2|High Priority|5|2024-01-11|false|important\n" +
                "3|Low Priority|1|2024-01-09|false|home\n" +
                "4|Past Due|2|2023-12-01|false|home\n" +
                "5|Completed Task|3|2024-01-10|true|work";

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank.", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5.", e1.getMessage());

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5.", e2.getMessage());

        // Invalid date format
        Exception e3 = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
        assertTrue(e3.getMessage().startsWith("Invalid ISO date format: invalid-date"));

        // Normalize tags
        int taskId = api.create("Normalize Tags Task", 3, "2024-01-10", "   Work  ", "  Urgent  ", "WORKSHOP", "");
        Main.TaskView task = findTaskById(api.list(null, null, null, null, null, null, null), taskId);
        assertNotNull(task);
        assertEquals("urgent,work,workshop", task.tagsCsv);
    }

    private Main.TaskView findTaskById(List<Main.TaskView> tasks, int id) {
        return tasks.stream()
                .filter(task -> task.id == id)
                .findFirst()
                .orElse(null);
    }
}