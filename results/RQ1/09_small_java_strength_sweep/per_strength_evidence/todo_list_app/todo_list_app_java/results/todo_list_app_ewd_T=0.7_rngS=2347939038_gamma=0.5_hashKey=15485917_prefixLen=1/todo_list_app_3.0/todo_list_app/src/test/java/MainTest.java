import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
    public void testMainEntry() {
        Main main = new Main();
        main.main(new String[]{});
        // Verify that the entry point starts and returns without side effects
        assertNotNull(api);
    }

    @Test
    public void testTaskCrudWithValidation() {
        // Create valid task
        int id1 = api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id1);

        // Create another valid task with null due date
        int id2 = api.create("Task 2", 5, null, "Home");
        assertEquals(2, id2);

        // Validate invalid priority
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2024-01-15", "Personal");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-15", "Personal");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        // Validate invalid due date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "Personal");
        });
        assertTrue(exception.getMessage().contains("Date must be in ISO format yyyy-MM-dd"));

        // Edit task with valid data
        api.edit(id1, "Updated Task 1", 4, "2024-02-15", "Work", "Updated");

        // Delete task
        api.delete(id1);
        assertFalse(api.list(null, null, null, null, null, null, null).stream().anyMatch(t -> t.id == id1));

        // Verify task remains
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(2, tasks.get(0).id);
    }

    @Test
    public void testTaskCompletionAndFilteringSorting() {
        // Create multiple tasks
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2024-01-05", "Personal", "Urgent");

        // Mark task as completed
        api.setCompleted(1, true);
        api.setCompleted(2, true);
        api.setCompleted(3, false);

        // Filter by completed flag
        List<Main.TaskView> tasksNotCompleted = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasksNotCompleted.size());
        assertEquals(3, tasksNotCompleted.get(0).id);

        List<Main.TaskView> tasksCompleted = api.list(true, null, null, null, null, null, null);
        assertEquals(2, tasksCompleted.size());

        // Filter by tag
        List<Main.TaskView> tasksWithTagUrgent = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, tasksWithTagUrgent.size());
        assertEquals(3, tasksWithTagUrgent.get(0).id);

        // Filter by priority range
        List<Main.TaskView> tasksWithPriorityBetween3And4 = api.list(null, 3, 4, null, null, null, null);
        assertEquals(1, tasksWithPriorityBetween3And4.size());
        assertEquals(1, tasksWithPriorityBetween3And4.get(0).id);

        // Filter by due date bounds
        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2024-01-09", "2024-01-06", null);
        assertEquals(1, tasksBetweenDates.size());
        assertEquals(3, tasksBetweenDates.get(0).id);

        // Verify default sort order: due date (asc, nulls last), priority (desc), id (asc)
        List<Main.TaskView> tasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasksSorted.get(0).id);  // Due date 01-05, priority 4, id 3
        assertEquals(1, tasksSorted.get(1).id);  // Due date 01-10, priority 3, id 1
        assertNull(tasksSorted.get(1).dueIso);   // Due date null, priority 5, id 2
        assertEquals(2, tasksSorted.get(2).id);
    }

    @Test
    public void testDeterministicSummary() {
        // Create multiple tasks
        api.create("Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 4, "2024-01-05", "Personal", "Urgent");

        // Mark task as completed
        api.setCompleted(1, true);
        api.setCompleted(2, true);
        api.setCompleted(3, false);

        // Get all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Generate summary
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task 1|3|2024-01-10|true|urgent,work",
                "2|Task 2|5||true|home",
                "3|Task 3|4|2024-01-05|false|personal,urgent"
        );
        assertEquals(expectedSummary, summary);
    }
}