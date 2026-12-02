
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testMainEntryPoint() {
        Main.main(new String[]{});
    }

    @Test
    void testCreateEditDelete() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        Main.API.edit(id1, "Updated Task A", 4, "2024-02-15", "Work", "Updated Tag");

        // Verify task edit
        Main.TaskView updatedTask = Main.API.list(null, null, null, "Updated Tag", null, null, null).get(0);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals(LocalDate.parse("2024-02-15"), updatedTask.dueDate);
        assertTrue(updatedTask.tagsCsv.contains("updated"));
        assertTrue(updatedTask.tagsCsv.contains("work"));

        // Delete tasks
        Main.API.delete(id2);

        // Verify task deletion
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(task -> task.id == id2));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, "2024-02-15", "Home");
        Main.API.create("Task C", 2, "2024-01-31", "Work");

        // Set completion status
        Main.API.setCompleted(2, true);

        // Filter completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityFilterTasks = Main.API.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priorityFilterTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueBeforeTasks = Main.API.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(2, dueBeforeTasks.size());

        List<Main.TaskView> dueAfterTasks = Main.API.list(null, null, null, null, null, "2024-02-01", null);
        assertEquals(2, dueAfterTasks.size());

        // Combine multiple filters
        List<Main.TaskView> filteredTasks = Main.API.list(null, 3, 4, "work", "2024-02-01", null, null);
        assertEquals(1, filteredTasks.size());
        assertFalse(filteredTasks.get(0).completed);
    }

    @Test
    void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 4, "2024-02-15", "Work");
        Main.API.create("Task D", 4, "2024-02-15", "Urgent");

        // List and verify sorting by default comparator
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());

        // Verify task order: due (null last, asc), priority desc, id asc
        assertEquals(LocalDate.parse("2024-01-10"), sortedTasks.get(0).dueDate);
        assertEquals(LocalDate.parse("2024-02-15"), sortedTasks.get(1).dueDate);
        assertEquals(LocalDate.parse("2024-02-15"), sortedTasks.get(2).dueDate);
        assertEquals(null, sortedTasks.get(3).dueDate);
        assertEquals(2, sortedTasks.get(2).id); // higher priority in same due date
        assertEquals(3, sortedTasks.get(3).id); // higher id in same priority

        // Verify summary format
        String summary = Main.API.summarize(sortedTasks);
        String expected = "1|Task A|3|2024-01-10|false|work\n" +
                          "3|Task C|4|2024-02-15|false|work\n" +
                          "4|Task D|4|2024-02-15|false|urgent\n" +
                          "2|Task B|5||false|home";
        assertEquals(expected, summary);
    }

    @Test
    void testValidation() {
        // Validate priority range
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Priority Task", 6, null, "Tag"));
        assertEquals("Invalid priority", exception.getMessage());

        // Validate null/blank title
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 4, null, "Tag"));
        assertEquals("Title cannot be blank", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Invalid Date Task", 4, "invalid-date", "Tag"));
        assertEquals("Invalid date format", exception.getMessage());

        // Tag normalization
        String tagsCsv = Main.API.create("Normalize Tags Task", 4, null, " Tag1 ", " TAG1 ") + "|" +
                         String.join(",", Arrays.asList("tag1")) + "\n";
        String summary = Main.API.summarize(Main.API.list(null, null, null, "tag1", null, null, null));
        assertTrue(summary.contains(tagsCsv));
    }
}