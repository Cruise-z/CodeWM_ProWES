import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create valid task
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        // Create another valid task
        int taskId2 = api.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Edit existing task
        api.edit(taskId1, "Task A (Updated)", 5, "2024-01-20", "Work", "High Priority");
        List<Main.TaskView> updatedTaskList = api.list(null, null, null, null, null, null, null);
        assertEquals("Task A (Updated)|High Priority,Work", updatedTaskList.get(0).tagsCsv);

        // Delete task
        api.delete(taskId2);
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());

        // Attempt to create task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-01-01", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Attempt to create task with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 5, "invalid-date", "Invalid");
        });
        assertEquals("Invalid ISO date format: invalid-date", exception.getMessage());

        // Attempt to create task with empty title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 5, "2024-01-01", "Invalid");
        });
        assertEquals("Title cannot be empty.", exception.getMessage());

        // Ensure id immutability
        assertEquals(1, updatedTaskList.get(0).id);
    }

    @Test
    void testCompletionAndFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-01", "Work", "High Priority");

        // Toggle completion
        api.setCompleted(1, true);
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
        assertEquals("Work", workTasks.get(0).tagsCsv);

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals("Task C", lowPriorityTasks.get(0).title);

        // Filter by due bounds
        List<Main.TaskView> dueBefore2024 = api.list(null, null, null, null, "2024-01-01", null, null);
        assertEquals(1, dueBefore2024.size());
        assertEquals("Task C", dueBefore2024.get(0).title);

        List<Main.TaskView> dueAfter2024 = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(0, dueAfter2024.size());
    }

    @Test
    void testSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-01", "Work", "High Priority");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task C|1|false|2024-01-01|Work,High Priority",
                     sortedTasks.get(0).id + "|" +
                     sortedTasks.get(0).title + "|" +
                     sortedTasks.get(0).priority + "|" +
                     (sortedTasks.get(0).dueIso == null ? "" : sortedTasks.get(0).dueIso) + "|" +
                     (sortedTasks.get(0).tagsCsv));

        assertEquals("Task A|3|false|2024-01-10|Work,Urgent",
                     sortedTasks.get(1).id + "|" +
                     sortedTasks.get(1).title + "|" +
                     sortedTasks.get(1).priority + "|" +
                     (sortedTasks.get(1).dueIso == null ? "" : sortedTasks.get(1).dueIso) + "|" +
                     (sortedTasks.get(1).tagsCsv));

        assertEquals("Task B|5|false||Home",
                     sortedTasks.get(2).id + "|" +
                     sortedTasks.get(2).title + "|" +
                     sortedTasks.get(2).priority + "|" +
                     (sortedTasks.get(2).dueIso == null ? "" : sortedTasks.get(2).dueIso) + "|" +
                     (sortedTasks.get(2).tagsCsv));
    }

    @Test
    void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 1, "2024-01-01", "Work", "High Priority");

        List<Main.TaskView> taskList = api.list(null, null, null, null, null, null, null);

        String summary = api.summarize(taskList);
        assertEquals("1|Task A|3|2024-01-10|false|Work,Urgent\n2|Task B|5||false|Home\n3|Task C|1|2024-01-01|false|Work,High Priority",
                     summary);
    }
}