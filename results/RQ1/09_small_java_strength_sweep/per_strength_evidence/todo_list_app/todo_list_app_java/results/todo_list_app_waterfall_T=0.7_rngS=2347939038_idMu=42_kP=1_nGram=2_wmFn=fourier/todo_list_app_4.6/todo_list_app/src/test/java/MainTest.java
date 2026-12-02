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
        assertEquals(2, tasks.size());

        // Verify task details
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId1 &&
                task.title.equals("Buy groceries") &&
                task.priority == 3 &&
                task.dueIso.equals("2023-12-31") &&
                task.tagsCsv.equals("shopping,urgent")
        ));
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId2 &&
                task.title.equals("Clean house") &&
                task.priority == 2 &&
                task.dueIso == null &&
                task.tagsCsv.equals("chores")
        ));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Write report", 5, "2023-11-15", "work");

        // Edit task details
        api.edit(taskId, "Write and review report", 4, "2023-11-16", "work", "review");

        // List and verify edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId &&
                task.title.equals("Write and review report") &&
                task.priority == 4 &&
                task.dueIso.equals("2023-11-16") &&
                task.tagsCsv.equals("review,work")
        ));
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");

        // Delete a task
        api.delete(taskId1);

        // List and verify remaining task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().noneMatch(task -> task.id == taskId1));
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Write report", 5, "2023-11-15", "work");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // List and verify completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task ->
                task.id == taskId &&
                task.completed
        ));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // Mark some tasks as completed
        api.setCompleted(2, true);
        api.setCompleted(3, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(2, completedTasks.size());

        // List pending tasks
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // List tasks with tag "shopping"
        List<Main.TaskView> shoppingTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, shoppingTasks.size());
        assertTrue(shoppingTasks.stream().anyMatch(task ->
                task.id == 1 &&
                task.tagsCsv.contains("shopping")
        ));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // List tasks with priority between 2 and 3
        List<Main.TaskView> priorityTasks = api.list(null, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());
        assertTrue(priorityTasks.stream().anyMatch(task ->
                task.id == 1 &&
                task.priority == 3
        ));
        assertTrue(priorityTasks.stream().anyMatch(task ->
                task.id == 2 &&
                task.priority == 2
        ));
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // List tasks with due date between 2023-11-15 and 2023-12-31
        List<Main.TaskView> dueDateTasks = api.list(null, null, null, null, "2023-12-31", "2023-11-15", null);
        assertEquals(2, dueDateTasks.size());
        assertTrue(dueDateTasks.stream().anyMatch(task ->
                task.id == 1 &&
                task.dueIso.equals("2023-12-31")
        ));
        assertTrue(dueDateTasks.stream().anyMatch(task ->
                task.id == 3 &&
                task.dueIso.equals("2023-11-15")
        ));
    }

    @Test
    public void testSortingDefault() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // List and verify default sorting (due date ascending, nulls last, priority descending, id ascending)
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(3, tasks.get(0).id); // Write report (2023-11-15)
        assertEquals(1, tasks.get(1).id); // Buy groceries (2023-12-31)
        assertEquals(2, tasks.get(2).id); // Clean house (no due date)
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "urgent");
        api.create("Clean house", 2, null, "chores");
        api.create("Write report", 5, "2023-11-15", "work");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = "3|Write report|5|2023-11-15|false|work\n1|Buy groceries|3|2023-12-31|false|shopping,urgent\n2|Clean house|2|null|false|chores";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2023-12-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 3, "2023-12-31"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 0, "2023-12-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 6, "2023-12-31"));

        // Validate date
        assertThrows(IllegalArgumentException.class, () -> api.create("Buy groceries", 3, "2023-13-31"));

        // Validate tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        api.create("Buy groceries", 3, "2023-12-31", "Shopping", "Urgent", "urgent", " shopping ");
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "shopping", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("shopping,urgent", taggedTasks.get(0).tagsCsv);
    }
}