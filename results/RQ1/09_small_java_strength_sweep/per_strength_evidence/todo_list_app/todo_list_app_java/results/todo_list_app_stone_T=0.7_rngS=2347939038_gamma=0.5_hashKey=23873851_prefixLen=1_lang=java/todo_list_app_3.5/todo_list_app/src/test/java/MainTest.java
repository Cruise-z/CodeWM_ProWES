import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[0]); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Reset state before each test
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        Main.TaskView taskView = api.list(false, null, null, "Work", null, null, null).get(0);
        assertEquals(1, id);
        assertEquals(1, taskView.id);
        assertEquals("Test Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testEditTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task", 2, "2024-01-11", "Home", "Important");
        Main.TaskView taskView = api.list(false, null, null, "Home", null, null, null).get(0);
        assertEquals(2, taskView.priority);
        assertEquals("2024-01-11", taskView.dueIso);
        assertEquals("home,important", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);
        List<Main.TaskView> taskViews = api.list(false, null, null, "Work", null, null, null);
        assertTrue(taskViews.isEmpty());
    }

    @Test
    public void testSetCompletedTask() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);
        Main.TaskView taskView = api.list(true, null, null, "Work", null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testTaskFiltering() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home", "Normal");
        api.create("Task C", 5, null, "Work");

        // Filter by completed
        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertTrue(completedTasks.isEmpty());

        // Filter by tag
        List<Main.TaskView> workTasks = api.list(false, null, null, "Work", null, null, null);
        assertEquals(2, workTasks.size());

        // Filter by priority range
        List<Main.TaskView> priorityTasks = api.list(false, 2, 3, null, null, null, null);
        assertEquals(2, priorityTasks.size());

        // Filter by due dates
        List<Main.TaskView> dueDateTasks = api.list(false, null, null, null, "2024-01-10", null, null);
        assertEquals(1, dueDateTasks.size());

        // Filter by multiple criteria
        List<Main.TaskView> complexFilterTasks = api.list(false, 2, 3, "Home", null, null, null);
        assertEquals(1, complexFilterTasks.size());
    }

    @Test
    public void testTaskSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home", "Normal");
        api.create("Task C", 3, null, "Work", "Low");
        api.create("Task D", 3, "2024-01-10", "Work", "Medium");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);

        // Verify default sorting: dueDate asc (nulls last), priority desc, id asc
        assertEquals(4, taskViews.size());

        // Check dueDate ascending with nulls last
        assertNull(taskViews.get(2).dueIso);
        assertNotNull(taskViews.get(0).dueIso);
        assertNotNull(taskViews.get(1).dueIso);
        assertNotNull(taskViews.get(3).dueIso);
        assertEquals("2024-01-10", taskViews.get(0).dueIso);
        assertEquals("2024-01-10", taskViews.get(1).dueIso);
        assertEquals("2024-01-11", taskViews.get(3).dueIso);

        // Check priority descending within the same dueDate
        assertEquals(2, taskViews.get(1).priority); // Highest priority among due 2024-01-10
        assertEquals(3, taskViews.get(0).priority); // Second highest priority among due 2024-01-10
        assertEquals(5, taskViews.get(2).priority); // Null dueDate, highest priority

        // Check id ascending as final tie-breaker
        assertEquals(2, taskViews.get(1).id);
        assertEquals(4, taskViews.get(2).id);
    }

    @Test
    public void testTaskSummarization() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 2, "2024-01-11", "Home", "Normal");
        api.create("Task C", 3, null, "Work", "Low");

        String expectedSummary = 
            "1|Task A|3|2024-01-10|false|urgent,work\n" +
            "2|Task B|2|2024-01-11|false|home,normal\n" +
            "3|Task C|3||false|low,work";

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidInputHandling() {
        // Invalid title
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Title cannot be null or blank", e.getMessage());

        // Invalid priority
        Exception e1 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Work", "Urgent");
        });
        assertEquals("Priority must be between 1 and 5", e1.getMessage());

        // Invalid date format
        Exception e2 = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "invalid-date", "Work", "Urgent");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", e2.getMessage());

        // Invalid task id for update
        Exception e3 = assertThrows(NoSuchElementException.class, () -> {
            api.edit(99, "Updated Task", 2, "2024-01-11");
        });
        assertEquals("Task not found", e3.getMessage());

        // Invalid task id for delete
        Exception e4 = assertThrows(NoSuchElementException.class, () -> {
            api.delete(99);
        });
        assertEquals("Task not found", e4.getMessage());

        // Invalid task id for set completed
        Exception e5 = assertThrows(NoSuchElementException.class, () -> {
            api.setCompleted(99, true);
        });
        assertEquals("Task not found", e5.getMessage());

        // Invalid task id for update
        Exception e6 = assertThrows(NoSuchElementException.class, () -> {
            api.findById(99);
        });
        assertEquals("Task not found", e6.getMessage());
    }

    private Optional<Main.Task> findById(int id) {
        return api.repository.findById(id);
    }
}