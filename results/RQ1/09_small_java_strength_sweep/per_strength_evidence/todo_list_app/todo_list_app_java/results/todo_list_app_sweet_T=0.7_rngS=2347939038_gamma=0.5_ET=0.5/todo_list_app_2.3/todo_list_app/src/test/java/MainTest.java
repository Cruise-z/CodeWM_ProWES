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
        Main.TaskView editedTask = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", editedTask.title);
        assertEquals(4, editedTask.priority);
        assertEquals("2024-02-15", editedTask.dueIso);
        assertEquals("important,personal", editedTask.tagsCsv);

        // Delete task
        api.delete(id2);

        // Validate task deletion
        List<Main.TaskView> tasksAfterDeletion = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasksAfterDeletion.size());
        assertEquals(id1, tasksAfterDeletion.get(0).id);

        // Validate invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd", exception.getMessage());
    }

    @Test
    void testCompletionAndFilteringSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-01-01", "Work");
        api.create("Task D", 4, "2024-02-01", "Home");
        api.create("Task E", 4, "2024-02-01", "Work");
        api.create("Task F", 1, null, "Personal");

        // Set some tasks as completed
        api.setCompleted(2, true);
        api.setCompleted(4, true);

        // List tasks by completion
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completeTasks.size());

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        // List tasks by priority range
        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> dueBeforeFebTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(2, dueBeforeFebTasks.size());

        List<Main.TaskView> dueAfterJanTasks = api.list(null, null, null, null, null, "2024-01-31", null);
        assertEquals(2, dueAfterJanTasks.size());

        // Default sorting test (dueDate ascending, nulls last, priority descending, id ascending)
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("1|Task C|2|2024-01-01|false|work", sortedTasks.get(0).toString());
        assertEquals("2|Task D|4|2024-02-01|true|home", sortedTasks.get(1).toString());
        assertEquals("3|Task E|4|2024-02-01|false|work", sortedTasks.get(2).toString());
        assertEquals("4|Task F|1|null|true|personal", sortedTasks.get(3).toString());
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        api.create("Task G", 2, "2024-01-01", "Study");
        api.create("Task H", 4, "2024-02-01", "Travel");
        api.create("Task I", 4, "2024-02-01", "Study");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = "1|Task G|2|2024-01-01|false|study\n" +
                                 "2|Task H|4|2024-02-01|false|travel\n" +
                                 "3|Task I|4|2024-02-01|false|study";

        // Validate summary
        assertEquals(expectedSummary, summary);
    }
}