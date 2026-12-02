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
        assertEquals(1, taskView.getId());
        assertEquals("Sample Task", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2023-10-01", taskView.getDueIso());
        assertEquals(false, taskView.isCompleted());
        assertEquals("urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-09-01", "initial");
        api.edit(taskId, "Updated Title", 4, "2023-09-15", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Title", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2023-09-15", taskView.getDueIso());
        assertEquals("initial,updated", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-08-01", "delete");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 5, null, "complete");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(true, taskView.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1", incompleteTasks.get(0).getTitle());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals("Task 2", completeTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, null, "home", "urgent");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task 1", workTasks.get(0).getTitle());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task 2", homeTasks.get(0).getTitle());

        List<Main.TaskView> urgentTasks = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, urgentTasks.size());
        assertEquals("Task 2", urgentTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 2, "2023-10-01", "urgent");

        List<Main.TaskView> lowToMediumPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, lowToMediumPriorityTasks.size());
        assertEquals("Task 3", lowToMediumPriorityTasks.get(0).getTitle());
        assertEquals("Task 1", lowToMediumPriorityTasks.get(1).getTitle());

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, highPriorityTasks.size());
        assertEquals("Task 2", highPriorityTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, "2023-10-01", "home");
        api.create("Task 3", 2, "2023-09-01", "urgent");

        List<Main.TaskView> tasksBetweenBounds = api.list(null, null, null, null, "2023-10-01", "2023-11-01", null);
        assertEquals(3, tasksBetweenBounds.size());
        assertEquals("Task 3", tasksBetweenBounds.get(0).getTitle());
        assertEquals("Task 2", tasksBetweenBounds.get(1).getTitle());
        assertEquals("Task 1", tasksBetweenBounds.get(2).getTitle());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, null, "home");
        api.create("Task 3", 5, "2023-10-01", "urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).getTitle()); // Highest priority, due date set
        assertEquals("Task 1", tasks.get(1).getTitle()); // Lower priority, due date set
        assertEquals("Task 2", tasks.get(2).getTitle()); // Null due date, lower priority

        List<Main.TaskView> customSortedTasks = api.list(null, null, null, null, null, null, "dueAsc");
        assertEquals(3, customSortedTasks.size());
        assertEquals("Task 3", customSortedTasks.get(0).getTitle()); // Due date set
        assertEquals("Task 1", customSortedTasks.get(1).getTitle()); // Due date set
        assertEquals("Task 2", customSortedTasks.get(2).getTitle()); // Null due date
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-11-01", "work");
        api.create("Task 2", 5, null, "home", "urgent");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2023-11-01|not-done|work\n2|Task 2|5||done|home,urgent", summary);
    }

    @Test
    public void testValidationFailures() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-11-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-11-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Nonexistent Task", 3, "2023-11-01", "work"));
    }
}