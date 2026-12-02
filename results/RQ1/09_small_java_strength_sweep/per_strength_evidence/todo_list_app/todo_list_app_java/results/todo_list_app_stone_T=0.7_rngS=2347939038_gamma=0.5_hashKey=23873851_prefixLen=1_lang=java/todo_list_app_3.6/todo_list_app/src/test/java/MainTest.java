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
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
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
        api.create("Work Task", 3, "2024-01-10", "Work", "Urgent");
        api.create("Home Task", 2, "2024-01-11", "Home", "Normal");
        
        List<Main.TaskView> taskViews = api.list(false, 2, 3, "Work", null, null, null);
        assertEquals(1, taskViews.size());
        Main.TaskView taskView = taskViews.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Work Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-10", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testTaskSorting() {
        api.create("Low Priority", 1, "2024-01-11");
        api.create("High Priority", 5, "2024-01-10");

        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        assertEquals(2, taskViews.size());

        Main.TaskView firstTask = taskViews.get(0);
        Main.TaskView secondTask = taskViews.get(1);
        assertEquals(2, firstTask.id); // High Priority, should be first
        assertEquals(1, secondTask.id); // Low Priority, should be second
    }

    @Test
    public void testTaskSummarization() {
        api.create("Test Task 1", 3, "2024-01-10", "Work", "Urgent");
        api.create("Test Task 2", 2, "2024-01-11", "Home", "Normal");
        
        List<Main.TaskView> taskViews = api.list(false, null, null, null, null, null, null);
        String summary = api.summarize(taskViews);

        String expectedSummary = 
            "1|Test Task 1|3|2024-01-10|false|urgent,work\n" +
            "2|Test Task 2|2|2024-01-11|false|home,normal";
        
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testInvalidPriorityCreation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 0, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 6, "2024-01-10", "Work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testInvalidTitleCreation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("   ", 3, "2024-01-10", "Work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testInvalidDateCreation() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, "Invalid Date", "Work");
        });
        assertEquals("Date must be in ISO format (yyyy-MM-dd)", exception.getMessage());

        Exception nullDateException = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Test Task", 3, null, "Work");
        });
        assertNull(nullDateException.getMessage()); // Null date is valid, should not throw
    }

    @Test
    public void testNormalizeTagsCreation() {
        int id = api.create("Test Task", 3, "2024-01-10", "Work", "  Urgent  ", "Normal", "work");
        Main.TaskView taskView = api.list(false, null, null, "Work", null, null, null).get(0);
        assertEquals("normal,urgent,work", taskView.tagsCsv);
    }
}