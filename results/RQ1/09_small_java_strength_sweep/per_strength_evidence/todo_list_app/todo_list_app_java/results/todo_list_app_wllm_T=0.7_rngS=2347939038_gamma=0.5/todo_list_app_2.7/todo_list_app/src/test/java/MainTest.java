import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[0]);
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "home");

        // Validate task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.getTitle());
        assertEquals(4, editedTaskA.getPriority());
        assertEquals("2024-02-15", editedTaskA.getDueIso());
        assertEquals("important,personal", editedTaskA.getTagsCsv());

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDeletion.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, null));
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        // Validate invalid title
        Exception emptyTitleException = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertTrue(emptyTitleException.getMessage().contains("Title cannot be null or blank"));

        // Validate invalid date format
        Exception dateFormatException = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 2, "invalid-date"));
        assertTrue(dateFormatException.getMessage().contains("Invalid date format"));
    }

    @Test
    void testCompletionToggleAndFiltering() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-02-20");
        int id2 = api.create("Task D", 4, "2024-02-25", "Work");
        int id3 = api.create("Task E", 1, null, "Personal");

        // Set completion
        api.setCompleted(id2, true);

        // Validate completion toggle
        Main.TaskView completedTaskD = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTaskD.isCompleted());

        // Filter by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priority2To4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2To4Tasks.size());

        // Filter by due date bounds
        List<Main.TaskView> withinDueDateBounds = api.list(null, null, null, null, "2024-02-30", "2024-02-15", null);
        assertEquals(2, withinDueDateBounds.size());

        // Validate task with no due date is not included in date bounds filter
        List<Main.TaskView> noDueDateInBounds = api.list(null, null, null, null, "2024-02-30", "2024-02-15", null);
        assertFalse(noDueDateInBounds.stream().anyMatch(task -> task.getId() == id3));
    }

    @Test
    void testSorting() {
        // Create tasks
        int id1 = api.create("Task G", 3, "2024-02-20");
        int id2 = api.create("Task H", 2, "2024-02-25", "Work");
        int id3 = api.create("Task I", 4, "2024-02-20");
        int id4 = api.create("Task J", 2, "2024-02-20");

        // Validate default sorting: due asc (nulls last), then priority desc, then id asc
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(id1, sortedTasks.get(0).getId());
        assertEquals(id4, sortedTasks.get(1).getId());
        assertEquals(id2, sortedTasks.get(2).getId());
        assertEquals(id3, sortedTasks.get(3).getId());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        int id1 = api.create("Task K", 2, "2024-02-20");
        int id2 = api.create("Task L", 4, "2024-02-25", "Work");
        int id3 = api.create("Task M", 1, null, "Personal");

        // Summarize tasks
        String summary = api.summarize(api.list(null, null, null, null, null, null, null));

        // Validate deterministic summary string format
        assertEquals(
                "1|Task K|2|2024-02-20|false|\n" +
                "3|Task M|1||false|personal\n" +
                "2|Task L|4|2024-02-25|false|work",
                summary);
    }
}