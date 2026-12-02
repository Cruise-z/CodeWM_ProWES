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
        int taskId = api.create("Buy groceries", 3, "2023-12-01", "shopping", "errand");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Buy groceries", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("errand,shopping", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-12-02", "initialTag");
        api.edit(taskId, "Updated Title", 4, "2023-12-03", "updatedTag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-03", taskView.dueIso);
        assertEquals("updatedtag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to delete", 1, "2023-12-04", "deleteTag");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Complete this task", 5, "2023-12-05", "completeTag");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Completed Task", 3, "2023-12-06", "completed");
        api.create("Pending Task", 2, "2023-12-07", "pending");
        api.setCompleted(1, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task with TagA", 1, "2023-12-08", "tagA");
        api.create("Task with TagB", 2, "2023-12-09", "tagB");

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "taga", null, null, null);
        assertEquals(1, tasksWithTagA.size());

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(1, tasksWithTagB.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("High Priority", 5, "2023-12-10", "high");
        api.create("Medium Priority", 3, "2023-12-11", "medium");
        api.create("Low Priority", 1, "2023-12-12", "low");

        List<Main.TaskView> highToMedium = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, highToMedium.size());

        List<Main.TaskView> lowOnly = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowOnly.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Due Today", 3, "2023-12-13", "today");
        api.create("Task Due Tomorrow", 2, "2023-12-14", "tomorrow");
        api.create("Task Due Yesterday", 1, "2023-12-12", "yesterday");

        List<Main.TaskView> dueTodayOrLater = api.list(null, null, null, null, "2023-12-13", null, null);
        assertEquals(2, dueTodayOrLater.size());

        List<Main.TaskView> dueYesterdayOrEarlier = api.list(null, null, null, null, null, "2023-12-13", null);
        assertEquals(2, dueYesterdayOrEarlier.size());
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task C", 3, "2023-12-15", "c");
        api.create("Task A", 5, "2023-12-15", "a");
        api.create("Task B", 5, "2023-12-14", "b");
        api.create("Task D", 5, null, "d");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // due date ascending, priority descending, id ascending
        assertEquals("Task A", tasks.get(1).title);
        assertEquals("Task C", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title); // null due date last
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task 1", 3, "2023-12-16", "tag1");
        api.create("Task 2", 2, "2023-12-17", "tag2");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2023-12-16|false|tag1\n2|Task 2|2|2023-12-17|true|tag2", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-18", "invalid");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 0, "2023-12-19", "invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-20", "invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "invalid");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(1, "", 3, "2023-12-21", "invalid");
        });
        assertEquals("Title cannot be blank", exception.getMessage());
    }
}