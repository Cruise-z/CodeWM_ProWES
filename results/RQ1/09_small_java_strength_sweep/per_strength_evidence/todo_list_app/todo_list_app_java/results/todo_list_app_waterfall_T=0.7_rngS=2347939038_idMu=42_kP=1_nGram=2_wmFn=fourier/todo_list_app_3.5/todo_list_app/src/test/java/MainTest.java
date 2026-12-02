import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int taskId2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Task B")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-12-25", "Christmas");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2023-12-31", "Year End", "Important");

        // List and verify edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-12-31", updatedTask.dueIso);
        assertEquals("christmas,important", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(taskId1);

        // List and verify remaining tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Incomplete Task", 3, "2024-01-15");

        // Set task as completed
        api.setCompleted(taskId, true);

        // List and verify completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, "2023-11-11");
        api.setCompleted(api.create("Incomplete Task", 2, "2023-11-12"), true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 1, "2023-11-11", "TagA", "Common");
        api.create("Task B", 2, "2023-11-12", "TagB", "Common");
        api.create("Task C", 3, "2023-11-13", "TagA", "Unique");

        // List tasks by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "common", null, null, null);
        assertEquals(2, taggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, "2023-11-11");
        api.create("Medium Priority", 3, "2023-11-12");
        api.create("High Priority", 5, "2023-11-13");

        // List tasks by priority range
        List<Main.TaskView> mediumHighTasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, mediumHighTasks.size());

        List<Main.TaskView> lowTasks = api.list(null, 1, 1, null, null, null, null);
        assertEquals(1, lowTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Task", 1, "2023-11-11");
        api.create("Middle Task", 2, "2023-11-15");
        api.create("Late Task", 3, "2023-11-30");

        // List tasks within due bounds
        List<Main.TaskView> middleTasks = api.list(null, null, null, null, "2023-11-15", "2023-11-15", null);
        assertEquals(1, middleTasks.size());

        List<Main.TaskView> earlyLateTasks = api.list(null, null, null, null, "2023-11-30", "2023-11-11", null);
        assertEquals(3, earlyLateTasks.size());
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task A", 2, "2023-11-15", "TagA");
        api.create("Task B", 1, "2023-11-15", "TagB");
        api.create("Task C", 2, null, "TagC");
        api.create("Task D", 1, null, "TagD");

        // List and verify default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());
        assertEquals(Arrays.asList(
                "2|Task B|1|2023-11-15||TagB",
                "4|Task D|1|||TagD",
                "1|Task A|2|2023-11-15||TagA",
                "3|Task C|2|||TagC"
        ), Arrays.asList(
                String.format("%d|%s|%d|%s|%s|%s", tasks.get(0).id, tasks.get(0).title, tasks.get(0).priority, tasks.get(0).dueIso, tasks.get(0).completed ? "done" : "", tasks.get(0).tagsCsv),
                String.format("%d|%s|%d|%s|%s|%s", tasks.get(1).id, tasks.get(1).title, tasks.get(1).priority, tasks.get(1).dueIso, tasks.get(1).completed ? "done" : "", tasks.get(1).tagsCsv),
                String.format("%d|%s|%d|%s|%s|%s", tasks.get(2).id, tasks.get(2).title, tasks.get(2).priority, tasks.get(2).dueIso, tasks.get(2).completed ? "done" : "", tasks.get(2).tagsCsv),
                String.format("%d|%s|%d|%s|%s|%s", tasks.get(3).id, tasks.get(3).title, tasks.get(3).priority, tasks.get(3).dueIso, tasks.get(3).completed ? "done" : "", tasks.get(3).tagsCsv)
        ));
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 2, "2023-11-15", "TagA");
        api.create("Task B", 1, "2023-11-15", "TagB");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|2|2023-11-15||TagA\n2|Task B|1|2023-11-15||TagB", summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 1, null));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Validate date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "invalid-date"));

        // Validate tags
        api.create("Valid Title", 1, null, "Tag1", " Tag2 ");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals("tag1,tag2", tasks.get(0).tagsCsv);
    }
}