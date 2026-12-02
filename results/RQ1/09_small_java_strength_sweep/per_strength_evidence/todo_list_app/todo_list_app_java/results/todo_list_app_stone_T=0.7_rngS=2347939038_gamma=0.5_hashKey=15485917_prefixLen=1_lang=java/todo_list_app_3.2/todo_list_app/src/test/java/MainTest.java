import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Verify task creation
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit task
        Main.API.edit(id1, "Updated Task A", 4, null, "UpdatedTag");

        // Verify task update
        Main.TaskView updatedTask = Main.API.list(null, null, null, "updatedtag", null, null, null).get(0);
        assertEquals(4, updatedTask.priority);
        assertEquals("updatedtag", updatedTask.tagsCsv);

        // Delete task
        Main.API.delete(id2);

        // Verify task deletion
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        // Validate title and priority
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 6, "2024-01-01", "InvalidTag");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Valid Title", 0, "2024-01-01", "InvalidTag");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));
    }

    @Test
    public void testFilteringAndSorting() {
        // Create multiple tasks
        Main.API.create("Task 1", 3, "2023-12-01", "Work", "Personal");
        Main.API.create("Task 2", 4, "2023-12-02", "Home");
        Main.API.create("Task 3", 2, "2023-12-03", "Work", "Health");

        // Filter by tag
        List<Main.TaskView> workTasks = Main.API.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> mediumPriorityTasks = Main.API.list(null, 3, 3, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());

        // Filter by completion status
        Main.API.setCompleted(1, true);
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Filter by date bounds
        List<Main.TaskView> tasksInRange = Main.API.list(null, null, null, null, "2023-12-02", "2023-12-02", null);
        assertEquals(1, tasksInRange.size());

        // Default sorting (due asc, priority desc, id asc)
        List<Main.TaskView> sortedTasks = Main.API.list(null, null, null, null, null, null, null);
        List<LocalDate> dueDates = sortedTasks.stream()
                                              .map(task -> task.dueIso != null ? LocalDate.parse(task.dueIso) : null)
                                              .collect(Collectors.toList());
        List<Integer> priorities = sortedTasks.stream()
                                              .map(task -> task.priority)
                                              .collect(Collectors.toList());
        List<Integer> ids = sortedTasks.stream()
                                        .map(task -> task.id)
                                        .collect(Collectors.toList());

        for (int i = 0; i < sortedTasks.size() - 1; i++) {
            if (dueDates.get(i) != null && dueDates.get(i + 1) != null) {
                assertTrue(dueDates.get(i).isBefore(dueDates.get(i + 1)) || 
                           (dueDates.get(i).isEqual(dueDates.get(i + 1)) && 
                            (priorities.get(i) > priorities.get(i + 1) || 
                             (priorities.get(i).equals(priorities.get(i + 1)) && 
                              ids.get(i) < ids.get(i + 1)))));
            }
        }
    }

    @Test
    public void testDeterministicSummarization() {
        Main.API.create("Task X", 3, "2023-06-01", "SummaryTestTag");
        Main.API.create("Task Y", 5, null, "SummaryTestTag");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, "summarytesttag", null, null, null);

        String summary = Main.API.summarize(tasks);
        String expectedSummary = String.format("1|Task X|3|2023-06-01|false|summarytesttag\n" +
                                               "2|Task Y|5||false|summarytesttag");

        assertEquals(expectedSummary, summary);
    }
}