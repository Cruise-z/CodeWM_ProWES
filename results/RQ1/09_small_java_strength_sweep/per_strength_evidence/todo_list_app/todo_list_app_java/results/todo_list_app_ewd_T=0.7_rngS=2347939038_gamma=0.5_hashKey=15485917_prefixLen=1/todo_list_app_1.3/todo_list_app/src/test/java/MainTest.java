import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Buy groceries", 3, "2023-12-01", "errands", "shopping");
        assertNotNull(id);
        assertEquals(1, id);

        id = Main.API.create("Call mom", 2, null, "personal");
        assertNotNull(id);
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Write report", 4, "2023-12-15", "work");
        Main.API.edit(id, "Update report", null, "2023-12-15", "work", "urgent");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Update report", tasks.get(0).getTitle());
        assertTrue(tasks.get(0).getTagsCsv().contains("work"));
        assertTrue(tasks.get(0).getTagsCsv().contains("urgent"));
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Clean room", 3, "2023-12-05", "chores");
        Main.API.delete(id);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Attend meeting", 5, "2023-12-10", "work");
        Main.API.setCompleted(id, true);

        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).isCompleted());
    }

    @Test
    public void testListWithFiltersAndSorting() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "errands", "shopping");
        Main.API.create("Call mom", 2, null, "personal");
        Main.API.create("Write report", 4, "2023-12-15", "work");
        Main.API.create("Clean room", 3, "2023-12-05", "chores");

        List<Main.TaskView> tasks = Main.API.list(false, 3, 5, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Write report", tasks.get(0).getTitle());
        assertEquals(4, tasks.get(0).getPriority());

        tasks = Main.API.list(false, null, null, null, "2023-12-15", "2023-12-05", null);
        assertEquals(3, tasks.size());
        assertEquals("Clean room", tasks.get(0).getTitle());
        assertEquals("Buy groceries", tasks.get(1).getTitle());
        assertEquals("Write report", tasks.get(2).getTitle());
    }

    @Test
    public void testSummarize() {
        Main.API.create("Buy groceries", 3, "2023-12-01", "errands", "shopping");
        Main.API.create("Call mom", 2, null, "personal");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Buy groceries|3|2023-12-01|false|errands,shopping\n2|Call mom|2|null|false|personal", summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Write report", 6, "2023-12-01");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Write report", 3, "invalid-date");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}