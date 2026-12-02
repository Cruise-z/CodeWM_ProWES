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
        assertEquals("Completed Task", completedTasks.get(0).title);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Pending Task", pendingTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task with TagA", 1, "2023-12-08", "TagA");
        api.create("Task with TagB", 2, "2023-12-09", "TagB");

        List<Main.TaskView> tasksWithTagA = api.list(null, null, null, "taga", null, null, null);
        assertEquals(1, tasksWithTagA.size());
        assertEquals("Task with TagA", tasksWithTagA.get(0).title);

        List<Main.TaskView> tasksWithTagB = api.list(null, null, null, "tagb", null, null, null);
        assertEquals(1, tasksWithTagB.size());
        assertEquals("Task with TagB", tasksWithTagB.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority", 1, "2023-12-10");
        api.create("Medium Priority", 3, "2023-12-11");
        api.create("High Priority", 5, "2023-12-12");

        List<Main.TaskView> mediumToHighPriority = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumToHighPriority.size());

        List<Main.TaskView> lowPriorityOnly = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowPriorityOnly.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Due Soon", 2, "2023-12-13");
        api.create("Task Due Later", 4, "2023-12-15");

        List<Main.TaskView> tasksDueByDecember14 = api.list(null, null, null, null, "2023-12-14", null, null);
        assertEquals(1, tasksDueByDecember14.size());
        assertEquals("Task Due Soon", tasksDueByDecember14.get(0).title);

        List<Main.TaskView> tasksDueAfterDecember12 = api.list(null, null, null, null, null, "2023-12-12", null);
        assertEquals(2, tasksDueAfterDecember12.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task C", 3, "2023-12-16", "c");
        api.create("Task A", 5, "2023-12-14", "a");
        api.create("Task B", 5, "2023-12-14", "b");
        api.create("Task D", 2, null, "d");

        List<Main.TaskView> sortedTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, sortedTasks.size());
        assertEquals("Task D", sortedTasks.get(0).title); // Null dueDate comes first
        assertEquals("Task A", sortedTasks.get(1).title); // Same dueDate, higher priority
        assertEquals("Task B", sortedTasks.get(2).title); // Same dueDate, same priority, lower id
        assertEquals("Task C", sortedTasks.get(3).title); // Latest dueDate
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Summary Task 1", 3, "2023-12-17", "summary");
        api.create("Summary Task 2", 2, "2023-12-18", "summary");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Summary Task 1|3|2023-12-17|false|summary\n2|Summary Task 2|2|2023-12-18|false|summary", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-19");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-12-20");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 3, "2023-12-21");
        });
        assertEquals("Task with ID 999 not found", exception.getMessage());
    }
}