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

        // Retrieve tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "Work", "Updated");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream()
                .filter(taskView -> taskView.getId() == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task 1 not found after edit"));
        assertEquals("Updated Task 1", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2023, 12, 2), updatedTask.getDueIso().isEmpty() ? null : LocalDate.parse(updatedTask.getDueIso()));
        assertTrue(updatedTask.getTagsCsv().contains("updated"));
        assertTrue(updatedTask.getTagsCsv().contains("work"));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.stream().anyMatch(taskView -> taskView.getId() == id2));
    }

    @Test
    public void testTaskCompletion() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        // Mark task as completed
        api.setCompleted(id1, true);
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView completedTask = tasks.get(0);
        assertEquals(id1, completedTask.getId());
        assertTrue(completedTask.isCompleted());

        // Mark task as incomplete
        api.setCompleted(id1, false);
        tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(2, tasks.size());
        assertFalse(tasks.stream().anyMatch(taskView -> taskView.getId() == id1 && taskView.isCompleted()));
    }

    @Test
    public void testTaskFiltering() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, "2023-12-02", "Home", "Personal");
        int id3 = api.create("Task 3", 2, "2023-12-03", "Work", "Personal");

        // Filter by tag
        List<Main.TaskView> tasksByTag = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasksByTag.size());
        tasksByTag.forEach(taskView -> assertTrue(taskView.getTagsCsv().contains("work")));

        // Filter by priority range
        List<Main.TaskView> tasksByPriority = api.list(null, 3, 4, null, null, null, null);
        assertEquals(1, tasksByPriority.size());
        tasksByPriority.forEach(taskView -> assertTrue(taskView.getPriority() >= 3 && taskView.getPriority() <= 4));

        // Filter by due date bounds
        List<Main.TaskView> tasksByDueDate = api.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, tasksByDueDate.size());
        tasksByDueDate.forEach(taskView -> assertNotNull(taskView.getDueIso()));
        tasksByDueDate.forEach(taskView -> assertEquals(LocalDate.of(2023, 12, 2), LocalDate.parse(taskView.getDueIso())));
    }

    @Test
    public void testTaskSorting() {
        int id1 = api.create("Task 1", 3, "2023-12-02", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");
        int id3 = api.create("Task 3", 2, "2023-12-01", "Work", "Personal");

        List<Main.TaskView> tasksSortedDefault = api.list(null, null, null, null, null, null, null);

        // Expected order: Task 3 (due 2023-12-01), Task 1 (due 2023-12-02), Task 2 (due null)
        List<Integer> expectedIds = List.of(id3, id1, id2);
        List<Integer> actualIds = tasksSortedDefault.stream()
                .map(Main.TaskView::getId)
                .collect(Collectors.toList());
        assertEquals(expectedIds, actualIds);

        // Custom sort by priority (descending)
        List<Main.TaskView> tasksSortedByPriority = api.list(null, null, null, null, null, null, "priority");
        List<Integer> expectedIdsByPriority = List.of(id2, id1, id3);
        List<Integer> actualIdsByPriority = tasksSortedByPriority.stream()
                .map(Main.TaskView::getId)
                .collect(Collectors.toList());
        assertEquals(expectedIdsByPriority, actualIdsByPriority);
    }

    @Test
    public void testTaskSummarization() {
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(tasks);
        String expectedSummary = String.format(
                "%d|Task 1|3|2023-12-01|false|work,urgent%n%d|Task 2|5||false|home",
                id1, id2
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate empty title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Validate invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 0, "2023-12-02", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2023-12-02", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().contains("Date must be in ISO format (yyyy-MM-dd)"));
    }
}