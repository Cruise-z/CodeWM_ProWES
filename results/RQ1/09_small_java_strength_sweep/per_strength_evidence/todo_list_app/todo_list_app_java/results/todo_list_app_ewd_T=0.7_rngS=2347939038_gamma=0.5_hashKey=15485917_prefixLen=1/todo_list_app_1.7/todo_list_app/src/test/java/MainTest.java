import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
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
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Home", "Updated");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Task A", taskView.getTitle());
        assertEquals(4, taskView.getPriority());
        assertEquals("2024-02-10", taskView.getDueIso());
        assertEquals("home,updated", taskView.getTagsCsv());
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.isCompleted());
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(false, 2, 4, "work", null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Task A", taskView.getTitle());
        assertEquals(3, taskView.getPriority());
        assertEquals("2024-01-10", taskView.getDueIso());
        assertEquals("work,urgent", taskView.getTagsCsv());
    }

    @Test
    public void testListWithSort() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        Main.TaskView firstTask = tasks.get(0);
        Main.TaskView secondTask = tasks.get(1);
        Main.TaskView thirdTask = tasks.get(2);

        assertEquals("Task C", firstTask.getTitle());
        assertEquals("2023-12-31", firstTask.getDueIso());

        assertNull(secondTask.getDueIso());
        assertEquals(5, secondTask.getPriority());

        assertEquals("Task A", thirdTask.getTitle());
        assertEquals("2024-01-10", thirdTask.getDueIso());
    }

    @Test
    public void testSummarize() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        List<String> expectedLines = new ArrayList<>();
        expectedLines.add("3|Task C|2|2023-12-31||personal,work");
        expectedLines.add("2|Task B|5|||home");
        expectedLines.add("1|Task A|3|2024-01-10||urgent,work");

        assertEquals(String.join("\n", expectedLines), summary);
    }

    @Test
    public void testValidation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task A", 3, "invalid-date", "Work", "Urgent");
        });
        assertTrue(exception.getMessage().startsWith("Invalid date format for due date: invalid-date"));
    }
}