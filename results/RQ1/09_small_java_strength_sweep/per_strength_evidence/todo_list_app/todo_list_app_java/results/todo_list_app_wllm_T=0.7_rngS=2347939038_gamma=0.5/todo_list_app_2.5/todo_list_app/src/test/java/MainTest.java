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
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate task creation
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Personal", "Important");

        // Validate task edit
        Main.TaskView editedTaskA = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTaskA.title);
        assertEquals(4, editedTaskA.priority);
        assertEquals("2024-02-15", editedTaskA.dueIso);
        assertEquals("important,personal", editedTaskA.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> remainingTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, remainingTasks.size());

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-02-16"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-16"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Validate tag normalization
        Main.TaskView taskWithNormalizedTags = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("important,personal", taskWithNormalizedTags.tagsCsv);
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-02-15", "Personal");
        api.create("Task C", 2, null, "Home");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks by completion
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
        assertEquals(1, completeTasks.size());

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // List tasks by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> withinDueDateTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(1, withinDueDateTasks.size());

        // Validate default sorting
        List<Main.TaskView> allTasksSorted = api.list(null, null, null, null, null, null, null);
        assertEquals("2024-01-10", allTasksSorted.get(0).dueIso);
        assertEquals(null, allTasksSorted.get(1).dueIso);
        assertEquals("2024-02-15", allTasksSorted.get(2).dueIso);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-02-15", "Personal");
        api.create("Task C", 2, null, "Home");

        // Complete a task
        api.setCompleted(2, true);

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Validate deterministic summary
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                 "3|Task C|2||false|home\n" +
                                 "2|Task B|5|2024-02-15|true|personal";
        assertEquals(expectedSummary, summary);
    }
}