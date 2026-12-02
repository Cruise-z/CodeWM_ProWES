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
        int taskId1 = api.create("Buy groceries", 3, "2023-12-31", "Shopping", "Home");
        int taskId2 = api.create("Write report", 5, null, "Work");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId1 && task.title.equals("Buy groceries")));
        assertTrue(tasks.stream().anyMatch(task -> task.id == taskId2 && task.title.equals("Write report")));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int taskId = api.create("Initial Title", 2, "2023-11-11", "Tag1");

        // Edit the task
        api.edit(taskId, "Updated Title", 1, "2023-11-15", "Tag2");

        // List the task to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(taskId, updatedTask.id);
        assertEquals("Updated Title", updatedTask.title);
        assertEquals(1, updatedTask.priority);
        assertEquals("2023-11-15", updatedTask.dueIso);
        assertEquals("tag2", updatedTask.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = api.create("Task to delete", 4, "2023-12-30", "Cleanup");

        // Delete the task
        api.delete(taskId);

        // List all tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Complete this", 2, "2023-12-31");

        // Set the task as completed
        api.setCompleted(taskId, true);

        // List the task to verify completion status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView completedTask = tasks.get(0);
        assertEquals(true, completedTask.completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Incomplete Task", 2, "2023-12-31");
        api.create("Completed Task", 1, null);
        api.setCompleted(api.create("Another Completed Task", 5, "2023-11-11"), true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, completedTasks.size());
        assertTrue(completedTasks.stream().allMatch(task -> task.completed));

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, incompleteTasks.size());
        assertTrue(incompleteTasks.stream().noneMatch(task -> task.completed));
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2023-12-31", "Tag1", "Tag2");
        api.create("Task B", 2, null, "Tag2");
        api.create("Task C", 1, "2023-11-11", "Tag3");

        // List tasks with Tag2
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "Tag2", null, null, null);

        // Assertions
        assertEquals(2, taggedTasks.size());
        assertTrue(taggedTasks.stream().allMatch(task -> task.tagsCsv.contains("tag2")));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority Task", 1, "2023-12-31");
        api.create("Medium Priority Task", 3, null);
        api.create("High Priority Task", 5, "2023-11-11");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, filteredTasks.size());
        assertEquals(3, filteredTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Due Soon", 2, "2023-12-31");
        api.create("Due Yesterday", 1, "2023-11-11");
        api.create("No Due Date", 5, null);

        // List tasks due between 2023-11-15 and 2023-12-31
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2023-12-31", "2023-11-15", null);

        // Assertions
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().allMatch(task ->
                task.dueIso != null && 
                LocalDate.parse(task.dueIso).isBefore(LocalDate.parse("2023-12-32")) && 
                LocalDate.parse(task.dueIso).isAfter(LocalDate.parse("2023-11-14"))
        ));
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Low Priority Task", 1, null);
        api.create("High Priority Task", 5, "2023-11-11");
        api.create("Medium Priority Task", 3, "2023-12-31");
        api.create("Same Date Low Priority Task", 1, "2023-11-11");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions for default sort order: dueDate asc (nulls last), priority desc, id asc
        assertEquals(4, tasks.size());
        assertEquals("2023-11-11", tasks.get(0).dueIso);
        assertEquals(5, tasks.get(0).priority);
        assertEquals("2023-11-11", tasks.get(1).dueIso);
        assertEquals(1, tasks.get(1).priority);
        assertEquals("2023-12-31", tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);
        assertEquals(null, tasks.get(3).dueIso);
        assertEquals(1, tasks.get(3).priority);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2023-12-31", "Tag1");
        api.create("Task B", 1, null, "Tag2");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions
        assertEquals("1|Task A|3|2023-12-31|false|tag1\n2|Task B|1|null|false|tag2", summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title cannot be null or blank
        assertThrows(IllegalArgumentException.class, () -> api.create("", 2, "2023-12-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 2, "2023-12-31"));

        // Validate priority must be between 1 and 5
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2023-12-31"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2023-12-31"));

        // Validate due date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 2, "2023-13-32"));

        // Validate tag normalization (no exceptions expected)
        api.create("Normalize Tags", 2, null, "  TagA  ", "TAGb ");
    }
}