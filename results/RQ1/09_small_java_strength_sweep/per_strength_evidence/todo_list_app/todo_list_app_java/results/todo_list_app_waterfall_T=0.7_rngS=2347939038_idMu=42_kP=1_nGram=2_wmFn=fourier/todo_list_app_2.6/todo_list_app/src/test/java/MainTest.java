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

        // Assert tasks created correctly
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Task A")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Task B")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-12-31", "Tag1", "Tag2");

        // Edit the task
        api.edit(taskId, "Updated Title", 5, "2024-01-01", "Tag3");

        // List and check the edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2024-01-01", updatedTask.dueIso);
        assertEquals("tag1,tag2,tag3", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = api.create("To Delete", 1, null);

        // Delete the task
        api.delete(taskId);

        // List and check the task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Complete Me", 4, "2023-11-11");

        // Set the task as completed
        api.setCompleted(taskId, true);

        // List and check the task is completed
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, null);
        api.setCompleted(api.create("In Progress Task", 2, null), true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertTrue(completedTasks.get(0).completed);

        // List in-progress tasks
        List<Main.TaskView> inProgressTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, inProgressTasks.size());
        assertFalse(inProgressTasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 1, null, "TagA", "TagB");
        api.create("Task B", 2, null, "TagC");

        // List tasks with TagA
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "TagA", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertTrue(taggedTasks.get(0).tagsCsv.contains("taga"));

        // List tasks with TagC
        List<Main.TaskView> taggedCTasks = api.list(null, null, null, "TagC", null, null, null);
        assertEquals(1, taggedCTasks.size());
        assertTrue(taggedCTasks.get(0).tagsCsv.contains("tagc"));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, null);
        api.create("High Priority", 5, null);

        // List tasks with priority between 2 and 4
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(0, priorityTasks.size());

        // List tasks with priority 1 or 5
        List<Main.TaskView> edgePriorityTasks = api.list(null, 1, 5, null, null, null, null);
        assertEquals(2, edgePriorityTasks.size());
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Due Date", 1, "2023-12-31");
        api.create("Later Due Date", 2, "2024-01-01");

        // List tasks due before January 1, 2024
        List<Main.TaskView> earlyDueTasks = api.list(null, null, null, null, "2023-12-31", null, null);
        assertEquals(1, earlyDueTasks.size());
        assertEquals("2023-12-31", earlyDueTasks.get(0).dueIso);

        // List tasks due after December 31, 2023
        List<Main.TaskView> laterDueTasks = api.list(null, null, null, null, null, "2024-01-01", null);
        assertEquals(1, laterDueTasks.size());
        assertEquals("2024-01-01", laterDueTasks.get(0).dueIso);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 1, "2023-12-31", "TagA");
        api.create("Task B", 2, null, "TagB", "TagC");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary is correct
        String expectedSummary = String.join("\n",
                "1|Task A|1|2023-12-31|false|taga",
                "2|Task B|2||false|tagb,tagc"
        );
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate invalid title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 1, null));

        // Validate invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Validate invalid due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "invalid-date"));

        // Validate invalid edit priority
        int taskId = api.create("Valid Title", 1, null);
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(taskId, null, 6, null));
    }
}