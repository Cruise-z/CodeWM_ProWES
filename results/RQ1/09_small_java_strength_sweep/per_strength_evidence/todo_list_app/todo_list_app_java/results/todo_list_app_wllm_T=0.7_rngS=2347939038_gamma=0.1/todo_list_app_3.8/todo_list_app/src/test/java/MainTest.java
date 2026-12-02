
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
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);
    }

    @Test
    public void testCreateTaskWithInvalidInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2024-01-10");
        });
        assertTrue(exception.getMessage().contains("Title cannot be null or blank"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task C", 6, "2024-01-10");
        });
        assertTrue(exception.getMessage().contains("Priority must be between 1 and 5"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Task D", 3, "invalid-date");
        });
        assertTrue(exception.getMessage().contains("Invalid date format, expected ISO YYYY-MM-DD"));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertNotNull(api.findById(id));

        api.edit(id, "Updated Task A", 4, "2024-02-15", "UpdatedTag1", "UpdatedTag2");
        Main.Task updatedTask = api.findById(id).orElseThrow();
        assertEquals("Updated Task A", updatedTask.getTitle());
        assertEquals(4, updatedTask.getPriority());
        assertEquals(LocalDate.parse("2024-02-15"), updatedTask.getDueDate());
        assertTrue(updatedTask.getTags().contains("updatedtag1"));
        assertTrue(updatedTask.getTags().contains("updatedtag2"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.delete(id);
        assertFalse(api.findById(id).isPresent());
    }

    @Test
    public void testSetTaskCompleted() {
        int id = api.create("Task A", 3, "2024-01-10");
        assertNotNull(api.findById(id));

        api.setCompleted(id, true);
        Main.Task completedTask = api.findById(id).orElseThrow();
        assertTrue(completedTask.isCompleted());

        api.setCompleted(id, false);
        Main.Task uncompletedTask = api.findById(id).orElseThrow();
        assertFalse(uncompletedTask.isCompleted());
    }

    @Test
    public void testListTasksWithFiltersAndSorts() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        List<Main.TaskView> tasks = api.list(null, 3, 5, "work", "2024-02-15", "2024-01-09", null);
        assertEquals(2, tasks.size());
        assertEquals("Task A", tasks.get(0).getTitle());
        assertEquals("Task C", tasks.get(1).getTitle());
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = 
              "1|Task A|3|2024-01-10|false|urgent,work\n" +
              "2|Task B|5|null|false|home\n" +
              "3|Task C|4|2024-02-15|false|work";
        assertEquals(expectedSummary, summary);
    }

    private Optional<Main.Task> findById(int id) {
        return api.all().stream().filter(task -> task.getId() == id).findFirst();
    }
}