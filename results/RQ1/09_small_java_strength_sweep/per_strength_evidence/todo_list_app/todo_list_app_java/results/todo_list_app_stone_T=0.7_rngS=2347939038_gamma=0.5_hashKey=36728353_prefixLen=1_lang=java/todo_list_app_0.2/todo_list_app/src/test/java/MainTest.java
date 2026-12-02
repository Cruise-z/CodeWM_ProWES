import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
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
    public void testCreateValidTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work", "personal");
        assertNotNull(taskId);
        assertTrue(taskId > 0);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Sample Task", taskView.title);
        assertEquals(3, taskView.priority);
        assertEquals("2023-10-01", taskView.dueIso);
        assertEquals("personal,work", taskView.tagsCsv);
    }

    @Test
    public void testCreateInvalidPriority() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Priority Task", 6, "2023-10-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());
    }

    @Test
    public void testCreateInvalidTitle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-10-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testCreateInvalidDate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Invalid Date Task", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Initial Title", 3, "2023-10-01", "work");
        api.edit(taskId, "Updated Title", 4, "2023-11-01", "updated-tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Updated Title", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2023-11-01", taskView.dueIso);
        assertEquals("updated-tag", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task to Delete", 3, "2023-10-01", "work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Complete Me", 3, "2023-10-01", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListWithFilters() {
        int taskId1 = api.create("Task 1", 3, "2023-10-01", "work");
        int taskId2 = api.create("Task 2", 5, "2023-10-15", "personal");
        api.setCompleted(taskId2, true);

        List<Main.TaskView> tasks = api.list(false, 3, 5, "work", "2023-10-31", "2023-10-01", null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId1, taskView.id);
    }

    @Test
    public void testDefaultSorting() {
        api.create("Task 1", 3, null, "work");
        api.create("Task 2", 5, "2023-10-15", "personal");
        api.create("Task 3", 1, "2023-10-01", "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals("Task 3", tasks.get(0).title);
        assertEquals("Task 2", tasks.get(1).title);
        assertEquals("Task 1", tasks.get(2).title);
    }

    @Test
    public void testSummarize() {
        api.create("Task 1", 3, "2023-10-01", "work");
        api.create("Task 2", 5, null, "personal");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task 1|3|2023-10-01|false|work\n2|Task 2|5||true|personal", summary);
    }
}