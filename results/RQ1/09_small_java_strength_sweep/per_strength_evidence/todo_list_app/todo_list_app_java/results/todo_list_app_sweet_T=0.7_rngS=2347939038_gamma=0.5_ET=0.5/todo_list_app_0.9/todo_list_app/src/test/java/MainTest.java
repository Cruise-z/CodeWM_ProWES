import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        api = new Main.API();
        api.reset();
    }

    @Test
    void testCreateAndListTasks() {
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals(taskId1, tasks.get(0).id);
        assertEquals("Task A", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2024-01-10", tasks.get(0).dueIso);
        assertFalse(tasks.get(0).completed);
        assertEquals("home", tasks.get(1).tagsCsv);

        assertEquals(taskId2, tasks.get(1).id);
        assertEquals("Task B", tasks.get(1).title);
        assertEquals(5, tasks.get(1).priority);
        assertNull(tasks.get(1).dueIso);
        assertFalse(tasks.get(1).completed);
    }

    @Test
    void testEditTask() {
        int taskId = api.create("Task C", 2, "2024-02-15", "Gym");

        api.edit(taskId, "Updated Task C", 4, "2024-02-16", "Fitness");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task C", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-16", task.dueIso);
        assertEquals("fitness", task.tagsCsv);
    }

    @Test
    void testDeleteTask() {
        int taskId = api.create("Task D", 1, "2024-03-20", "Shopping");

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    void testSetCompleted() {
        int taskId = api.create("Task E", 5, null, "Travel");

        api.setCompleted(taskId, true);
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    void testFilterByCompleted() {
        int taskId1 = api.create("Task F", 3, "2024-04-25", "Project");
        api.setCompleted(taskId1, true);
        int taskId2 = api.create("Task G", 4, "2024-04-26", "Meeting");

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(taskId1, completedTasks.get(0).id);

        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(taskId2, pendingTasks.get(0).id);
    }

    @Test
    void testFilterByTag() {
        int taskId1 = api.create("Task H", 2, "2024-05-30", "Work");
        int taskId2 = api.create("Task I", 4, null, "Home");

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(taskId1, workTasks.get(0).id);

        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());
        assertEquals(taskId2, homeTasks.get(0).id);
    }

    @Test
    void testFilterByPriorityRange() {
        api.create("Task J", 1, "2024-06-05", "Study");
        api.create("Task K", 3, "2024-06-06", "Exercise");
        api.create("Task L", 5, "2024-06-07", "Entertainment");

        List<Main.TaskView> priority2to4Tasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(2, priority2to4Tasks.size());
        assertTrue(priority2to4Tasks.stream().anyMatch(task -> task.id == 2)); // Assuming ids are assigned sequentially
        assertTrue(priority2to4Tasks.stream().anyMatch(task -> task.id == 3));

        List<Main.TaskView> allTasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, allTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        api.create("Task M", 2, "2024-07-10", "Grocery");
        api.create("Task N", 4, "2024-07-15", "Doctor");
        api.create("Task O", 5, "2024-07-20", "Movie");

        List<Main.TaskView> tasksBetween12and16 = api.list(null, null, null, null, "2024-07-16", "2024-07-12", null);
        assertEquals(1, tasksBetween12and16.size());
        assertEquals("Task N", tasksBetween12and16.get(0).title);

        List<Main.TaskView> tasksOn15 = api.list(null, null, null, null, "2024-07-15", "2024-07-15", null);
        assertEquals(1, tasksOn15.size());
        assertEquals("Task N", tasksOn15.get(0).title);
    }

    @Test
    void testSummarizeTasks() {
        api.create("Task P", 1, "2024-08-01", "Conference");
        api.create("Task Q", 5, "2024-08-02", "Vacation");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task P|1|2024-08-01|false|conference\n2|Task Q|5|2024-08-02|true|vacation", summary);
    }

    @Test
    void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-09-01", "Invalid");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task R", 6, "2024-09-02", "Invalid");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task S", 3, "invalid-date", "Invalid");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}