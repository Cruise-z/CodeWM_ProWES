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
        int taskId = api.create("Task C", 3, "2024-01-10");
        api.setCompleted(taskId, true);

        Main.TaskView completedTask = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(completedTask.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task 1", 5, "2024-01-10", "Work", "Home");
        api.create("Task 2", 3, "2024-01-15", "Home");
        api.create("Task 3", 4, null, "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 3, 5, "home", "2024-01-31", "2024-01-01", null);

        assertEquals(1, filteredTasks.size());
        Main.TaskView task = filteredTasks.get(0);
        assertEquals("Task 1", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("home,work", task.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 5, "2024-01-10", "Work", "Home");
        api.create("Task 2", 3, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task 1|5|2024-01-10|false|home,work\n2|Task 2|3||false|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be null or blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format"));

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, null, 0, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception4.getMessage());
    }
}