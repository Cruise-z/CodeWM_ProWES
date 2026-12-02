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

        // Invalid date
        assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task E", 3, "invalid-date"));
    }

    @Test
    void testTaskCompletionAndFiltering() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Set completion status
        Main.API.setCompleted(id1, true);
        Main.API.setCompleted(id2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List uncompleted tasks
        List<Main.TaskView> uncompletedTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, uncompletedTasks.size());
        assertTrue(!uncompletedTasks.get(0).completed);

        // List tasks by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertTrue(workTasks.get(0).tagsCsv.contains("work"));
    }

    @Test
    void testSorting() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");
        Main.API.create("Task C", 2, "2024-01-11", "Home");
        Main.API.create("Task D", 2, "2024-01-11", "Work");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals("Task A", tasks.get(0).title); // dueDate 2024-01-10
        assertEquals("Task C", tasks.get(1).title); // dueDate 2024-01-11, priority 2
        assertEquals("Task D", tasks.get(2).title); // dueDate 2024-01-11, priority 2
        assertEquals("Task B", tasks.get(3).title); // dueDate null, priority 5
    }

    @Test
    void testSummarization() {
        // Create tasks
        Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        Main.API.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task A|3|2024-01-10||work,urgent\n2|Task B|5|||home";
        assertEquals(expectedSummary, summary);
    }
}