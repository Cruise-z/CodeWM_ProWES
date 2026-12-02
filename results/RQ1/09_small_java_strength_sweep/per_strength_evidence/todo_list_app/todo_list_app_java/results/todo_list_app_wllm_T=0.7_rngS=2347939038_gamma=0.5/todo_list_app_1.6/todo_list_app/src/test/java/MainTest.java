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
    void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Important");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details
        Main.TaskView taskA = tasks.stream().filter(task -> task.getId() == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Updated Task A", taskA.getTitle());
        assertEquals(4, taskA.getPriority());
        assertEquals("2024-02-15", taskA.getDueIso());
        assertEquals("important", taskA.getTagsCsv());

        Main.TaskView taskB = tasks.stream().filter(task -> task.getId() == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());

        // Delete task
        api.delete(id2);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Ensure task B is deleted
        taskB = tasks.stream().filter(task -> task.getId() == id2).findFirst().orElse(null);
        assertNull(taskB);
    }

    @Test
    void testCompletionAndFiltering() {
        // Create tasks
        int id1 = api.create("Task C", 2, "2024-01-12", "Shopping");
        int id2 = api.create("Task D", 4, "2024-02-12", "Work");
        int id3 = api.create("Task E", 1, "2024-03-12", "Personal");

        // Set completion state
        api.setCompleted(id1, true);
        api.setCompleted(id2, false);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id1, completedTasks.get(0).getId());

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        // List tasks by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id2, workTasks.get(0).getId());

        // List tasks by priority range
        List<Main.TaskView> priority2to4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2to4Tasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> dueBeforeMarch = api.list(null, null, null, null, "2024-02-28", null, null);
        assertEquals(2, dueBeforeMarch.size());

        List<Main.TaskView> dueAfterJanuary = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, dueAfterJanuary.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        int id1 = api.create("Task G", 2, "2024-01-12", "Shopping");
        int id2 = api.create("Task F", 4, null, "Work");
        int id3 = api.create("Task E", 1, "2024-03-12", "Personal");
        int id4 = api.create("Task D", 4, "2024-02-12", "Work");
        int id5 = api.create("Task C", 2, "2024-01-12", "Shopping");

        // List tasks and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(5, tasks.size());

        // Verify sort order: dueDate (asc, nulls last), priority (desc), id (asc)
        assertEquals(id2, tasks.get(0).getId()); // null dueDate
        assertEquals(id1, tasks.get(1).getId()); // 2024-01-12, priority 2, id 1
        assertEquals(id5, tasks.get(2).getId()); // 2024-01-12, priority 2, id 5
        assertEquals(id4, tasks.get(3).getId()); // 2024-02-12, priority 4, id 4
        assertEquals(id3, tasks.get(4).getId()); // 2024-03-12, priority 1, id 3
    }

    @Test
    void testSummarize() {
        // Create tasks
        int id1 = api.create("Task X", 2, "2024-01-12", "Shopping");
        int id2 = api.create("Task Y", 4, "2024-02-12", "Work");
        int id3 = api.create("Task Z", 1, "2024-03-12", "Personal");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        // Summarize tasks
        String summary = api.summarize(tasks);
        String expectedSummary = 
            "1|Task X|2|2024-01-12|false|shopping\n" +
            "2|Task Y|4|2024-02-12|false|work\n" +
            "3|Task Z|1|2024-03-12|false|personal";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Test invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 0, "2024-01-10"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Test invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Test invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Date Task", 3, "invalid-date"));
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd", exception.getMessage());
    }
}