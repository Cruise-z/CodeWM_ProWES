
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
        Main main = new Main();
        api = new Main.API();
        api.reset(); // Reset the repository and id generator before each test
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(api.findById(id));

        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertEquals(id, taskView.getId());
        assertEquals("Task A", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2024-01-10", taskView.getDueIso());
        assertEquals("urgent,work", taskView.getTagsCsv());
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-15", "Updated", "Normal");

        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertEquals(id, taskView.getId());
        assertEquals("Updated Task A", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2024-02-15", taskView.getDueIso());
        assertEquals("normal,updated", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertFalse(api.findById(id).isPresent());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertFalse(api.findById(id).get().isCompleted());

        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted());
    }

    @Test
    public void testListTasks() {
        api.create("Task A", 3, "2024-01-15", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Normal");
        api.create("Completed Task C", 4, "2024-02-15", "Normal");
        api.setCompleted(3, true);

        List<Main.TaskView> tasks = api.list(null, 4, 4, null, null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Completed Task C", tasks.get(1).getTitle());
        assertTrue(tasks.get(1).isCompleted());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 4, "2024-02-15", "Urgent");
        api.create("Completed Task B", 4, "2024-02-15", "Normal");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, 4, 4, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals(
                "2|Completed Task B|4|2024-02-15|true|normal\n" +
                "1|Task A|4|2024-02-15|false|urgent",
                summary
        );
    }

    @Test
    public void testValidationPriorityBoundary() {
        Exception exceptionMin = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("Task A", 0, "2024-02-15")
        );
        assertEquals("Priority must be between 1 and 5", exceptionMin.getMessage());

        Exception exceptionMax = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("Task B", 6, "2024-02-15")
        );
        assertEquals("Priority must be between 1 and 5", exceptionMax.getMessage());
    }

    @Test
    public void testValidationInvalidDate() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> api.create("Task A", 4, "invalid-date")
        );
        assertEquals("Invalid date format, expected ISO format (yyyy-MM-dd)", exception.getMessage());
    }

    @Test
    public void testNormalizeTitleAndTags() {
        int id = api.create("   Task A   ", 4, "2024-02-15", " TAG1 ", " tag2 ");
        Main.TaskView taskView = new Main.TaskView(api.findById(id).get());
        assertEquals("Task A", taskView.getTitle());
        assertEquals("tag1,tag2", taskView.getTagsCsv());
    }
}