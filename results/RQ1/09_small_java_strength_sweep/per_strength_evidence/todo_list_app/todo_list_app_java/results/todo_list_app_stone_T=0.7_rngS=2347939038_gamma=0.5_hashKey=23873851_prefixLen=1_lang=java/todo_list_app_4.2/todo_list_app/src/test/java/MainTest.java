import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateEditDelete() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Validate creation
        List<Main.TaskView> initialList = api.list(null, null, null, null, null, null, null);
        assertEquals(2, initialList.size());

        // Edit tasks
        api.edit(taskId1, "Updated Task A", 2, "2024-01-11");
        api.edit(taskId2, null, null, null, "Home", "Important");

        // Validate edit
        Main.TaskView taskA = findTaskById(initialList, taskId1);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.title);
        assertEquals(2, taskA.priority);
        assertEquals("2024-01-11", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("Work") && taskA.tagsCsv.contains("Urgent"));

        Main.TaskView taskB = findTaskById(initialList, taskId2);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title); // No change to title
        assertEquals(5, taskB.priority); // No change to priority
        assertNull(taskB.dueIso); // No change to dueDate
        assertTrue(taskB.tagsCsv.contains("Home") && taskB.tagsCsv.contains("important"));

        // Delete tasks
        api.delete(taskId1);
        api.delete(taskId2);

        // Validate deletion
        List<Main.TaskView> emptyList = api.list(null, null, null, null, null, null, null);
        assertTrue(emptyList.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete me", 3, "2024-01-10", "Work");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // Validate completion
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        Main.TaskView task = findTaskById(completedTasks, taskId);
        assertNotNull(task);
        assertTrue(task.completed);
    }

    @Test
    public void testFilters() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 1, "2024-01-11", "Home");
        int taskId3 = api.create("Medium Priority", 3, null, "Work", "Urgent");
        
        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, completedTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(2, dueDateTasks.size());

        // Combined filters
        List<Main.TaskView> combinedTasks = api.list(false, 2, 4, "Work", null, null, null);
        assertEquals(0, combinedTasks.size()); // No match
    }

    @Test
    public void testSorters() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 1, "2024-01-11", "Home");
        int taskId3 = api.create("Medium Priority", 3, null, "Work", "Urgent");
        
        // Default sorting: byDueDate, then byPriority, then byId
        List<Main.TaskView> sortedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        // Validate dueDate sorting (null comes last)
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        assertEquals(formatter.parse("2024-01-10"), LocalDate.parse(sortedTasks.get(0).dueIso));
        assertEquals(formatter.parse("2024-01-11"), LocalDate.parse(sortedTasks.get(1).dueIso));
        assertNull(sortedTasks.get(2).dueIso);

        // Validate priority sorting within the same dueDate
        List<Main.TaskView> sameDueDateTasks = sortedTasks.stream()
                .limit(2)
                .collect(Collectors.toList());
        assertEquals(5, sameDueDateTasks.get(0).priority); // High priority first
        assertEquals(1, sameDueDateTasks.get(1).priority); // Then low priority

        // Validate id as final tie-breaker
        List<Main.TaskView> samePriorityTasks = sortedTasks.stream()
                .skip(2)
                .limit(2)
                .collect(Collectors.toList());
        assertEquals(taskId2, samePriorityTasks.get(0).id); // Lower id first
        assertEquals(taskId3, samePriorityTasks.get(1).id); // Then higher id
    }

    @Test
    public void testSummarize() {
        int taskId1 = api.create("High Priority", 5, "2024-01-10", "Work");
        int taskId2 = api.create("Low Priority", 1, "2024-01-11", "Home");
        
        // List all tasks
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String expectedSummary = String.format("%d|High Priority|5|2024-01-10|false|work\n%d|Low Priority|1|2024-01-11|false|home", taskId1, taskId2);

        // Validate summarization
        String summary = api.summarize(taskViews);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidInput() {
        // Invalid title
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be blank", e1.getMessage());

        // Invalid priority
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", e2.getMessage());

        // Invalid date
        Exception e3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "Work");
        });
        assertTrue(e3.getCause() instanceof java.time.format.DateTimeParseException);

        // Invalid tags
        Exception e4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "2024-01-10", "");
        });
        // No exception thrown for empty tags, but tags will just be ignored

        // Editing with invalid priority
        int taskId = api.create("Valid Title", 3, "2024-01-10", "Work");
        Exception e5 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, null, 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", e5.getMessage());

        // Editing with invalid date
        Exception e6 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, null, 3, "invalid-date", "Work");
        });
        assertTrue(e6.getCause() instanceof java.time.format.DateTimeParseException);

        // Deleting non-existing task
        Exception e7 = assertThrows(NoSuchElementException.class, () -> {
            api.delete(-1);
        });
        assertEquals("Task not found", e7.getMessage());

        // Updating non-existing task
        Exception e8 = assertThrows(NoSuchElementException.class, () -> {
            api.setCompleted(-1, true);
        });
        assertEquals("Task not found", e8.getMessage());

        // Finding non-existing task
        Exception e9 = assertThrows(NoSuchElementException.class, () -> {
            Main.TaskView task = findTaskById(api.list(false, null, null, null, null, null, null), -1);
            fail(); // Expect exception before reaching this line
        });
    }

    private Main.TaskView findTaskById(List<Main.TaskView> taskViews, int id) {
        return taskViews.stream()
                .filter(taskView -> taskView.id == id)
                .findFirst()
                .orElse(null);
    }
}