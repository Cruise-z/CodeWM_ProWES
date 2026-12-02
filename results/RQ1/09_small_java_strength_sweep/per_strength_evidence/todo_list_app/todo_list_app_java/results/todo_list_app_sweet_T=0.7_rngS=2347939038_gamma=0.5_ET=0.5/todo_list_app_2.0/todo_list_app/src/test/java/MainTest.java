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
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).stream()
                .filter(task -> task.id == id1)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Task not found after edit"));
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
        assertEquals("important,personal", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDeletion.size());
        assertFalse(tasksAfterDeletion.stream().anyMatch(task -> task.id == id2));

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, null));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, null));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertTrue(exception.getMessage().startsWith("Invalid date format. Expected ISO format (yyyy-MM-dd)"));
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-01-15", "Work");
        api.create("Task D", 5, "2024-01-12", "Personal");
        api.create("Task E", 1, null, "Health");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks by completed status
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(2, completedTasks.get(0).id);

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(1, workTasks.get(0).id);

        // List tasks by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-15", "2024-01-12", null);
        assertEquals(2, dueTasks.size());

        // Validate default sorting
        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
        assertEquals(2, allTasks.get(0).id); // Completed first
        assertEquals(1, allTasks.get(1).id); // Then by due date, nulls last
        assertEquals(3, allTasks.get(2).id); // Finally by priority desc
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task F", 4, "2024-02-20", "Gym");
        api.create("Task G", 2, null, "Study", "Exam");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task C|2|2024-01-15|false|work\n" +
                               "2|Task D|5|2024-01-12|true|\n" +
                               "3|Task E|1||false|health\n" +
                               "4|Task F|4|2024-02-20|false|gym\n" +
                               "5|Task G|2||false|exam";

        assertEquals(expectedSummary, summary);
    }
}