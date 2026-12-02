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
    public void testCreateAndRetrieveTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-25", "shopping", "essential");
        assertNotNull(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals(taskId, task.id);
        assertEquals("Buy groceries", task.title);
        assertEquals(3, task.priority);
        assertEquals("2023-12-25", task.dueIso);
        assertEquals("essential,shopping", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Finish report", 5, "2023-12-31", "work");
        assertNotNull(taskId);

        api.edit(taskId, "Submit report", 4, "2023-12-29", "urgent");
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Submit report", task.title);
        assertEquals(4, task.priority);
        assertEquals("2023-12-29", task.dueIso);
        assertEquals("urgent", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Clean room", 2, null, "home");
        assertNotNull(taskId);

        api.delete(taskId);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Read book", 1, "2023-11-15", "reading");
        assertNotNull(taskId);

        api.setCompleted(taskId, true);
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testFilterTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-15", "Work");

        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(false, 2, 5, "work", "2024-01-15", "2024-01-10", null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task A", task.title);
        assertEquals(3, task.priority);
        assertEquals("2024-01-10", task.dueIso);
        assertEquals("urgent,work", task.tagsCsv);
        assertFalse(task.completed);
    }

    @Test
    public void testSortTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.create("Task C", 2, "2024-01-15", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("Task B", tasks.get(0).title); // null dueDate comes first
        assertEquals("Task A", tasks.get(1).title); // earlier dueDate
        assertEquals("Task C", tasks.get(2).title); // later dueDate

        tasks = api.list(null, null, null, null, null, null, "priority");
        assertEquals(3, tasks.size());

        assertEquals("Task B", tasks.get(0).title); // highest priority
        assertEquals("Task A", tasks.get(1).title); // medium priority
        assertEquals("Task C", tasks.get(2).title); // lowest priority

        tasks = api.list(null, null, null, null, null, null, "id");
        assertEquals(3, tasks.size());

        assertEquals("Task A", tasks.get(0).title); // lowest id
        assertEquals("Task B", tasks.get(1).title); // middle id
        assertEquals("Task C", tasks.get(2).title); // highest id
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = "1|Task A|3|2024-01-10|false|urgent,work\n2|Task B|5||true|home";
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 0, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}