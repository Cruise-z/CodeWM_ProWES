import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Initialize the application
        api = new Main.API();
        api.reset(); // Ensure a clean state before each test
    }

    @Test
    public void testTaskCreation() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertTrue(taskA.getTagsCsv().split(",").length == 2);
        assertTrue(Set.of("work", "urgent").containsAll(Arrays.asList(taskA.getTagsCsv().split(","))));

        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(Set.of("home").containsAll(Arrays.asList(taskB.getTagsCsv().split(","))));
    }

    @Test
    public void testTaskEditing() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id1, "Task A Edited", 4, "2024-01-12", "Urgent", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A Edited", taskA.getTitle());
        assertEquals(4, taskA.getPriority());
        assertEquals("2024-01-12", taskA.getDueIso());
        assertTrue(Set.of("work", "urgent", "personal").containsAll(Arrays.asList(taskA.getTagsCsv().split(","))));
    }

    @Test
    public void testTaskDeletion() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.delete(id1);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        assertFalse(tasks.stream().anyMatch(task -> task.getId() == id1));
        assertTrue(tasks.stream().anyMatch(task -> task.getId() == id2));
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        api.setCompleted(id1, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertTrue(taskA.isCompleted());

        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertFalse(taskB.isCompleted());
    }

    @Test
    public void testTaskListingWithFilters() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, "2024-01-15", "Home");
        int id3 = api.create("Task C", 4, "2024-01-09", "Work");
        int id4 = api.create("Task D", 2, "2024-01-09", "Personal", "Urgent");
        api.setCompleted(id3, true);

        List<Main.TaskView> tasksByCompletedFalse = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasksByCompletedFalse.size());

        List<Main.TaskView> tasksByTagWork = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasksByTagWork.size());

        List<Main.TaskView> tasksByPriority3to5 = api.list(null, 3, 5, null, null, null, null);
        assertEquals(3, tasksByPriority3to5.size());

        List<Main.TaskView> tasksByDueDateBounds = api.list(null, null, null, null, "2024-01-12", "2024-01-09", null);
        assertEquals(2, tasksByDueDateBounds.size());

        List<Main.TaskView> tasksByMultipleFilters = api.list(false, 3, 5, "work", "2024-01-12", "2024-01-09", null);
        assertEquals(2, tasksByMultipleFilters.size());
    }

    @Test
    public void testTaskSummarizing() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task A|3|2024-01-10|true|work%n%d|Task B|5||false|home",
                                             id1, id2);
        assertEquals(expectedSummary, summary.trim());
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertTrue(exception.getMessage().contains("Title cannot be blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().contains("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(-1, "Task A Edited", 4, "2024-01-12");
        });
        assertTrue(exception.getMessage().contains("Task not found"));
    }
}