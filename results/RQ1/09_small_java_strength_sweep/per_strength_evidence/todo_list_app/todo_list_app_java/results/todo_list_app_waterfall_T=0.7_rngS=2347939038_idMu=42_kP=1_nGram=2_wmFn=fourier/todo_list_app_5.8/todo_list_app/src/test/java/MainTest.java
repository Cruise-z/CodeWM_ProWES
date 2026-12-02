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
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert tasks
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id1 && task.title.equals("Task A") && task.priority == 3));
        assertTrue(tasks.stream().anyMatch(task -> task.id == id2 && task.title.equals("Task B") && task.priority == 5));
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1", "Tag2");

        // Edit the task
        api.edit(id, "Updated Title", 5, "2024-01-01", "Tag3", "Tag4");

        // List the task to check if it's updated
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert updated task
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id &&
                task.title.equals("Updated Title") &&
                task.priority == 5 &&
                task.dueIso.equals("2024-01-01") &&
                task.tagsCsv.equals("tag1,tag2,tag3,tag4")));
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = api.create("Task To Delete", 1, null, "Cleanup");

        // Delete the task
        api.delete(id);

        // List all tasks and assert it's deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Incomplete Task", 4, "2023-11-30", "Pending");

        // Set the task as completed
        api.setCompleted(id, true);

        // List the task to check if it's completed
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert completed task
        assertEquals(1, tasks.size());
        assertTrue(tasks.stream().anyMatch(task -> task.id == id && task.completed));
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, null, "Done");
        api.create("Incomplete Task", 2, null, "Pending");

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);

        // Assert filtered tasks
        assertEquals(1, completedTasks.size());
        assertEquals(1, incompleteTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, null, "TagA", "Common");
        api.create("Task B", 2, null, "TagB", "Common");
        api.create("Task C", 1, null, "Unique");

        // List tasks with common tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "common", null, null, null);

        // Assert filtered tasks
        assertEquals(2, taggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority Task", 1, null, "Low");
        api.create("Medium Priority Task", 3, null, "Medium");
        api.create("High Priority Task", 5, null, "High");

        // List tasks with priority range 2-4
        List<Main.TaskView> priorityRangeTasks = api.list(null, 2, 4, null, null, null, null);

        // Assert filtered tasks
        assertEquals(1, priorityRangeTasks.size());
        assertTrue(priorityRangeTasks.stream().anyMatch(task -> task.priority == 3));
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Early Due Date", 2, "2023-10-01", "First");
        api.create("Middle Due Date", 3, "2023-11-15", "Second");
        api.create("Late Due Date", 1, "2023-12-31", "Third");

        // List tasks between 2023-11-01 and 2023-11-30
        List<Main.TaskView> dueBoundTasks = api.list(null, null, null, null, "2023-11-30", "2023-11-01", null);

        // Assert filtered tasks
        assertEquals(1, dueBoundTasks.size());
        assertTrue(dueBoundTasks.stream().anyMatch(task -> task.title.equals("Middle Due Date")));
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Task A", 2, null, "TagA");
        api.create("Task B", 1, "2023-11-30", "TagB");
        api.create("Task C", 2, "2023-11-15", "TagC");
        api.create("Task D", 2, "2023-11-15", "TagD");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assert order: Task D, Task C, Task A, Task B (due date nulls last, priority descending, id ascending)
        assertEquals(4, tasks.size());
        assertEquals(Arrays.asList("Task D", "Task C", "Task A", "Task B"), tasks.stream().map(task -> task.title).collect(Collectors.toList()));
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 2, null, "TagA");
        api.create("Task B", 1, "2023-11-30", "TagB");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assert summary
        assertEquals("1|Task A|2||false|taga\n2|Task B|1|2023-11-30|false|tagb", summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate empty title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null, "Tag"));

        // Validate invalid priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null, "Tag"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null, "Tag"));

        // Validate invalid date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "2023-13-32", "Tag"));

        // Validate non-existent task edit
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Non-existent Task", 1, null, "Tag"));

        // Validate non-existent task deletion
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));

        // Validate non-existent task completion toggle
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
    }
}