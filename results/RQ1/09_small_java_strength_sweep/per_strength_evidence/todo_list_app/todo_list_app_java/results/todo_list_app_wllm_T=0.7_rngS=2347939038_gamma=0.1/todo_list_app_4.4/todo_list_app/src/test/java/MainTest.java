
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
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTaskWithValidInput() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(api.findById(id));

        id = api.create("Task B", 5, null, "Home");
        assertNotNull(api.findById(id));

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertEquals("home,urgent,work", taskA.getTagsCsv());

        Main.TaskView taskB = tasks.get(1);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertEquals("home", taskB.getTagsCsv());
    }

    @Test
    public void testEditTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");

        api.edit(id, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("Updated Task A", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2024-02-15", task.getDueIso());
        assertEquals("updatedtag1,updatedtag2,work", task.getTagsCsv());
    }

    @Test
    public void testDeleteTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertTrue(api.findById(id).isEmpty());
    }

    @Test
    public void testSetTaskCompletedSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertFalse(api.findById(id).get().isCompleted());

        api.setCompleted(id, true);
        assertTrue(api.findById(id).get().isCompleted());
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-15", "Work", "Urgent");
        api.create("Task B", 4, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-02-15", "Urgent");

        List<Main.TaskView> tasks = api.list(null, 4, 4, "Urgent", "2024-02-31", "2024-02-01", null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Task C", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2024-02-15", task.getDueIso());
        assertEquals("urgent", task.getTagsCsv());
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-15", "Work", "Urgent");
        int id2 = api.create("Task B", 4, "2024-02-15", "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        assertEquals(
                id1 + "|Task A|3|2024-01-15|false|urgent,work\n" +
                id2 + "|Task B|4|2024-02-15|true|home",
                summary
        );
    }

    @Test
    public void testValidationFailureForTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-15"));
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testValidationFailureForPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-15"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-15"));
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testValidationFailureForDueDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
        assertEquals("Invalid date format, expected ISO-8601 yyyy-MM-dd", exception.getMessage());
    }

    @Test
    public void testNormalizeTags() {
        int id = api.create("Task A", 3, "2024-01-15", " TAG1 ", " tag2 ");
        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);

        assertEquals("tag1,tag2", task.getTagsCsv());
    }

    private Main.Task findById(int id) {
        return api.repository.findById(id).orElse(null);
    }
}