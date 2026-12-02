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
        api.reset(); // Ensure clean state before each test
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
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-15", "Work", "Updated");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertEquals("updated,work", taskView.tagsCsv);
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
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Work", "Personal");

        List<Main.TaskView> tasksByTag = api.list(false, null, null, "work", null, null, null);
        assertEquals(1, tasksByTag.size());

        List<Main.TaskView> tasksByPriority = api.list(false, 2, 3, null, null, null, null);
        assertEquals(1, tasksByPriority.size());

        List<Main.TaskView> tasksByDueDate = api.list(false, null, null, null, "2024-01-01", null, null);
        assertEquals(1, tasksByDueDate.size());
    }

    @Test
    public void testListWithSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2023-12-31", "Work", "Personal");

        List<Main.TaskView> tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task C", tasks.get(0).title); // Due date 2023-12-31
        assertEquals("Task A", tasks.get(1).title); // Due date 2024-01-10
        assertEquals("Task B", tasks.get(2).title); // No due date
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id1, true);
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format("1|Task A|3|2024-01-10|true|urgent,work%n2|Task B|5||false|home");
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidationFailures() {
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
        assertEquals("Invalid date format, expected ISO yyyy-MM-dd", exception.getMessage());
    }
}