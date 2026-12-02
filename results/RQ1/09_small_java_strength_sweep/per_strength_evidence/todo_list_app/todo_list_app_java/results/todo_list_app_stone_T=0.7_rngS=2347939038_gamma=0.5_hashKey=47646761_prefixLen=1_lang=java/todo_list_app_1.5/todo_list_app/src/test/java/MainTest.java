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
        api.edit(taskId, "Task A Edited", 5, "2024-01-15", "Personal", "Important");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task A Edited", taskView.title);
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

        List<Main.TaskView> priority3To5Tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, priority3To5Tasks.size());

        List<Main.TaskView> priority1To2Tasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(0, priority1To2Tasks.size());
    }

    @Test
    public void testFilterTasksByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-01-20", "Home", "Chores");

        List<Main.TaskView> dueBefore20240115Tasks = api.list(null, null, null, null, "2024-01-15", null, null);
        assertEquals(1, dueBefore20240115Tasks.size());
        assertEquals("2024-01-10", dueBefore20240115Tasks.get(0).dueIso);

        List<Main.TaskView> dueAfter20240115Tasks = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(1, dueAfter20240115Tasks.size());
        assertEquals("2024-01-20", dueAfter20240115Tasks.get(0).dueIso);
    }

    @Test
    public void testSortTasksDefaultOrder() {
        api.create("Task A", 3, null, "Work", "Urgent");
        api.create("Task B", 5, "2024-01-10", "Home", "Chores");
        api.create("Task C", 5, "2024-01-10", "Leisure");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("chores,home", tasks.get(0).tagsCsv);

        assertEquals("2024-01-10", tasks.get(1).dueIso);
        assertEquals(5, tasks.get(1).priority);
        assertEquals("leisure", tasks.get(1).tagsCsv);

        assertNull(tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);
        assertEquals("urgent,work", tasks.get(2).tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home", "Chores");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5|null|true|chores,home", summary);
    }

    @Test
    public void testValidation() {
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
    }
}