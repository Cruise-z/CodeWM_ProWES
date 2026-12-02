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
        assertTrue(updatedTask.tagsCsv.contains("year end") && updatedTask.tagsCsv.contains("important"));
    }

    @Test
    public void testDeleteTask() {
        // Create a task
        int taskId = api.create("To Delete", 4, null);

        // Delete the task
        api.delete(taskId);

        // List and verify task is deleted
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int taskId = api.create("Incomplete Task", 3, null);

        // Mark task as completed
        api.setCompleted(taskId, true);

        // List and verify task is completed
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        // Create tasks
        api.create("Completed Task", 1, null);
        api.setCompleted(api.create("Incomplete Task", 2, null), true);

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
        api.create("Task A", 1, null, "Tag1", "Tag2");
        api.create("Task B", 2, null, "Tag2");

        // List tasks with Tag2
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "tag2", null, null, null);
        assertEquals(2, taggedTasks.size());
    }

    @Test
    public void testFilterByPriorityRange() {
        // Create tasks
        api.create("Low Priority", 1, null);
        api.create("Medium Priority", 3, null);
        api.create("High Priority", 5, null);

        // List tasks with priority 2-4
        List<Main.TaskView> priorityTasks = api.list(null, 2, 4, null, null, null, null);
        assertEquals(1, priorityTasks.size());
        assertEquals(3, priorityTasks.get(0).priority);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Due Soon", 1, "2023-12-15");
        api.create("Due Later", 2, "2023-12-30");

        // List tasks due between 2023-12-10 and 2023-12-20
        List<Main.TaskView> dueTasks = api.list(null, null, null, null, "2023-12-20", "2023-12-10", null);
        assertEquals(1, dueTasks.size());
        assertEquals("Due Soon", dueTasks.get(0).title);
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task A", 2, "2023-12-30");
        api.create("Task B", 1, "2023-12-30");
        api.create("Task C", 2, null);

        // List and verify default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Priority 1 comes first
        assertEquals("Task A", tasks.get(1).title); // Same priority, due sooner comes first
        assertEquals("Task C", tasks.get(2).title); // Null due date comes last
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
    public void testValidation() {
        // Validate title
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, null));
        assertThrows(IllegalArgumentException.class, () -> api.create(" ", 1, null));

        // Validate priority
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, null));

        // Validate date
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 1, "invalid-date"));

        // Validate tag normalization
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        api.create("Normalize Tags", 2, null, "Tag1 ", "  Tag2", "TAG1", "TaG3");
        List<Main.TaskView> taggedTasks = api.list(null, null, null, "tag1", null, null, null);
        assertEquals(1, taggedTasks.size());
        assertEquals("tag1,tag2,tag3", taggedTasks.get(0).tagsCsv);
    }
}