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
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        int taskId2 = api.create("Clean house", 2, null, "chores");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Buy groceries")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Clean house")));
    }

    @Test
    public void testEditTask() {
        // Create task
        int taskId = api.create("Write report", 5, "2024-01-15", "work");

        // Edit task
        api.edit(taskId, "Write detailed report", 4, "2024-01-16", "project");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task was updated
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId &&
                task.title.equals("Write detailed report") &&
                task.priority == 4 &&
                task.dueIso.equals("2024-01-16") &&
                task.tagsCsv.equals("project")));
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int taskId = api.create("Prepare presentation", 2, "2023-11-15", "meeting");

        // Delete task
        api.delete(taskId);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task was deleted
        assertTrue(tasks.stream().noneMatch(task -> task.id == taskId));
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int taskId = api.create("Review code", 1, "2023-10-30", "code review");

        // Set task as completed
        api.setCompleted(taskId, true);

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert task is completed
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId && task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // Mark some tasks as completed
        api.setCompleted(2, true);
        api.setCompleted(3, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assert completed tasks
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().anyMatch(task -> task.id == 2 && task.completed));
        assertTrue(completedTasks.stream().anyMatch(task -> task.id == 3 && task.completed));
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // List tasks with tag "shopping"
        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);

        // Assert tasks with tag "shopping"
        assertEquals(1, shoppingTasks.size());
        assertTrue(shoppingTasks.stream().anyMatch(task -> task.id == 1 && task.tagsCsv.contains("shopping")));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);

        // Assert tasks within priority range
        assertEquals(2, priorityTasks.size());
        assertTrue(priorityTasks.stream().anyMatch(task -> task.id == 1 && task.priority == 3));
        assertTrue(priorityTasks.stream().anyMatch(task -> task.id == 2 && task.priority == 2));
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // List tasks due between 2023-12-30 and 2024-01-16
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-16", "2023-12-30", null);

        // Assert tasks within due bounds
        assertEquals(2, dueTasks.size());
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == 1 && task.dueIso.equals("2023-12-31")));
        assertTrue(dueTasks.stream().anyMatch(task -> task.id == 3 && task.dueIso.equals("2024-01-15")));
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks in default sort order
        assertEquals(3, tasks.size());
        assertEquals(2, tasks.get(0).id); // Clean house, due null (first due null, lowest priority)
        assertEquals(1, tasks.get(1).id); // Buy groceries, due 2023-12-31 (earliest due date)
        assertEquals(3, tasks.get(2).id); // Write report, due 2024-01-15 (latest due date)
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2024-01-15", "work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert summary
        String expectedSummary = "2|Clean house|false|2||chores\n" +
                                 "1|Buy groceries|false|3|2023-12-31|shopping,urgent\n" +
                                 "3|Write report|false|5|2024-01-15|work";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-31", "shopping"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 0, "2023-12-31", "shopping"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 6, "2023-12-31", "shopping"));

        // Validate date
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 3, "2023-13-32", "shopping"));

        // Validate tag
        api.create("Buy groceries", 3, "2023-12-31", " ", "urgent"); // Empty tag should be ignored

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task ->
                task.title.equals("Buy groceries") &&
                task.tagsCsv.equals("urgent"))); // Empty tag is ignored
    }
}