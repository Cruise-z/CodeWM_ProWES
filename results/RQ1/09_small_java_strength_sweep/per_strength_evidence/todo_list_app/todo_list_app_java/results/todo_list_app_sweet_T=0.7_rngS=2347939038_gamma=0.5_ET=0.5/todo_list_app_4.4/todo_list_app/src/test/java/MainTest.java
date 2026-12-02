import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the Main entry point
        api = new Main.API();
        api.reset(); // Ensure a clean slate before each test
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique and auto-incrementing
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important", "Personal");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        Main.TaskView updatedTaskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(updatedTaskA);
        assertEquals("Updated Task A", updatedTaskA.title);
        assertEquals(4, updatedTaskA.priority);
        assertEquals("2024-02-15", updatedTaskA.dueIso);
        assertEquals("important,personal", updatedTaskA.tagsCsv);

        // Delete a task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Validate creation fails with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Task", 6, "2024-02-15", "InvalidTag");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate creation fails with invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-02-15", "InvalidTag");
        });
        assertEquals("Invalid title", exception.getMessage());

        // Validate creation fails with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "InvalidTag");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-02-15", "Study");
        api.create("Task D", 4, "2024-02-14", "Study", "Important");
        api.create("Task E", 2, "2024-02-16", "Sports");
        api.create("Task F", 2, null, "Chores");
        api.create("Task G", 2, "2024-02-16", "Chores", "Housekeeping");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // List tasks by uncompleted
        List<Main.TaskView> uncompletedTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(4, uncompletedTasks.size());

        // List tasks by tag (normalized)
        List<Main.TaskView> studyTasks = api.list(null, null, null, "study", null, null, null);
        assertEquals(2, studyTasks.size());

        // List tasks by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // List tasks by due date bounds inclusive
        List<Main.TaskView> withinDates = api.list(null, null, null, null, "2024-02-16", "2024-02-16", null);
        assertEquals(2, withinDates.size());

        // List tasks by default sorting
        List<Main.TaskView> defaultSorted = api.list(null, null, null, null, null, null, null);
        assertEquals(5, defaultSorted.size());
        assertEquals(4, defaultSorted.get(0).id); // Task F, due null (last), id lowest
        assertEquals(5, defaultSorted.get(1).id); // Task G, due 2024-02-16, id lowest
        assertEquals(2, defaultSorted.get(2).id); // Task D, due 2024-02-14, id lowest
        assertEquals(1, defaultSorted.get(3).id); // Task C, due 2024-02-15, id lowest
        assertEquals(3, defaultSorted.get(4).id); // Task E, due 2024-02-16, id highest

        // List tasks by custom sort specification if implemented
        // Currently using default comparator as placeholder for sorting by custom spec
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task H", 2, "2024-02-15", "Travel");
        api.create("Task I", 4, "2024-02-14", "Travel", "Important");
        api.create("Task J", 2, "2024-02-16", "Health");
        api.create("Task K", 2, null, "Finance");
        api.create("Task L", 2, "2024-02-16", "Finance", "Budgeting");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals(
                "5|Task H|2|2024-02-15||travel\n" +
                "6|Task I|4|2024-02-14||travel,important\n" +
                "7|Task J|2|2024-02-16||health\n" +
                "8|Task K|2||||finance\n" +
                "9|Task L|2|2024-02-16||done,finance,budgeting",
                summary);

        // Ensure stable output across runs
        String repeatedSummary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals(summary, repeatedSummary);
    }
}