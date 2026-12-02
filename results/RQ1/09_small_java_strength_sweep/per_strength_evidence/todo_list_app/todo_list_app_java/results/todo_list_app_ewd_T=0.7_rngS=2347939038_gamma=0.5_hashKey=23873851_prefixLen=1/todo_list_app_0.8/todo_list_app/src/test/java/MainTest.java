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
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(taskId, "Updated Task A", 4, "2024-01-15", "Updated Tag");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("updated tag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompletedTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-11", "Home");
        api.create("Task C", 2, null, "Work");

        List<Main.TaskView> filteredTasks = api.list(false, 2, 4, "work", "2024-01-12", "2024-01-09", null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-10", "Work");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals("Task C", sortedTasks.get(0).title);
        assertEquals("Task A", sortedTasks.get(1).title);
        assertEquals("Task B", sortedTasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-10", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                 "3|Task C|2|2024-01-10|false|work\n" +
                                 "2|Task B|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertTrue(exception1.getMessage().contains("Title cannot be blank"));

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work");
        });
        assertTrue(exception2.getMessage().contains("Priority must be between 1 and 5"));

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception3.getMessage().contains("Invalid date format"));
    }
}