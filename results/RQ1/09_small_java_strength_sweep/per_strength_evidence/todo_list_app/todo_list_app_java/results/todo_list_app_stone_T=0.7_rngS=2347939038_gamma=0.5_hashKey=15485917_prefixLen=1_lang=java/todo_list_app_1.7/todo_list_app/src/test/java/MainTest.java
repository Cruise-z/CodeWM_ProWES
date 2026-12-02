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
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        assertNotNull(id);
        assertEquals(1, id);

        id = Main.API.create("Task 2", 5, null, "home");
        assertNotNull(id);
        assertEquals(2, id);
    }

    @Test
    public void testCreateInvalidTask() {
        // Invalid priority
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 3", 6, "2023-12-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        // Invalid title
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2023-12-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        // Invalid date
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 4", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.edit(id, "Updated Task 1", 4, "2023-12-02", "updated-tag");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task 1", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-12-02", taskView.dueIso);
        assertEquals("updated-tag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);

        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");

        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(true, null, null, null, null, null, null).get(0);

        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasks() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(false, 1, 5, "work", "2023-12-31", "2023-12-01", null);

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task 1", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertFalse(taskView.completed);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 1", 3, "2023-12-01", "work", "urgent");
        Main.API.create("Task 2", 5, null, "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);

        String expectedSummary = "1|Task 1|3|2023-12-01|false|urgent,work\n" +
                               "2|Task 2|5||true|home";
        assertEquals(expectedSummary, summary);
    }
}