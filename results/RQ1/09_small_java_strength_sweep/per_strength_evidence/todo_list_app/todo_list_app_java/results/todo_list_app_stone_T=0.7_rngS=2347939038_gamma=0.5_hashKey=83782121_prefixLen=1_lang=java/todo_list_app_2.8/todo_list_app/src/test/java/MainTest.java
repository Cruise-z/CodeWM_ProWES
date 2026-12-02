import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id1);

        int id2 = api.create("Task B", 5, null, "Home");
        assertEquals(2, id2);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task C", 2, "2023-12-25", "Personal");
        api.edit(id, "Updated Task C", 1, "2023-12-26", "Important", "Updated");
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView task = tasks.get(0);
        assertEquals(1, task.priority);
        assertEquals("2023-12-26", task.dueIso);
        assertEquals("updated,important", task.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task D", 4, "2023-11-11");
        api.delete(id);
        
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task E", 5, "2023-11-11");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).completed);
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Task F", 1, "2023-12-25", "Work");
        api.create("Task G", 5, "2023-12-26", "Home");
        api.create("Task H", 3, "2023-12-25", "Work");

        List<Main.TaskView> tasks = api.list(false, 1, 5, "Work", "2023-12-26", "2023-12-25", null);

        assertEquals(2, tasks.size());
        assertEquals(1, tasks.get(0).priority); // Lower priority first
        assertEquals(3, tasks.get(1).priority); // Higher priority second
    }

    @Test
    public void testListTasksSorting() {
        api.create("Task I", 5, "2023-12-25");
        api.create("Task J", 5, "2023-12-26");
        api.create("Task K", 5, null);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());
        assertNull(tasks.get(0).dueIso); // Null dueDate first
        assertEquals("2023-12-25", tasks.get(1).dueIso); // Lower dueDate next
        assertEquals("2023-12-26", tasks.get(2).dueIso); // Higher dueDate last
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task L", 1, "2023-12-25");
        int id2 = api.create("Task M", 5, null);
        
        api.setCompleted(id1, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals("1|Task L|1|2023-12-25|true|\n2|Task M|5||false|", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 1, "2023-12-25");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        Exception priorityException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task N", 0, "2023-12-25");
        });
        assertEquals("Priority must be between 1 and 5", priorityException.getMessage());

        Exception dateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task O", 1, "2023-12-25T12:00:00");
        });
        assertEquals("Invalid date format. Expected yyyy-MM-dd", dateException.getMessage());
    }
}