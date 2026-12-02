import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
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
        int id = api.create("Buy groceries", 3, "2024-01-15", "shopping", "home");
        assertNotNull(api.findById(id));
        assertEquals("Buy groceries", api.findById(id).getTitle());
        assertEquals(3, api.findById(id).getPriority());
        assertEquals(LocalDate.parse("2024-01-15"), api.findById(id).getDueDate());
        assertEquals(Arrays.asList("home", "shopping"), new ArrayList<>(api.findById(id).getTags()));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Walk dog", 4, "2024-02-10", "petcare");
        api.edit(id, "Feed dog", 5, "2024-02-11", "petcare", "daily");
        assertNotNull(api.findById(id));
        assertEquals("Feed dog", api.findById(id).getTitle());
        assertEquals(5, api.findById(id).getPriority());
        assertEquals(LocalDate.parse("2024-02-11"), api.findById(id).getDueDate());
        assertEquals(Arrays.asList("daily", "petcare"), new ArrayList<>(api.findById(id).getTags()));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Wash car", 2, "2024-02-20", "chores");
        assertNotNull(api.findById(id));
        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Read book", 4, null, "leisure");
        assertFalse(api.findById(id).isCompleted());
        api.setCompleted(id, true);
        assertTrue(api.findById(id).isCompleted());
    }

    @Test
    public void testListTasks() {
        api.create("Schedule meeting", 4, "2024-02-02", "work");
        api.create("Call dentist", 3, "2024-02-02", "health");
        api.create("Plan vacation", 4, null, "travel");

        List<Main.TaskView> tasks = api.list(null, 3, 4, null, "2024-02-31", "2024-01-31", null);

        assertEquals(2, tasks.size());
        assertEquals("Schedule meeting", tasks.get(0).title);
        assertEquals("Plan vacation", tasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Schedule meeting", 4, "2024-02-02", "work");
        int id2 = api.create("Call dentist", 3, "2024-02-02", "health");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, "2024-02-31", "2024-01-31", null);
        String summary = api.summarize(tasks);

        assertEquals(
                id2 + "|Call dentist|3|2024-02-02|true|health\n" +
                id1 + "|Schedule meeting|4|2024-02-02|false|work",
                summary
        );
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 4, "2024-02-02", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Walk cat", 6, "2024-02-02", "petcare");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Walk cat", 4, "not-a-date", "petcare");
        });
        assertEquals("Invalid date format, expected yyyy-MM-dd", exception.getMessage());
    }
}