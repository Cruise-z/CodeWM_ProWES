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
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);
        
        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(taskId, "Updated Task A", 4, "2024-01-15", "Home", "Important");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-01-15", task.dueIso);
        assertEquals("home,important", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(taskId);
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);
        
        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByCompleted() {
        api.create("Task A", 3, "2024-01-10", "Work");
        int taskIdB = api.create("Task B", 5, null, "Home");
        api.setCompleted(taskIdB, true);
        
        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertFalse(tasks.get(0).completed);
        
        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testFilterByTag() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        
        List<Main.TaskView> tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("work", tasks.get(0).tagsCsv);
        
        tasks = api.list(null, null, null, "home", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("home", tasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByPriorityRange() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        
        List<Main.TaskView> tasks = api.list(null, 3, 5, null, null, null, null);
        assertEquals(2, tasks.size());
        
        tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(0, tasks.size());
        
        tasks = api.list(null, 3, 3, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("work", tasks.get(0).tagsCsv);
    }

    @Test
    public void testFilterByDueBounds() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, "2024-01-15", "Home");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-01-15", "2024-01-10", null);
        assertEquals(2, tasks.size());
        
        tasks = api.list(null, null, null, null, "2024-01-09", null, null);
        assertEquals(0, tasks.size());
        
        tasks = api.list(null, null, null, null, null, "2024-01-16", null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 3, "2024-01-10", "Personal");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task B", tasks.get(0).title); // Due date is null, should be first
        assertEquals("Task C", tasks.get(1).title); // Same due date, higher priority
        assertEquals("Task A", tasks.get(2).title); // Same due date and priority, lower id
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5|null|true|home", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format"));
    }
}