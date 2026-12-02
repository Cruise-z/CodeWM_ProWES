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
        int taskId = api.create("Initial Title", 2, "2023-09-15", "personal");

        api.edit(taskId, "Updated Title", 5, "2023-10-15", "updated", "important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("updated title", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-10-15", taskView.dueIso);
        assertEquals("important,updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-09-20", "cleanup");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 4, "2023-09-25", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Incomplete Task", 3, "2023-10-01", "work");
        int completedTaskId = api.create("Complete Task", 2, "2023-09-20", "personal");
        api.setCompleted(completedTaskId, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Work Task", 3, "2023-10-01", "work");
        api.create("Personal Task", 2, "2023-09-20", "personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work task", workTasks.get(0).title);

        List<Main.TaskView> personalTasks = api.list(null, null, null, "personal", null, null, null);
        assertEquals(1, personalTasks.size());
        assertEquals("personal task", personalTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority Task", 1, "2023-10-01", "low");
        api.create("High Priority Task", 5, "2023-09-20", "high");

        List<Main.TaskView> mediumToHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, mediumToHighPriorityTasks.size());
        assertEquals("high priority task", mediumToHighPriorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Due Soon", 3, "2023-10-01", "due");
        api.create("Task Already Due", 2, "2023-09-20", "late");

        List<Main.TaskView> tasksDueBetween = api.list(null, null, null, null, "2023-10-01", "2023-09-20", null);
        assertEquals(2, tasksDueBetween.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 3, "2023-10-01", "c");
        api.create("Task A", 5, "2023-09-20", "a");
        api.create("Task B", 5, "2023-09-20", "b");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("task A", tasks.get(0).title);
        assertEquals("task B", tasks.get(1).title);
        assertEquals("task C", tasks.get(2).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task One", 3, "2023-10-01", "work");
        api.create("Task Two", 2, "2023-09-20", "personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|task one|3|2023-10-01|false|work\n2|task two|2|2023-09-20|false|personal", summary);
    }

    @Test
    public void testValidationFailure() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-10-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-10-01", "work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date", "work"));
    }
}