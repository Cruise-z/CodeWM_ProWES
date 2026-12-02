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
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(2, tasks.size());

        Main.TaskView task1 = tasks.stream().filter(task -> task.id == id1).findFirst().orElseThrow();
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(task -> task.id == id2).findFirst().orElseThrow();
        assertEquals("Task B", task2.title);
        assertEquals(5, task2.priority);
        assertNull(task2.dueIso);
        assertEquals("home", task2.tagsCsv);
    }

    @Test
    public void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2023-12-31", "Tag1");

        // Edit the task
        api.edit(id, "Updated Title", 1, "2024-01-01", "Tag2");

        // List the task to check updates
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.title);
        assertEquals(1, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int id = api.create("TaskToDelete", 4, null, "Cleanup");

        // Delete the task
        api.delete(id);

        // List all tasks and check if the task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Incomplete Task", 3, null, "Pending");

        // Mark the task as completed
        api.setCompleted(id, true);

        // List the task to check completion status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);

        // Mark the task as incomplete again
        api.setCompleted(id, false);
        tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        task = tasks.get(0);
        assertFalse(task.completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 2, null, "Done");
        api.create("Incomplete Task", 1, null, "Pending");

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);

        // Assertions
        assertEquals(1, completedTasks.size());
        assertEquals("Completed Task", completedTasks.get(0).title);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task 1", 3, null, "TagA");
        api.create("Task 2", 2, null, "TagB", "TagA");
        api.create("Task 3", 1, null, "TagC");

        // List tasks with TagA
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "TagA", null, null, null);

        // Assertions
        assertEquals(2, taggedTasks.size());
        assertTrue(taggedTasks.stream().anyMatch(task -> task.title.equals("Task 1")));
        assertTrue(taggedTasks.stream().anyMatch(task -> task.title.equals("Task 2")));
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("High Priority", 5, null, "Important");
        api.create("Medium Priority", 3, null, "Normal");
        api.create("Low Priority", 1, null, "Less Important");

        // List tasks with priority between 2 and 4
        List<Main.TaskView> filteredTasks = api.list(null, 2, 4, null, null, null, null);

        // Assertions
        assertEquals(1, filteredTasks.size());
        assertEquals("Medium Priority", filteredTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task 1", 3, "2023-12-30", "YearEnd");
        api.create("Task 2", 2, "2024-01-01", "NewYear");
        api.create("Task 3", 1, "2024-01-15", "MidJanuary");

        // List tasks due between 2023-12-30 and 2024-01-10
        List<Main.TaskView> filteredTasks = api.list(null, null, null, null, "2024-01-10", "2023-12-30", null);

        // Assertions
        assertEquals(2, filteredTasks.size());
        assertTrue(filteredTasks.stream().anyMatch(task -> task.title.equals("Task 1")));
        assertTrue(filteredTasks.stream().anyMatch(task -> task.title.equals("Task 2")));
    }

    @Test
    public void testDefaultSortOrder() {
        // Create tasks
        api.create("Task 1", 3, null, "Tag");
        api.create("Task 2", 2, "2024-01-15", "Tag");
        api.create("Task 3", 1, "2023-12-30", "Tag");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Assertions
        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).title); // due 2023-12-30
        assertEquals("Task 2", tasks.get(1).title); // due 2024-01-15
        assertEquals("Task 1", tasks.get(2).title); // due null (last)
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List all tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Assertions
        assertEquals("1|Task A|3|2024-01-10||urgent,work\n2|Task B|5|||home", summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, null, "Tag");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 0, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Validate due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage().substring(0, 43)); // Substring to ignore stack trace info in exception message

        // Validate tags
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task", 3, null, "Tag", "");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage()); // This is a bit tricky, but since "" is treated as invalid title during normalization, it throws the same error

        // Validate edit with invalid title
        int id = api.create("Initial Title", 2, null, "Tag");
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "", 2, null, "Tag");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Validate edit with invalid priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Valid Title", 6, null, "Tag");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Validate edit with invalid due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Valid Title", 2, "invalid-date", "Tag");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage().substring(0, 43)); // Substring to ignore stack trace info in exception message

        // Validate edit with invalid tags
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.edit(id, "Valid Title", 2, null, "");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage()); // This is a bit tricky, but since "" is treated as invalid title during normalization, it throws the same error
    }
}