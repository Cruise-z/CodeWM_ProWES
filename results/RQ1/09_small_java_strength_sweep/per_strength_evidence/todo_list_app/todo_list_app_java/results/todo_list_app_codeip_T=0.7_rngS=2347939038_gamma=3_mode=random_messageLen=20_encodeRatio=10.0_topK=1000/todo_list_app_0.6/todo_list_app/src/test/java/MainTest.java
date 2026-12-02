import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId1);

        int taskId2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId2);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Tag1");

        api.edit(taskId, "Updated Title", 4, "2024-03-15", "Tag2");
        Main.TaskView updatedTask = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Title", updatedTask.title);
        assertEquals(4, updatedTask.priority);
        assertEquals("2024-03-15", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2024-01-10");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2024-01-10");

        api.setCompleted(taskId, true);
        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);

        assertTrue(completedTask.completed);

        api.setCompleted(taskId, false);
        Main.TaskView incompleteTask = api.list(false, null, null, null, null, null, null).get(0);

        assertFalse(incompleteTask.completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-12", "Work", "Personal");
        api.setCompleted(2, true);

        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "work", null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-10", "Personal");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, sortedTasks.size());

        assertEquals("Task C", sortedTasks.get(0).title); // Priority 2, same date, lower id
        assertEquals("Task A", sortedTasks.get(1).title); // Priority 3, same date, higher id
        assertEquals("Task B", sortedTasks.get(2).title); // No due date, lower priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5||true|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Valid Title", 3, "2024-01-10");
        });
        assertEquals("Task not found", exception.getMessage());
    }
}