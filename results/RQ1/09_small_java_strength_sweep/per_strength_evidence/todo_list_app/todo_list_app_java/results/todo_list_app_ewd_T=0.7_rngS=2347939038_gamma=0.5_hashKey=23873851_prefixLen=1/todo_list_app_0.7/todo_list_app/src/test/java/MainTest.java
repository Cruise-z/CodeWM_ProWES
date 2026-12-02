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
    public void testCreateTask() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        assertEquals(1, taskId1);
        assertEquals(2, taskId2);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertTrue(taskB.tagsCsv.contains("home"));
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 2, "2024-02-15", "Initial Tag");
        api.edit(taskId, "Updated Title", 4, "2024-02-20", "Updated Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-20", task.dueIso);
        assertTrue(task.tagsCsv.contains("updated tag"));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 1, "2024-03-01");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task to Complete", 5, "2024-04-01");
        api.setCompleted(taskId, true);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        Main.TaskView task = completedTasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 2, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals("Task 1", incompleteTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work", "Personal");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(2, workTasks.size());

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        List<Main.TaskView> urgentTasks = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, urgentTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task 1", 1, "2024-01-10");
        api.create("Task 2", 3, "2024-02-15");
        api.create("Task 3", 5, "2024-03-01");

        List<Main.TaskView> priority1To3Tasks = api.list(null, 1, 3, null, null, null, null);
        assertEquals(2, priority1To3Tasks.size());

        List<Main.TaskView> priority4To5Tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, priority4To5Tasks.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task 1", 3, "2024-01-10");
        api.create("Task 2", 2, "2024-02-15");
        api.create("Task 3", 5, "2024-03-01");

        List<Main.TaskView> tasksBeforeFeb20 = api.list(null, null, null, null, "2024-02-20", null, null);
        assertEquals(2, tasksBeforeFeb20.size());

        List<Main.TaskView> tasksAfterJan10 = api.list(null, null, null, null, null, "2024-01-10", null);
        assertEquals(3, tasksAfterJan10.size());

        List<Main.TaskView> tasksBetweenFeb10AndMar1 = api.list(null, null, null, null, "2024-02-28", "2024-03-01", null);
        assertEquals(1, tasksBetweenFeb10AndMar1.size());
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task C", 3, "2024-02-15", "Work");
        api.create("Task A", 5, "2024-01-10", "Home");
        api.create("Task B", 3, "2024-02-15", "Personal");
        api.create("Task D", 2, null, "Urgent");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        assertEquals("Task A", tasks.get(0).title);
        assertEquals("Task C", tasks.get(1).title);
        assertEquals("Task B", tasks.get(2).title);
        assertEquals("Task D", tasks.get(3).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                                 "2|Task B|5||true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailure() {
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertEquals("Title cannot be blank", exception1.getMessage());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 6, "2024-01-10");
        });
        assertEquals("Priority must be between 1 and 5", exception2.getMessage());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "invalid-date");
        });
        assertTrue(exception3.getMessage().startsWith("Invalid date format"));

        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Valid Title", 3, "2024-01-10", "");
        });
        assertEquals("Invalid tag", exception4.getMessage());
    }
}