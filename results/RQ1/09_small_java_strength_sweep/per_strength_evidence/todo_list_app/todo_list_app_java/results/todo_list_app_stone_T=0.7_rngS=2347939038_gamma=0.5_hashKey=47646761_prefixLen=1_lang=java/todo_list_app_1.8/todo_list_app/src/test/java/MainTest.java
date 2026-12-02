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
        int taskId = api.create("Initial Title", 2, "2023-10-02", "initial");
        api.edit(taskId, "Updated Title", 4, "2023-10-03", "updated", "tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Title", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2023-10-03", taskView.getDueIso());
        assertEquals("initial,tag,updated", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-10-04", "delete");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 5, "2023-10-05", "complete");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(true, taskView.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2023-10-06", "work");
        api.create("Task 2", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1", incompleteTasks.get(0).getTitle());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task 1", 3, "2023-10-07", "work", "project");
        api.create("Task 2", 5, null, "home", "chores");
        api.create("Task 3", 2, "2023-10-08", "work", "meeting");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2023-10-09", "low");
        api.create("Task 2", 3, "2023-10-10", "medium");
        api.create("Task 3", 5, "2023-10-11", "high");

        List<Main.TaskView> mediumToHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumToHighTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2023-10-12", "work");
        api.create("Task 2", 5, "2023-10-15", "home");
        api.create("Task 3", 2, "2023-10-14", "meeting");

        List<Main.TaskView> tasksBetweenDates = api.list(null, null, null, null, "2023-10-15", "2023-10-12", null);
        assertEquals(3, tasksBetweenDates.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task 1", 5, null, "tag1");
        api.create("Task 2", 3, "2023-10-20", "tag2");
        api.create("Task 3", 3, "2023-10-20", "tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 2", tasks.get(0).getTitle());
        assertEquals("Task 3", tasks.get(1).getTitle());
        assertEquals("Task 1", tasks.get(2).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 5, null, "tag1");
        api.create("Task 2", 3, "2023-10-20", "tag2");
        api.create("Task 3", 3, "2023-10-20", "tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task 2|3|2023-10-20|not-done|tag2\n3|Task 3|3|2023-10-20|not-done|tag3\n1|Task 1|5||not-done|tag1", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-10-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-10-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-10-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "work"));
    }
}