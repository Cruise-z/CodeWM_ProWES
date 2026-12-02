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

        Main.TaskView task1 = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(task1);
        assertEquals("Task A", task1.title);
        assertEquals(3, task1.priority);
        assertEquals("2024-01-10", task1.dueIso);
        assertEquals("urgent,work", task1.tagsCsv);

        Main.TaskView task2 = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(task2);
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
        api.edit(id, "Updated Title", 5, "2024-01-01", "Tag2");

        // List and check the edited task
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertEquals("Updated Title", task.title);
        assertEquals(5, task.priority);
        assertEquals("2024-01-01", task.dueIso);
        assertEquals("tag2", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // Delete one task
        api.delete(id1);

        // List and check remaining tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertNotEquals(id1, task.id);
    }

    @Test
    public void testSetCompleted() {
        // Create a task
        int id = api.create("Sample Task", 1, "2023-11-11", "Sample Tag");

        // Set the task as completed
        api.setCompleted(id, true);

        // List and check the completed status
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(id, task.id);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterByTag() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List tasks with tag "Work"
        List<Main.TaskView> tasks = api.list(null, null, null, "Work", null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Work", task.tagsCsv.split(",")[0]);
    }

    @Test
    public void testFilterByDueBounds() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2023-12-31", "Home");

        // List tasks with due date between 2023-12-30 and 2024-01-11
        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-01-11", "2023-12-30", null);
        assertEquals(2, tasks.size());
    }

    @Test
    public void testSortTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Home");

        // List and check the default sort order
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("2023-12-31", tasks.get(0).dueIso);
        assertEquals(2, tasks.get(0).priority);
        assertEquals(3, tasks.get(0).id);

        assertNull(tasks.get(1).dueIso);
        assertEquals(5, tasks.get(1).priority);
        assertEquals(2, tasks.get(1).id);

        assertEquals("2024-01-10", tasks.get(2).dueIso);
        assertEquals(3, tasks.get(2).priority);
        assertEquals(1, tasks.get(2).id);
    }

    @Test
    public void testSummarizeTasks() {
        // Create tasks
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");

        // List and summarize tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        // Assertions
        String expectedSummary = "3|Task A|3|2024-01-10||urgent,work\n2|Task B|5|||home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        // Validate title
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank.", exception.getMessage());

        // Validate priority
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5.", exception.getMessage());

        // Validate due date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format. Expected ISO yyyy-MM-dd.", exception.getMessage().substring(0, 50));
    }
}