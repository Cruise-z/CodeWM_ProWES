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
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        assertNotNull(api.findById(taskId));
        assertEquals("Buy groceries", api.findById(taskId).get().getTitle());
        assertEquals(3, api.findById(taskId).get().getPriority());
        assertEquals("2023-12-31", api.findById(taskId).get().getDueDate().toString());
        assertTrue(api.findById(taskId).get().getTags().contains("shopping"));
        assertTrue(api.findById(taskId).get().getTags().contains("errand"));
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        api.edit(taskId, "Buy groceries and cook dinner", 4, "2024-01-01", "shopping", "cooking");
        assertEquals("Buy groceries and cook dinner", api.findById(taskId).get().getTitle());
        assertEquals(4, api.findById(taskId).get().getPriority());
        assertEquals("2024-01-01", api.findById(taskId).get().getDueDate().toString());
        assertTrue(api.findById(taskId).get().getTags().contains("shopping"));
        assertTrue(api.findById(taskId).get().getTags().contains("cooking"));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        api.delete(taskId);
        assertFalse(api.findById(taskId).isPresent());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        api.setCompleted(taskId, true);
        assertTrue(api.findById(taskId).get().isCompleted());
    }

    @Test
    public void testListTasksWithFilters() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        api.create("Walk dog", 2, "2023-12-30", "pet", "exercise");
        api.create("Finish project", 5, null, "work");

        List<Main.TaskView> tasks = api.list(false, 2, 4, "shopping", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Buy groceries", tasks.get(0).title);
        assertEquals(3, tasks.get(0).priority);
        assertEquals("2023-12-31", tasks.get(0).dueIso);
        assertEquals("shopping,errand", tasks.get(0).tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Buy groceries", 3, "2023-12-31", "shopping", "errand");
        api.create("Walk dog", 2, "2023-12-30", "pet", "exercise");
        api.create("Finish project", 5, null, "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-31|false|shopping,errand\n" +
                     "2|Walk dog|2|2023-12-30|false|exercise,pet\n" +
                     "3|Finish project|5|null|false|work", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-12-31", "shopping", "errand");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 6, "2023-12-31", "shopping", "errand");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Buy groceries", 3, "invalid-date", "shopping", "errand");
        });
        assertEquals("Invalid date format", exception.getMessage());
    }
}