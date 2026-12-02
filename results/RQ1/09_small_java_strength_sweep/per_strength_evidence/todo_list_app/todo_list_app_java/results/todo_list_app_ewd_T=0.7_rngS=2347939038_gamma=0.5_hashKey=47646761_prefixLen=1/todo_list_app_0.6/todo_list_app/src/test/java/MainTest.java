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
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(taskId, "Updated Task A", 5, "2024-01-15", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("important,personal", taskView.tagsCsv);
        assertFalse(taskView.completed);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetTaskCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterTasksByCompleted() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(taskId1, incompleteTasks.get(0).id);

        List<Main.TaskView> completeTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completeTasks.size());
        assertEquals(taskId2, completeTasks.get(0).id);
    }

    @Test
    public void testFilterTasksByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("work", workTasks.get(0).tagsCsv);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("chores,home", homeTasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterTasksByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 2, "2024-01-15", "Personal");

        List<Main.TaskView> priority3to5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3to5Tasks.size());

        List<Main.TaskView> priority1to2Tasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, priority1to2Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-15", "Home", "Chores");
        api.create("Task C", 2, "2024-01-20", "Personal");

        List<Main.TaskView> tasksBetween12and18 = api.list(null, null, null, null, "2024-01-18", "2024-01-12", null);
        assertEquals(2, tasksBetween12and18.size());

        List<Main.TaskView> tasksAfter15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, tasksAfter15.size());

        List<Main.TaskView> tasksBefore15 = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(2, tasksBefore15.size());
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 2, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Null dueDate comes first
        assertEquals("Task A", tasks.get(1).title); // Lower priority
        assertEquals("Task C", tasks.get(2).title); // Higher priority
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");
        api.create("Task C", 2, "2024-01-15", "Personal");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("2|Task B|5||false|chores,home\n1|Task A|3|2024-01-10|false|urgent,work\n3|Task C|2|2024-01-15|false|personal", summary);
    }

    @Test
    public void testValidationFailureScenarios() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());

        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(taskId, "Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}