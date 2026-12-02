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
    public void testCreateValidTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        assertNotNull(id);
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.edit(id, "Updated Task 1", 4, "2023-12-02", "personal");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(1, taskView.id);
        assertEquals("Updated Task 1", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("personal", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.create("Task 2", 5, "2023-12-02", "home");
        Main.API.create("Task 3", 2, null, "work");

        List<Main.TaskView> tasks = Main.API.list(false, 2, 4, "work", null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("work", taskView.tagsCsv);
    }

    @Test
    public void testSummarize() {
        Main.API.create("Task 1", 3, "2023-12-01", "work");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        assertEquals("1|Task 1|3|2023-12-01|false|work\n2|Task 2|5||true|home", summary);
    }

    @Test
    public void testValidationFailures() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "work");
        });
        assertEquals("Title cannot be blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 1", 6, "2023-12-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 1", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}