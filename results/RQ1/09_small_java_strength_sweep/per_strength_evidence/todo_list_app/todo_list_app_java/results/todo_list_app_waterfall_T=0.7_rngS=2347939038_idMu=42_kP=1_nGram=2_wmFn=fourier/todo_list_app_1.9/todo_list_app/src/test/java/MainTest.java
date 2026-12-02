import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @BeforeEach
    void setUp() {
        // Reset the API before each test
        Main.API.reset();
    }

    @Test
    void testCreateEditDeleteTasks() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "Work", "Important");

        // List tasks and verify
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify updated task details
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == 1 &&
                task.title.equals("Updated Task A") &&
                task.priority == 2 &&
                task.dueIso.equals("2024-02-15") &&
                task.tagsCsv.equals("important,work")
        ));

        // Delete a task
        Main.API.delete(id1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().noneMatch(task -> task.id == 1));
    }

    @Test
    void testTaskValidation() {
        // Invalid title
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-01-10"));

        // Invalid priority
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task C", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task D", 0, "2024-01-10"));

        // Invalid date format
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task E", 3, "2024-13-10"));

        // Valid task creation
        int id = Main.API.create("Valid Task", 3, "2024-01-10");
        assertEquals(1, id);
    }

    @Test
    void testTaskCompletionAndFilters() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Home", "Personal");

        // Set completion status
        Main.API.setCompleted(2, true);

        // List all incomplete tasks
        List<Main.TaskView> tasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().noneMatch(task -> task.completed));

        // List all tasks tagged with "Home"
        tasks = Main.API.list(null, null, null, "Home", null, null, null);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().allMatch(task -> task.tagsCsv.contains("home")));

        // List all tasks with priority between 2 and 4
        tasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().allMatch(task -> task.priority >= 2 && task.priority <= 4));

        // List all tasks due before 2024-01-16
        tasks = Main.API.list(null, null, null, null, "2024-01-16", null, null);
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().allMatch(task -> task.dueIso == null || LocalDate.parse(task.dueIso).isBefore(LocalDate.parse("2024-01-16")) || LocalDate.parse(task.dueIso).isEqual(LocalDate.parse("2024-01-16"))));
    }

    @Test
    void testTaskSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-15", "Home", "Personal");
        Main.API.create("Task D", 3, "2024-01-10", "Work");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Verify default sorting order
        assertEquals(4, tasks.size());
        assertEquals(2, tasks.get(0).id); // Null dueDate should come first
        assertEquals(1, tasks.get(1).id); // Same dueDate, higher priority
        assertEquals(4, tasks.get(2).id); // Same dueDate and priority, lower id
        assertEquals(3, tasks.get(3).id); // Latest dueDate
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.setCompleted(2, true);

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "2|Task B|5||true|home\n1|Task A|3|2024-01-10|false|urgent";

        // Verify summary
        assertEquals(expectedSummary, summary);
    }
}