import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    void testCRUDAndValidation() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Validate IDs are unique
        assertNotEquals(id1, id2);

        // Edit tasks
        api.edit(id1, "Updated Task A", 4, null);
        Main.TaskView taskAView = api.list(null, null, null, "work", null, null, null).get(0);
        assertEquals("Updated Task A", taskAView.title);
        assertEquals(4, taskAView.priority);

        // Delete task
        api.delete(id2);
        List<Main.TaskView> taskViewsAfterDelete = api.list(null, null, null, null, null, null, null);
        assertEquals(1, taskViewsAfterDelete.size());

        // Validate creation errors
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-11"));
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-11"));
        assertEquals("Invalid priority", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());
    }

    @Test
    void testCompletionFilterSorting() {
        // Create tasks
        api.create("Task C", 2, "2024-02-01", "Personal");
        api.create("Task D", 4, "2024-02-02", "Work");
        api.create("Task E", 1, "2024-02-02", "Personal");

        // Complete a task
        api.setCompleted(2, true);

        // List tasks by completed
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List tasks by tag, including normalization
        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(2, personalTasks.size());

        // List tasks by priority range
        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(2, lowPriorityTasks.size());

        // List tasks by due date bounds
        List<Main.TaskView> dueInFebruary = api.list(null, null, null, null, LocalDate.of(2024, 2, 28), LocalDate.of(2024, 2, 1), null);
        assertEquals(2, dueInFebruary.size());

        // Verify default sorting
        Main.TaskView firstTaskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals(LocalDate.of(2024, 2, 1), firstTaskView.dueDate);
        assertEquals(false, firstTaskView.completed);
        assertEquals(2, firstTaskView.priority);
    }

    @Test
    void testDeterministicSummarize() {
        // Create tasks
        int id1 = api.create("First Task", 2, "2024-02-01", "Tag1");
        int id2 = api.create("Second Task", 4, "2024-02-02", "Tag2");
        api.setCompleted(id2, true);

        // List and summarize tasks
        List<Main.TaskView> taskViews = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        // Expected summary string
        String expectedSummary = "1|First Task|2|2024-02-01|false|tag1\n2|Second Task|4|2024-02-02|true|tag2";
        assertEquals(expectedSummary, summary);
    }
}