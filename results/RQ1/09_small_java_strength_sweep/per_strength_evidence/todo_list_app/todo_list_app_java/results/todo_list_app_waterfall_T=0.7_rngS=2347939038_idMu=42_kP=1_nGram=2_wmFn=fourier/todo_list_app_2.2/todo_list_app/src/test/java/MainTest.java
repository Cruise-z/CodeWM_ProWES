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

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify edited task
        Main.TaskView updatedTaskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(2, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("important,work", updatedTaskA.tagsCsv);

        // Delete a task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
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
        int id1 = Main.API.create("Task F", 5, "2024-01-10");
        assertEquals(1, id1);
    }

    @Test
    void testTaskCompletionAndFilters() {
        // Create tasks
        int id1 = Main.API.create("Task G", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task H", 5, null, "Home");

        // Set task completion
        Main.API.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List tasks by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "Work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work,urgent", workTasks.get(0).tagsCsv);

        // List tasks by priority range
        List<Main.TaskView> priorityTasks = Main.API.list(null, 1, 3, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).priority);

        // List tasks by due date bounds
        List<Main.TaskView> dueDateTasks = Main.API.list(null, null, null, null, "2024-01-15", "2024-01-05", null);
        assertEquals(1, dueDateTasks.size());
        assertEquals("2024-01-10", dueDateTasks.get(0).dueIso);
    }

    @Test
    void testTaskSorting() {
        // Create tasks
        Main.API.create("Task I", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task J", 5, null, "Home");
        Main.API.create("Task K", 2, "2024-01-15", "Personal");
        Main.API.create("Task L", 2, "2024-01-15", "Leisure");

        // List all tasks and verify default sorting (due date ascending, priority descending, id ascending)
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify sorting order
        assertEquals(2, tasks.get(0).id);  // Null due date, highest priority
        assertEquals(3, tasks.get(1).id);  // Same due date, higher priority
        assertEquals(4, tasks.get(2).id);  // Same due date, same priority, lower id
        assertEquals(1, tasks.get(3).id);  // Latest due date
    }

    @Test
    void testTaskSummarization() {
        // Create tasks
        Main.API.create("Task M", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task N", 5, null, "Home");
        Main.API.create("Task O", 2, "2024-01-15", "Personal");
        Main.API.create("Task P", 2, "2024-01-15", "Leisure");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = 
            "2||5||done||home\n" +
            "3|Task M|3|2024-01-10||work,urgent\n" +
            "4|Task O|2|2024-01-15||personal\n" +
            "1|Task P|2|2024-01-15||leisure";

        assertEquals(expectedSummary, summary);
    }
}