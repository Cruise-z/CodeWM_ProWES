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

        // List and verify the task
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
        int taskId2 = api.create("Task B", 5, null, "Home");

        // Delete a task
        api.delete(taskId1);

        // List and verify remaining task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(taskId2, tasks.get(0).id);
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        // Mark task as completed
        api.setCompleted(taskId, true);

        // List and verify completed status
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(api.create("Task C", 2, "2023-12-31", "Year End"), true);

        // List completed tasks
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals("Task C", completedTasks.get(0).title);

        // List incomplete tasks
        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(2, incompleteTasks.size());
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Year End", "Important");

        // List tasks by tag
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "urgent", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("Task A", taggedTasks.get(0).title);
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Task A", 1, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 3, null, "Home");
        api.create("Task C", 5, "2023-12-31", "Year End", "Important");

        // List tasks by priority range
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals("Task B", priorityTasks.get(0).title);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Year End", "Important");

        // List tasks by due bounds
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2024-01-15", "2023-12-30", null);
        assertEquals(2, dueTasks.size());
        assertTrue(dueTasks.stream().anyMatch(task -> task.title.equals("Task A")));
        assertTrue(dueTasks.stream().anyMatch(task -> task.title.equals("Task C")));
    }

    @Test
    public void testSortingDefault() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Year End", "Important");

        // List and verify default sorting
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Due 2023-12-31, highest priority
        assertEquals("Task A", tasks.get(1).title); // Due 2024-01-10, higher priority
        assertEquals("Task B", tasks.get(2).title); // No due date, lowest priority
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assert summary
        String expectedSummary = "1|Task A|3|2024-01-10||work,urgent\n2|Task B|5|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10", "Work"));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));

        // Validate due date
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, "Task A", 3, "invalid-date", "Work"));
    }
}