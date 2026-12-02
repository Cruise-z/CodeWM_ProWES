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
        assertFalse(taskView.isCompleted());
        assertEquals("urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2023-10-02", "shopping");
        api.edit(taskId, "Updated Title", 5, "2023-10-03", "groceries", "shopping");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.getId());
        assertEquals("Updated Title", taskView.getTitle());
        assertEquals(5, taskView.getPriority());
        assertEquals("2023-10-03", taskView.getDueIso());
        assertFalse(taskView.isCompleted());
        assertEquals("groceries,shopping", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2023-10-04", "cleanup");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 4, "2023-10-05", "homework");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Incomplete Task", 2, "2023-10-06", "chores");
        int taskId = api.create("Complete Task", 5, "2023-10-07", "projects");
        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Complete Task", completedTasks.get(0).getTitle());

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Incomplete Task", incompleteTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByTag() {
        api.create("Task with Work Tag", 3, "2023-10-08", "work");
        api.create("Task with Home Tag", 1, "2023-10-09", "home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task with Work Tag", workTasks.get(0).getTitle());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task with Home Tag", homeTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Low Priority Task", 1, "2023-10-10", "low");
        api.create("High Priority Task", 5, "2023-10-11", "high");

        List<Main.TaskView> mediumToHighPriorityTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(1, mediumToHighPriorityTasks.size());
        assertEquals("High Priority Task", mediumToHighPriorityTasks.get(0).getTitle());

        List<Main.TaskView> lowToMediumPriorityTasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(1, lowToMediumPriorityTasks.size());
        assertEquals("Low Priority Task", lowToMediumPriorityTasks.get(0).getTitle());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task Due Today", 3, "2023-10-12", "today");
        api.create("Task Due Tomorrow", 2, "2023-10-13", "tomorrow");

        List<Main.TaskView> tasksDueTodayOrEarlier = api.list(null, null, null, null, "2023-10-12", null, null);
        assertEquals(1, tasksDueTodayOrEarlier.size());
        assertEquals("Task Due Today", tasksDueTodayOrEarlier.get(0).getTitle());

        List<Main.TaskView> tasksDueTomorrowOrLater = api.list(null, null, null, null, null, "2023-10-13", null);
        assertEquals(1, tasksDueTomorrowOrLater.size());
        assertEquals("Task Due Tomorrow", tasksDueTomorrowOrLater.get(0).getTitle());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2023-10-15", "a");
        api.create("Task C", 5, null, "c");
        api.create("Task B", 5, "2023-10-14", "b");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).getTitle()); // Null dueDate comes first
        assertEquals("Task A", tasks.get(1).getTitle()); // Same priority, earlier dueDate
        assertEquals("Task B", tasks.get(2).getTitle()); // Same priority, later dueDate
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task X", 2, "2023-10-16", "x");
        api.create("Task Y", 5, null, "y");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task X|2|2023-10-16|false|x\n3|Task Y|5||false|y", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-10-17", "invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2023-10-18", "invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date", "invalid");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd", exception.getMessage());

        api.create("Valid Title", 3, "2023-10-19", "valid");
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Nonexistent Task", 3, "2023-10-20", "invalid");
        });
        assertEquals("Task not found with id: 999", exception.getMessage());
    }
}