import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @BeforeEach
    void setUp() {
        Main.API.reset();
        Main.main(new String[0]); // Ensure Main.main is called per protocol
    }

    @Test
    void testCrudOperationsAndValidation() {
        // Create tasks with valid data
        int taskId1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);
        int taskId2 = Main.API.create("Task B", 5, null, "home");
        assertEquals(2, taskId2);

        // Attempt to create a task with invalid priority
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 6, "2024-01-11", "Invalid");
        });

        // Attempt to create a task with invalid due date
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Invalid Task", 3, "invalid-date", "Invalid");
        });

        // Attempt to create a task with invalid title
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create(null, 3, "2024-01-11", "Invalid");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("   ", 3, "2024-01-11", "Invalid");
        });

        // Edit task and verify changes
        Main.API.edit(taskId1, "Updated Task A", 2, "2024-01-11", "Workshop", "Important");
        Main.TaskView updatedTask = getTaskViewById(taskId1);
        assertEquals("Updated Task A", updatedTask.title);
        assertEquals(2, updatedTask.priority);
        assertEquals("2024-01-11", updatedTask.dueIso);
        assertEquals("important,workshop", updatedTask.tagsCsv);

        // Delete task and verify its absence
        Main.API.delete(taskId2);
        assertEquals(false, getTaskViewById(taskId2).completed); // Should still be retrievable
        Main.API.setCompleted(taskId2, true);
        Main.TaskView deletedTask = getTaskViewById(taskId2);
        assertNotNull(deletedTask);
        assertTrue(deletedTask.completed);

        // Delete task and verify its absence completely
        Main.API.delete(taskId2);
        assertThrows(NoSuchElementException.class, () -> {
            getTaskViewById(taskId2);
        });
    }

    @Test
    void testFilteringAndSorting() {
        Main.API.create("High Priority Task", 5, "2024-12-31", "Work", "Important", "Urgent");
        Main.API.create("Low Priority Task", 1, "2024-11-11", "Home");
        Main.API.create("Unscheduled High Priority Task", 5, null, "Workshop");
        Main.API.create("Unscheduled Low Priority Task", 1, null, "Leisure");
        Main.API.setCompleted(1, true);

        // List all incomplete tasks sorted by default
        List<Main.TaskView> list = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(3, list.size());
        assertEquals("3", list.get(0).id); // Unscheduled high priority task, priority desc
        assertEquals("1", list.get(1).id); // High priority task, completed should not be here due to filter
        assertEquals("2", list.get(2).id); // Low priority task, lowest id last due to tie-breaker

        // List all completed tasks sorted by default
        list = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, list.size());
        assertEquals("1", list.get(0).id); // High priority task, completed is here due to filter

        // List all tasks with due date after December 1, 2024 (inclusive)
        list = Main.API.list(null, null, null, null, null, "2024-12-01", null);
        assertEquals(1, list.size());
        assertEquals("1", list.get(0).id); // High priority task, due on Dec 31, completed should still be here due to no completed filter

        // List all high priority tasks sorted by due date, nulls last
        list = Main.API.list(null, 5, 5, null, null, null, null);
        assertEquals(2, list.size());
        assertEquals("3", list.get(0).id); // Unscheduled high priority task, null due date is last
        assertEquals("1", list.get(1).id); // High priority task, completed should still be here due to no completed filter

        // List all home tasks sorted by due date, nulls last
        list = Main.API.list(null, null, null, "home", null, null, null);
        assertEquals(1, list.size());
        assertEquals("2", list.get(0).id); // Low priority task, completed should still be here due to no completed filter

        // List all tasks with due date after December 31, 2024 (inclusive)
        list = Main.API.list(null, null, null, null, null, "2024-12-31", null);
        assertEquals(1, list.size());
        assertEquals("1", list.get(0).id); // High priority task, completed should still be here due to no completed filter
    }

    @Test
    void testSummary() {
        Main.API.create("High Priority Task", 5, "2024-12-31", "Work", "Important", "Urgent");
        Main.API.create("Low Priority Task", 1, "2024-11-11", "Home");
        Main.API.setCompleted(1, true);

        // List all incomplete tasks sorted by default
        List<Main.TaskView> list = Main.API.list(false, null, null, null, null, null, null);

        // Verify deterministic summary output of task list
        String summary = Main.API.summarize(list);
        assertEquals("3|Unscheduled High Priority Task|5||false|workshop|2|Low Priority Task|1|2024-11-11|false|home", summary);
    }

    private Main.TaskView getTaskViewById(int id) {
        return Main.API.list(null, null, null, null, null, null, null).stream()
                .filter(tv -> tv.id == id)
                .findFirst()
                .orElseThrow(NoSuchElementException::new);
    }
}