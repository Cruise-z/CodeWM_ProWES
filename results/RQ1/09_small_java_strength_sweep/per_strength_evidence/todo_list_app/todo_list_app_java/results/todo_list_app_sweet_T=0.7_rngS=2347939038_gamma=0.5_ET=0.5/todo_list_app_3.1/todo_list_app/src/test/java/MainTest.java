import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.API.reset();
    }

    @Test
    void testCrudOperations() {
        // Create tasks
        int id1 = Main.API.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = Main.API.create("Task B", 5, null, "Home");

        // Validate IDs are unique and incremental
        assertEquals(1, id1);
        assertEquals(2, id2);

        // Edit a task
        Main.API.edit(id1, "Updated Task A", 2, "2024-02-15", "Personal", "Important");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        // Verify task details after edit
        Main.TaskView taskView1 = tasks.stream().filter(task -> task.getId() == id1).findFirst().orElseThrow();
        assertEquals("Updated Task A", taskView1.getTitle());
        assertEquals(2, taskView1.getPriority());
        assertEquals("2024-02-15", taskView1.getDueIso());
        assertTrue(taskView1.getTagsCsv().contains("personal"));
        assertTrue(taskView1.getTagsCsv().contains("important"));

        // Delete a task
        Main.API.delete(id2);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        // Ensure deleted task is not found
        Main.API.delete(id1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    void testCompletionToggle() {
        // Create a task
        int id = Main.API.create("Test Task", 4, "2024-01-30", "School");

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        // Complete the task
        Main.API.setCompleted(id, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // Verify task is marked as completed
        Main.TaskView taskView = completedTasks.stream().filter(task -> task.getId() == id).findFirst().orElseThrow();
        assertTrue(taskView.isCompleted());
    }

    @Test
    void testFiltering() {
        // Create tasks
        Main.API.create("Grocery Shopping", 2, "2024-02-01", "Personal");
        Main.API.create("Project Deadline", 5, "2024-02-15", "Work");
        Main.API.create("Call Mom", 1, null, "Personal");
        Main.API.create("Exercise", 3, "2024-02-10", "Health");

        // Filter by tag
        List<Main.TaskView> personalTasks = Main.API.list(null, null, null, "personal", null, null, null);
        assertEquals(2, personalTasks.size());

        // Filter by priority range
        List<Main.TaskView> lowPriorityTasks = Main.API.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // Filter by due date bounds
        List<Main.TaskView> upcomingTasks = Main.API.list(null, null, null, null, "2024-02-15", "2024-02-10", null);
        assertEquals(2, upcomingTasks.size());

        // Filter by completed
        Main.API.setCompleted(2, true);
        List<Main.TaskView> incompleteTasks = Main.API.list(false, null, null, null, null, null, null);
        assertEquals(3, incompleteTasks.size());

        List<Main.TaskView> completedTasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
    }

    @Test
    void testSorting() {
        // Create tasks
        Main.API.create("Task C", 2, "2024-02-01", "Personal");
        Main.API.create("Task B", 4, null, "Work");
        Main.API.create("Task A", 2, "2024-02-01", "Health");
        Main.API.create("Task D", 2, "2024-02-02", "Personal");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Verify default sorting order: due date (ascending, nulls last), priority (descending), id (ascending)
        assertEquals("Task C", tasks.get(0).getTitle());
        assertEquals("Task A", tasks.get(1).getTitle());
        assertEquals("Task D", tasks.get(2).getTitle());
        assertEquals("Task B", tasks.get(3).getTitle());
    }

    @Test
    void testSummarization() {
        // Create tasks
        Main.API.create("Read Book", 3, "2024-02-05", "Personal", "Urgent");
        Main.API.create("Write Report", 4, "2024-02-10", "Work");
        Main.API.create("Attend Meeting", 2, null, "Work");
        Main.API.create("Walk Dog", 1, "2024-02-06", "Personal");

        // List tasks
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Summarize tasks
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Read Book|3|2024-02-05|false|personal,urgent\n" +
                                 "3|Walk Dog|1|2024-02-06|false|personal\n" +
                                 "2|Write Report|4|2024-02-10|false|work\n" +
                                 "4|Attend Meeting|2|null|false|work";

        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2024-02-01"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 0, "2024-02-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 6, "2024-02-01"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Validate date format
        exception = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Valid Title", 3, "invalid-date"));
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }
}