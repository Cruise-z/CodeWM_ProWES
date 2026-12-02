import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCRUDOperations() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // Verify creation
        assertEquals(id1, 1);
        assertEquals(id2, 2);

        // Edit task
        api.edit(id1, "Updated Task A", 4, "2024-02-15", "Updated Work");

        // Verify edit
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 2);
        assertEquals(tasks.get(0).getTitle(), "Updated Task A");
        assertEquals(tasks.get(0).getPriority(), 4);
        assertEquals(tasks.get(0).getDueIso(), "2024-02-15");
        assertEquals(tasks.get(0).getTagsCsv(), "updated work");

        // Delete task
        api.delete(id2);

        // Verify deletion
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 1);
        assertEquals(tasks.get(0).getTitle(), "Updated Task A");
    }

    @Test
    public void testValidation() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-02-15", "Error"));
        assertEquals(exception.getMessage(), "Priority must be between 1 and 5");

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-02-15", "Error"));
        assertEquals(exception.getMessage(), "Title cannot be null or blank");

        // Invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date", "Error"));
        assertEquals(exception.getMessage(), "Invalid date format, expected yyyy-MM-dd");

        // Normalization
        int id = api.create(" Task D ", 1, " 2024-02-15 ", " Tag1 ", " TAG2 ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.get(0).getTitle(), "Task D");
        assertEquals(tasks.get(0).getTagsCsv(), "tag1,tag2");
    }

    @Test
    public void testCompletionAndFilters() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-01-30", "Work", "Urgent");

        // Set completion
        api.setCompleted(2, true);

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(completedTasks.size(), 1);
        assertTrue(completedTasks.get(0).isCompleted());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(workTasks.size(), 2);

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(priorityTasks.size(), 1);
        assertEquals(priorityTasks.get(0).getTitle(), "Task C");

        // Filter by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-02-15", "2024-02-15", null);
        assertEquals(dueTasks.size(), 1);
        assertEquals(dueTasks.get(0).getTitle(), "Task B");
    }

    @Test
    public void testSorting() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Urgent");
        api.create("Task D", 4, "2024-02-15", "Work", "Urgent");

        // Verify default sorting (dueDate asc, nulls last, priority desc, id asc)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(tasks.size(), 4);
        assertEquals(tasks.get(0).getTitle(), "Task A");
        assertEquals(tasks.get(1).getTitle(), "Task C");
        assertEquals(tasks.get(2).getTitle(), "Task D");
        assertEquals(tasks.get(3).getTitle(), "Task B"); // Null due date should be last
    }

    @Test
    public void testSummarize() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(summary, "1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||false|home");
    }
}