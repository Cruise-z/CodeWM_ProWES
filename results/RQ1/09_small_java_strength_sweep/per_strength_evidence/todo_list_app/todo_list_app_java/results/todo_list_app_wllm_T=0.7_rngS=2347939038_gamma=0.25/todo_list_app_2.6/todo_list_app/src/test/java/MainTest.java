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
    }

    @Test
    void testCreateAndRetrieveTask() {
        // Create a task
        int id = api.create("Buy groceries", 3, "2024-01-15", "shopping", "essential");

        // Retrieve the task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.isEmpty());
        Main.TaskView taskView = tasks.get(0);

        // Verify task details
        assertEquals(id, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("essential,shopping", taskView.tagsCsv);
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Walk dog", 4, "2024-02-20", "pet");

        // Edit the task
        api.edit(id, "Feed dog and walk", null, "2024-02-21", "pet", "urgent");

        // Retrieve the edited task
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);

        // Verify updated task details
        assertEquals(id, taskView.id);
        assertEquals("Feed dog and walk", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-21", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("pet,urgent", taskView.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        // Create a task
        int id = api.create("Attend meeting", 2, "2024-03-15", "work");

        // Delete the task
        api.delete(id);

        // Verify task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Clean room", 1, null, "home");

        // Mark the task as completed
        api.setCompleted(id, true);

        // Verify task is completed
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int idB = api.create("Task B", 5, null, "home");
        api.setCompleted(idB, true);

        // Filter completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Verify only completed tasks are returned
        assertEquals(1, completedTasks.size());
        assertEquals(idB, completedTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");

        // Filter tasks by tag "work"
        List<Main.TaskView> filteredTasks = api.list(null, null, null, "work", null, null, null);

        // Verify only tasks with tag "work" are returned
        assertEquals(1, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).title);
    }

    @Test
    void testSortByDueDateAndPriority() {
        // Create tasks
        api.create("Task A", 3, "2024-01-15", "shopping");
        api.create("Task B", 5, "2024-01-10", "pet");
        api.create("Task C", 4, "2024-01-15", "work");
        api.create("Task D", 2, null, "home");

        // List tasks with default sorting
        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);

        // Verify sort order: dueDate (asc, nulls last), then priority (desc), then id (asc)
        assertEquals("Task B", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task C", sortedTasks.get(2).title);
        assertEquals("Task D", sortedTasks.get(3).title);
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-15", "shopping", "Urgent");
        api.create("Task B", 5, null, "home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Verify summary format
        String expectedSummary = "1|Task A|3|2024-01-15|false|shopping,urgent\n2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        // Attempt to create a task with invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 6, "2024-01-15"));
        assertEquals("Invalid priority", exception.getMessage());

        // Attempt to create a task with invalid date format
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Invalid Task", 3, "invalid-date"));
        assertEquals("Invalid date format", exception.getMessage());

        // Attempt to create a task with blank title
        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-15"));
        assertEquals("Invalid title", exception.getMessage());

        // Attempt to create a task with empty tags
        api.create("Valid Task", 4, "2024-02-01", "   ", "");
        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("", taskView.tagsCsv);
    }
}