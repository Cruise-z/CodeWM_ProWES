import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
    }

    @Test
    void testCreateEditDelete() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify initial state
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Edit tasks
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Tag");

        // Verify updated state
        Main.TaskView updatedTaskA = api.list(null, null, null, "updated tag", null, null, null).get(0);
        assertEquals(id1, updatedTaskA.id);
        assertEquals("updated task a", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("updated tag", updatedTaskA.tagsCsv);

        // Delete a task
        api.delete(id2);

        // Verify deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());
        assertEquals(id1, remainingTasks.get(0).id);
    }

    @Test
    void testValidation() {
        // Test invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 6, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Priority", 0, "2024-01-01"));

        // Test invalid date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date", 3, "invalid-date"));

        // Test normal cases
        api.create("Valid Task", 3, "2024-01-01");
        api.create("Another Valid Task", 5, null);
    }

    @Test
    void testCompletionFiltering() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10");
        int id2 = api.create("Task B", 5, null);

        // Mark task as completed
        api.setCompleted(id2, true);

        // Verify filtering by completed status
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).id);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(id2, completeTasks.get(0).id);
    }

    @Test
    void testTagFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Verify filtering by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> nonExistentTasks = api.list(null, null, null, "nonexistent", null, null, null);
        assertTrue(nonExistentTasks.isEmpty());
    }

    @Test
    void testPriorityRangeFiltering() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10");
        api.create("Task B", 3, "2024-02-15");
        api.create("Task C", 5, "2024-03-31");

        // Verify filtering by priority range
        List<Main.TaskView> priority1And5Tasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(3, priority1And5Tasks.size());

        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priority2To4Tasks.size());

        List<Main.TaskView> priority4To4Tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(0, priority4To4Tasks.size());
    }

    @Test
    void testDueDateBoundsFiltering() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10");
        api.create("Task B", 5, "2024-02-15");
        api.create("Task C", 4, "2024-03-31");

        // Verify filtering by due date bounds
        List<Main.TaskView> allTasks = api.list(null, null, null, null, "2024-03-31", "2024-01-10", null);
        assertEquals(3, allTasks.size());

        List<Main.TaskView> firstHalfTasks = api.list(null, null, null, null, "2024-02-15", "2024-01-10", null);
        assertEquals(2, firstHalfTasks.size());

        List<Main.TaskView> secondHalfTasks = api.list(null, null, null, null, "2024-03-31", "2024-02-15", null);
        assertEquals(1, secondHalfTasks.size());

        List<Main.TaskView> nonExistentTasks = api.list(null, null, null, null, "2024-01-09", "2024-01-11", null);
        assertTrue(nonExistentTasks.isEmpty());
    }

    @Test
    void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-02-15", "A");
        api.create("Task B", 4, "2024-01-15", "A");
        api.create("Task C", 4, "2024-01-15", "B");
        api.create("Task D", 4, null, "A");

        // Verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(
            Arrays.asList("3", "4", "2", "1"),
            tasks.stream().map(task -> String.valueOf(task.id)).collect(Collectors.toList())
        );

        // Verify no sortSpec provided results in default sorting
        List<Main.TaskView> defaultSortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(
            Arrays.asList("3", "4", "2", "1"),
            defaultSortedTasks.stream().map(task -> String.valueOf(task.id)).collect(Collectors.toList())
        );
    }

    @Test
    void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-02-15", "Work", "Urgent");
        api.create("Task B", 4, "2024-01-15", "Home");
        api.create("Task C", 4, null, "Work", "Urgent");

        // Verify summarize method
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        String expectedSummary = 
            "3|task a|3|2024-02-15|false|urgent,work\n" +
            "4|task b|4|2024-01-15|false|home\n" +
            "5|task c|4||false|urgent,work";
        assertEquals(expectedSummary, summary);
    }
}