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
    public void testCreateAndRetrieveTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work", "urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("sample task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-10-01", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-11-01", "initial");
        api.edit(taskId, "Updated Title", 5, "2023-12-01", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("updated title", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("initial,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-09-01", "delete");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Complete Me", 4, "2023-08-01", "complete");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Completed Task", 5, "2023-07-01", "completed");
        api.create("Pending Task", 3, "2023-07-02", "pending");
        api.setCompleted(1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Tagged Task 1", 2, "2023-06-01", "tag1", "common");
        api.create("Tagged Task 2", 2, "2023-06-02", "tag2", "common");

        List<Main.TaskView> commonTaggedTasks = api.list(null, null, null, "common", null, null, null);
        assertEquals(2, commonTaggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2023-05-01", "low");
        api.create("Medium Priority", 3, "2023-05-02", "medium");
        api.create("High Priority", 5, "2023-05-03", "high");

        List<Main.TaskView> mediumToHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumToHighPriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Due Soon", 2, "2023-04-01", "soon");
        api.create("Task Due Later", 2, "2023-04-02", "later");

        List<Main.TaskView> tasksDueSoonOrLater = api.list(null, null, null, null, "2023-04-02", "2023-04-01", null);
        assertEquals(2, tasksDueSoonOrLater.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2023-03-01", "sort");
        api.create("Task B", 5, null, "sort");
        api.create("Task C", 2, "2023-03-02", "sort");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, "dueiso,asc,priority,desc");
        assertEquals(3, sortedTasks.size());
        assertEquals("2023-03-01", sortedTasks.get(0).dueIso);
        assertEquals("2023-03-02", sortedTasks.get(1).dueIso);
        assertNull(sortedTasks.get(2).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-02-01", "tag1", "tag2");
        api.create("Task 2", 5, null, "tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|task 1|3|2023-02-01|false|tag1,tag2\n2|task 2|5||false|tag3", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-01-01", "invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-01-01", "invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "invalid");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}