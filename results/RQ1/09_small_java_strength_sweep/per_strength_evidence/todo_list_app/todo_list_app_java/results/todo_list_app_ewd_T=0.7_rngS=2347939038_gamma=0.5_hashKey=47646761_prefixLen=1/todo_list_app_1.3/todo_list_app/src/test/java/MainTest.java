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
        assertEquals("Sample Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-10-01", taskView.dueIso);
        assertEquals("pending", taskView.completed ? "done" : "pending");
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-10-01", "initial");
        api.edit(taskId, "Updated Title", 5, "2023-10-15", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Title", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-10-15", taskView.dueIso);
        assertEquals("updated,initial", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-10-01", "cleanup");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 4, "2023-10-01", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Complete Me", taskView.title);
        assertEquals("done", taskView.completed ? "done" : "pending");
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2023-10-01", "work");
        api.create("Task B", 5, "2023-10-02", "home");
        api.setCompleted(2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task A", pendingTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task B", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2023-10-01", "work", "urgent");
        api.create("Task B", 5, "2023-10-02", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task A", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task B", homeTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 1, "2023-10-01", "low");
        api.create("Task B", 3, "2023-10-02", "medium");
        api.create("Task C", 5, "2023-10-03", "high");

        List<Main.TaskView> mediumToHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumToHighTasks.size());
        assertEquals("Task B", mediumToHighTasks.get(0).title);
        assertEquals("Task C", mediumToHighTasks.get(1).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2023-10-01", "work");
        api.create("Task B", 5, "2023-10-02", "home");
        api.create("Task C", 2, "2023-10-03", "shopping");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-10-02", "2023-10-03", null);
        assertEquals(2, tasksBetweenDates.size());
        assertEquals("Task B", tasksBetweenDates.get(0).title);
        assertEquals("Task C", tasksBetweenDates.get(1).title);
    }

    @Test
    public void testSortByDefaultComparator() {
        api.create("Task A", 3, "2023-10-01", "work");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 5, "2023-10-01", "shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Highest priority, same due date
        assertEquals("Task A", tasks.get(1).title); // Lower priority, same due date
        assertEquals("Task B", tasks.get(2).title); // Null due date, lowest priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2023-10-01", "work");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2023-10-01|pending|work\n2|Task B|5||done|home", summary);
    }
}