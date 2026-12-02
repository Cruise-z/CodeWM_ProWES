import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task A", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);

        api.edit(taskId, "Updated Task A", 5, "2024-02-10", "Personal", "Important");
        tasks = api.list(null, null, null, null, null, null, null);
        taskView = tasks.get(0);

        assertEquals("Updated Task A", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("important,personal", taskView.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task B", 5, null, "Home");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        api.delete(taskId);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int taskId = api.create("Task C", 4, "2024-03-15", "Meeting");
        assertEquals(1, taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertFalse(tasks.get(0).completed);

        api.setCompleted(taskId, true);
        tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.get(0).completed);
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        api.setCompleted(taskId2, true);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals("Task 1", pendingTasks.get(0).title);

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task 2", completedTasks.get(0).title);

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, allTasks.size());
    }

    @Test
    void testFilterByTag() {
        int taskId1 = api.create("Task 1", 3, "2024-01-10", "Work");
        int taskId2 = api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals("Task 1", workTasks.get(0).title);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals("Task 2", homeTasks.get(0).title);

        List<Main.TaskView> noTagTasks = api.list(null, null, null, "random", null, null, null);
        assertTrue(noTagTasks.isEmpty());
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");
        api.create("Task 3", 2, "2024-02-20", "Personal");

        List<Main.TaskView> highPriorityTasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(2, highPriorityTasks.size());

        List<Main.TaskView> mediumPriorityTasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, mediumPriorityTasks.size());

        List<Main.TaskView> lowPriorityTasks = api.list(null, 1, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, "2024-02-20", "Home");
        api.create("Task 3", 2, "2024-03-30", "Personal");

        List<Main.TaskView> tasksBeforeFeb15 = api.list(null, null, null, null, "2024-02-15", null, null);
        assertEquals(1, tasksBeforeFeb15.size());
        assertEquals("Task 1", tasksBeforeFeb15.get(0).title);

        List<Main.TaskView> tasksAfterJan15 = api.list(null, null, null, null, null, "2024-01-15", null);
        assertEquals(2, tasksAfterJan15.size());

        List<Main.TaskView> tasksBetweenJan15AndFeb15 = api.list(null, null, null, null, "2024-02-15", "2024-01-15", null);
        assertEquals(2, tasksBetweenJan15AndFeb15.size());

        List<Main.TaskView> noTasksOutsideBounds = api.list(null, null, null, null, "2024-01-01", "2024-01-09", null);
        assertTrue(noTasksOutsideBounds.isEmpty());

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    void testSortByDefaultComparator() {
        api.create("Task 1", 3, "2024-02-20", "Work");
        api.create("Task 2", 5, "2024-01-10", "Home");
        api.create("Task 3", 5, "2024-01-10", "Personal"); // Same due date and priority as Task 2

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals("Task 2", tasks.get(0).title);
        assertEquals("Task 3", tasks.get(1).title);
        assertEquals("Task 1", tasks.get(2).title);
    }

    @Test
    void testSummarize() {
        api.create("Task 1", 3, "2024-01-10", "Work");
        api.create("Task 2", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task 1|3|2024-01-10|false|work\n" +
                                 "2|Task 2|5||false|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 3", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task 4", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(999, "Task 5", 3, "2024-01-10", "Work");
        });
        assertEquals("Task not found", exception.getMessage());
    }
}