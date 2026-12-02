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
        api.edit(id1, "Updated Task 1", 4, "2023-12-02", "Work", "Personal");

        // Verify edit
        Main.TaskView updatedTask = tasks.stream()
                .filter(taskView -> taskView.getId() == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task 1 not found after edit"));
        assertEquals("Updated Task 1", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.of(2023, 12, 2), updatedTask.getDueIso().isEmpty() ? null : LocalDate.parse(updatedTask.getDueIso()));
        assertTrue(updatedTask.getTagsCsv().contains("personal"));

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Verify deletion
        assertFalse(tasks.stream().anyMatch(taskView -> taskView.getId() == id2));
    }

    @Test
    public void testValidationRules() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-01", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 6, "2023-12-01", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 1", 3, "invalid-date", "Work");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", exception.getMessage());

        // Validate tag normalization
        int id = api.create("Task 1", 3, "2023-12-01", " Work  ", "  Home ");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("home,work", task.getTagsCsv());
    }

    @Test
    public void testFilteringAndSorting() {
        // Create tasks
        api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2023-12-02", "Work", "Personal");

        // Filter by completed (false)
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Filter by tag (normalized)
        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, tasks.size());
        tasks.forEach(taskView -> assertTrue(taskView.getTagsCsv().contains("work")));

        // Filter by priority range
        tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, tasks.size());
        tasks.forEach(taskView -> assertTrue(taskView.getPriority() >= 4 && taskView.getPriority() <= 5));

        // Filter by due bounds
        tasks = api.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, tasks.size());
        tasks.forEach(taskView -> assertEquals(LocalDate.of(2023, 12, 2), taskView.getDueIso().isEmpty() ? null : LocalDate.parse(taskView.getDueIso())));

        // Default sorting
        tasks = api.list(null, null, null, null, null, null, null);
        List<LocalDate> dueDates = tasks.stream()
                .map(taskView -> taskView.getDueIso().isEmpty() ? null : LocalDate.parse(taskView.getDueIso()))
                .collect(Collectors.toList());
        List<Integer> priorities = tasks.stream()
                .map(Main.TaskView::getPriority)
                .collect(Collectors.toList());
        List<Integer> ids = tasks.stream()
                .map(Main.TaskView::getId)
                .collect(Collectors.toList());

        for (int i = 0; i < dueDates.size() - 1; i++) {
            if (dueDates.get(i) != null && dueDates.get(i + 1) != null) {
                assertTrue(!dueDates.get(i).isAfter(dueDates.get(i + 1)) ||
                           (dueDates.get(i).isAfter(dueDates.get(i + 1)) && priorities.get(i) <= priorities.get(i + 1)) ||
                           (dueDates.get(i).isAfter(dueDates.get(i + 1)) && priorities.get(i).equals(priorities.get(i + 1)) && ids.get(i) <= ids.get(i + 1)));
            }
        }
    }

    @Test
    public void testDeterministicSummarization() {
        // Create tasks
        int id1 = api.create("Task 1", 3, "2023-12-01", "Work", "Urgent");
        int id2 = api.create("Task 2", 5, null, "Home");

        // Mark task as completed
        api.setCompleted(id1, true);

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("%d|Task 1|3|2023-12-01|true|urgent,work%n%d|Task 2|5||false|home",
                id1, id2);

        assertEquals(expectedSummary, summary);
    }
}