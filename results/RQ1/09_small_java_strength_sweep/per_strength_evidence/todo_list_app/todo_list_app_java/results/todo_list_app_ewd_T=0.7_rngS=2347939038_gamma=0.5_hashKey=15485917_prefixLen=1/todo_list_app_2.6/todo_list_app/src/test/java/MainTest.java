import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        assertNotNull(api.list(null, null, null, null, null, null, null));
        assertEquals(2, api.list(null, null, null, null, null, null, null).size());

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView task1 = tasks.get(0);
        Main.TaskView task2 = tasks.get(1);
        assertEquals("Task 1", task1.getTitle());
        assertEquals(3, task1.getPriority());
        assertEquals(LocalDate.parse("2023-12-01"), task1.getDueDate());
        assertTrue(task1.getTagsCsv().contains("work"));
        assertTrue(task1.getTagsCsv().contains("urgent"));
        assertFalse(task1.isCompleted());
        assertEquals("Task 2", task2.getTitle());
        assertEquals(5, task2.getPriority());
        assertNull(task2.getDueDate());
        assertTrue(task2.getTagsCsv().contains("home"));
        assertFalse(task2.isCompleted());

        // Edit task
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "UpdatedTag");
        List<Main.TaskView> editedTasks = api.list(null, null, null, null, null, null, null);
        Main.TaskView updatedTask1 = editedTasks.stream().filter(t -> t.getId() == id1).findFirst().orElse(null);
        assertNotNull(updatedTask1);
        assertEquals("Updated Task 1", updatedTask1.getTitle());
        assertEquals(4, updatedTask1.getPriority());
        assertEquals(LocalDate.parse("2023-12-02"), updatedTask1.getDueDate());
        assertTrue(updatedTask1.getTagsCsv().contains("updatedtag"));
        assertFalse(updatedTask1.isCompleted());

        // Delete task
        api.delete(id1);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertFalse(remainingTasks.stream().anyMatch(t -> t.getId() == id1));
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");

        // Mark task as completed
        api.setCompleted(id1, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task1 = tasks.get(0);
        assertTrue(task1.isCompleted());

        // Mark task as incomplete
        api.setCompleted(id1, false);
        tasks = api.list(false, null, null, null, null, null, null);
        task1 = tasks.get(0);
        assertFalse(task1.isCompleted());
    }

    @Test
    public void testFilteringAndSorting() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, "2023-12-02", "Home");
        int id3 = api.create("Task 3", 4, "2023-12-02", "Work", "Personal");

        // Filter by completed
        List<Main.TaskView> filteredTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, filteredTasks.size());

        // Filter by tag
        filteredTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter by priority range
        filteredTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(2, filteredTasks.size());

        // Filter by due date bounds
        filteredTasks = api.list(null, null, null, null, "2023-12-02", null, null);
        assertEquals(2, filteredTasks.size());

        // Sort tasks
        filteredTasks = api.list(null, null, null, null, null, null, "due,priority,id");
        assertEquals(3, filteredTasks.size());
        assertEquals(id1, filteredTasks.get(0).getId()); // Due first
        assertEquals(id3, filteredTasks.get(1).getId()); // Same due, higher priority
        assertEquals(id2, filteredTasks.get(2).getId()); // Same due, lower priority
    }

    @Test
    public void testValidationRules() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-01", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("  ", 3, "2023-12-01", "Work", "Urgent"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 0, "2023-12-01", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 6, "2023-12-01", "Work", "Urgent"));

        // Validate due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 3, "invalid-date", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 3, "", "Work", "Urgent"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task 3", 3, "  ", "Work", "Urgent"));
    }

    @Test
    public void testDeterministicSummarization() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2023-12-01|false|work,urgent",
                "2|Task 2|5||true|home");
        assertEquals(expectedSummary, summary);
    }
}