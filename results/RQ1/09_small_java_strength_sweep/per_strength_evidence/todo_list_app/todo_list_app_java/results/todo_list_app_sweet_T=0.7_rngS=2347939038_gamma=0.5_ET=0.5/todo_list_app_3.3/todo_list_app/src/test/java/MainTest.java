import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private Main.API api;

    @BeforeEach
    void setUp() {
        Main.main(new String[]{}); // Bootstrap the main entry point
        api = Main.API.class.getDeclaredConstructor().newInstance(); // Initialize API
        api.reset(); // Reset the repository and ID generator
    }

    @Test
    void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Verify task details
        assertEquals(2, tasks.size());
        assertEquals(id1, tasks.get(0).getId());
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals(3, tasks.get(0).getPriority());
        assertEquals("2024-01-10", tasks.get(0).getDueIso());
        assertFalse(tasks.get(0).isCompleted());
        assertEquals("home,urgent,work", tasks.get(0).getTagsCsv()); // Note: Tags are sorted

        assertEquals(id2, tasks.get(1).getId());
        assertEquals("Task B", tasks.get(1).getTitle());
        assertEquals(5, tasks.get(1).getPriority());
        assertNull(tasks.get(1).getDueIso());
        assertFalse(tasks.get(1).isCompleted());
        assertEquals("home", tasks.get(1).getTagsCsv());
    }

    @Test
    void testEditTask() {
        // Create a task
        int id = api.create("Initial Title", 2, "2024-02-01", "Initial Tag");

        // Edit the task
        api.edit(id, "Updated Title", 4, "2024-02-15", "Updated Tag");

        // List tasks to verify changes
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.getId());
        assertEquals("Updated Title", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2024-02-15", task.getDueIso());
        assertFalse(task.isCompleted());
        assertEquals("initial tag,updated tag", task.getTagsCsv());
    }

    @Test
    void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");

        // Delete a task
        api.delete(id1);

        // List tasks to verify deletion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).getId());
    }

    @Test
    void testSetCompleted() {
        // Create a task
        int id = api.create("Task A", 3, "2024-01-10", "Work");

        // Set task as completed
        api.setCompleted(id, true);

        // List tasks to verify completion
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).isCompleted());
    }

    @Test
    void testFilterByCompleted() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).getId());

        // List pending tasks
        List<Main.TaskView> pendingTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, pendingTasks.size());
        assertEquals(id1, pendingTasks.get(0).getId());
    }

    @Test
    void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Personal");
        api.create("Task B", 5, null, "Home");

        // List tasks by tag "Work"
        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());

        // List tasks by tag "Home"
        List<Main.TaskView> homeTasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, homeTasks.size());

        // List tasks by non-existent tag
        List<Main.TaskView> nonExistentTasks = api.list(null, null, null, "NonExistent", null, null, null);
        assertEquals(0, nonExistentTasks.size());
    }

    @Test
    void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-02-01", "Shopping");

        // List tasks with priority >= 3 and <= 4
        List<Main.TaskView> filteredTasks = api.list(null, 3, 4, null, null, null, null);
        assertEquals(1, filteredTasks.size());
        assertEquals("Task A", filteredTasks.get(0).getTitle());

        // List tasks with priority >= 2 and <= 2
        List<Main.TaskView> lowPriorityTasks = api.list(null, 2, 2, null, null, null, null);
        assertEquals(1, lowPriorityTasks.size());
        assertEquals("Task C", lowPriorityTasks.get(0).getTitle());

        // List tasks with priority >= 6 (no such tasks)
        List<Main.TaskView> noTasks = api.list(null, 6, 6, null, null, null, null);
        assertEquals(0, noTasks.size());
    }

    @Test
    void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-02-01", "Home");
        api.create("Task C", 2, "2024-02-15", "Shopping");

        // List tasks due before or on 2024-02-01
        List<Main.TaskView> beforeTasks = api.list(null, null, null, null, "2024-02-01", null, null);
        assertEquals(2, beforeTasks.size());

        // List tasks due after or on 2024-02-01
        List<Main.TaskView> afterTasks = api.list(null, null, null, null, null, "2024-02-01", null);
        assertEquals(2, afterTasks.size());

        // List tasks due between 2024-01-15 and 2024-02-15
        List<Main.TaskView> betweenTasks = api.list(null, null, null, null, "2024-02-15", "2024-01-15", null);
        assertEquals(3, betweenTasks.size());

        // List tasks due before 2024-01-01 (no such tasks)
        List<Main.TaskView> noTasks = api.list(null, null, null, null, "2024-01-01", null, null);
        assertEquals(0, noTasks.size());
    }

    @Test
    void testSortTasks() {
        // Create tasks
        api.create("Task C", 2, "2024-02-15", "Shopping");
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task D", 2, "2024-02-15", "Gym");

        // List tasks to verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(4, tasks.size());

        // Expected order: Task A (2024-01-10), Task D/C (2024-02-15, same date, sorted by priority/id), Task B (no due date, last)
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("2024-01-10", tasks.get(0).getDueIso());

        assertEquals("Task C", tasks.get(1).getTitle());
        assertEquals("2024-02-15", tasks.get(1).getDueIso());

        assertEquals("Task D", tasks.get(2).getTitle());
        assertEquals("2024-02-15", tasks.get(2).getDueIso());

        assertEquals("Task B", tasks.get(3).getTitle());
        assertNull(tasks.get(3).getDueIso());
    }

    @Test
    void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        // Summarize tasks
        String summary = api.summarize(tasks);

        // Expected summary format
        String expectedSummary = "1|Task A|3|2024-01-10|false|work\n" +
                               "2|Task B|5||true|home";

        // Verify summary content
        assertEquals(expectedSummary, summary);
    }

    @Test
    void testValidationRules() {
        // Validate title and priority
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-10"));

        // Validate due date format
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "Invalid Date"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "2024-02-30"));

        // Validate tag normalization
        List<Main.TaskView> taskWithNormalizedTags = api.list(null, null, null, "NORMALIZED", null, null, null);
        assertEquals(0, taskWithNormalizedTags.size());

        // Create a task with tags
        api.create("Valid Title", 3, "2024-01-10", "  Normalized  ", "  Duplicate  ", "duplicate");

        // List tasks to verify tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, "normalized", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("normalized,duplicate", tasks.get(0).getTagsCsv());
    }
}