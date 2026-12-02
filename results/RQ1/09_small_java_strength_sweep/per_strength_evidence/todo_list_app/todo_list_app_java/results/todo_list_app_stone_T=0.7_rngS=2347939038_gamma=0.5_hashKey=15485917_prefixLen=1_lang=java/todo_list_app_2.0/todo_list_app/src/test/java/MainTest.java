import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.API.reset();
    }

    @Test
    public void testCreateValidTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work", "urgent");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals(id, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("urgent,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("", 3, "2024-01-15", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.API.create("Task 1", 6, "2024-01-15", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.edit(id, "Updated Task 1", 4, "2024-02-15", "updatedtag");
        Main.TaskView taskView = Main.API.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task 1", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-15", taskView.dueIso);
        assertEquals("updatedtag,work", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.delete(id);
        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        assertTrue(tasks.isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int id = Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.setCompleted(id, true);
        Main.TaskView taskView = Main.API.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFiltersAndSorting() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 5, "2024-02-01", "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(false, 3, 5, "work", null, null, null);

        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(1, taskView.id);
        assertEquals("Task 1", taskView.title);
        assertFalse(taskView.completed);
        assertEquals(3, taskView.priority);
        assertEquals("2024-01-15", taskView.dueIso);
        assertEquals("work", taskView.tagsCsv);
    }

    @Test
    public void testSummarizeTasks() {
        Main.API.create("Task 1", 3, "2024-01-15", "work");
        Main.API.create("Task 2", 5, "2024-02-01", "home");
        Main.API.setCompleted(2, true);

        List<Main.TaskView> tasks = Main.API.list(null, null, null, null, null, null, null);
        String summary = Main.API.summarize(tasks);
        String expectedSummary = "1|Task 1|3|2024-01-15||work\n2|Task 2|5|2024-02-01|done|home";
        assertEquals(expectedSummary, summary);
    }
}