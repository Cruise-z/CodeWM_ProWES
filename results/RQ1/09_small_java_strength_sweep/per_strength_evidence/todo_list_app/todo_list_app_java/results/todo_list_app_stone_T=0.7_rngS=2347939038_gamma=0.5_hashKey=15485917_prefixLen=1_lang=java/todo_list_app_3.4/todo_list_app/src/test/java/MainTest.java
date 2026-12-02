import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testBasicCRUDOperations() {
        Main.API.reset();
        int id1 = Main.API.create("Task 1", 3, "2023-05-05", "work");
        int id2 = Main.API.create("Task 2", 4, "2023-05-06", "home");

        assertNotNull(id1);
        assertNotNull(id2);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.API.edit(id1, "Updated Task 1", 5, "2023-05-07", "updated,work");
        Main.TaskView updatedTask = tasks.stream()
                                        .filter(task -> task.id == id1)
                                        .findFirst()
                                        .orElseThrow(AssertionError::new);
        assertEquals("Updated Task 1", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-05-07", updatedTask.dueIso);
        assertEquals("updated,work", updatedTask.tagsCsv);

        Main.API.delete(id1);
        tasks = Main.API.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
    }

    @Test
    public void testValidationRules() {
        Main.API.reset();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Main.API.create("", 3, "2023-05-05"));
        assertEquals("Title cannot be null or blank", ex.getMessage());

        ex = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task 3", 6, "2023-05-05"));
        assertEquals("Priority must be between 1 and 5", ex.getMessage());

        ex = assertThrows(IllegalArgumentException.class, () -> Main.API.create("Task 3", 3, "invalid-date"));
        assertEquals("Invalid date format, expected ISO YYYY-MM-DD", ex.getMessage());
    }

    @Test
    public void testFilteringAndSorting() {
        Main.API.reset();
        Main.API.create("Task A", 3, "2023-05-05", "work");
        Main.API.create("Task B", 4, "2023-05-06", "home");
        Main.API.create("Task C", 3, "2023-05-05", "work");
        Main.API.create("Task D", 4, "2023-05-06", "home");
        Main.API.setCompleted(2, true);
        
        List<Main.TaskView> tasks = Main.API.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task B", tasks.get(0).title);

        tasks = Main.API.list(false, 3, 3, "work", "2023-05-06", null, null);
        assertEquals(1, tasks.size());
        assertEquals("Task A", tasks.get(0).title);

        tasks = Main.API.list(false, null, null, null, "2023-05-06", null, "due,priority");
        assertEquals(1, tasks.size());
        assertEquals("Task C", tasks.get(0).title);

        tasks = Main.API.list(false, null, null, null, null, "2023-05-05", null);
        assertEquals(2, tasks.size());
        
        tasks = Main.API.list(false, null, null, null, null, null, "due,priority,id");
        assertEquals(1, tasks.get(0).id);
        assertEquals(1, tasks.get(1).priority);
        assertEquals(1, tasks.get(1).id);
    }

    @Test
    public void testDeterministicSummary() {
        Main.API.reset();
        Main.API.create("Task 1", 3, "2023-05-05", "work");
        Main.API.create("Task 2", 4, "2023-05-06", "home");
        Main.API.create("Task 3", 3, null, "work");

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        assertEquals("1|Task 1|3|2023-05-05|false|work" + 
                     "\n2|Task 2|4|2023-05-06|false|home" + 
                     "\n3|Task 3|3||false|work", summary);
    }
}