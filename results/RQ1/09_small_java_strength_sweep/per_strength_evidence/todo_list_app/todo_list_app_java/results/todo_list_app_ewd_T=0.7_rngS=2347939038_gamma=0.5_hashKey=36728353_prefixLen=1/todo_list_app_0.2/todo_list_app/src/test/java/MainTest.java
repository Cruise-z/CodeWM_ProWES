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
    public void testCreateInvalidTask() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("", 3, "2023-10-01", "work");
        });
        assertEquals("Title cannot be null or blank", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 6, "2023-10-01", "work");
        });
        assertEquals("Priority must be between 1 and 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            api.create("Sample Task", 3, "invalid-date", "work");
        });
        assertEquals("Invalid date format: invalid-date", exception.getMessage());
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work");
        api.edit(taskId, "Updated Task", 5, "2023-12-01", "updated");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId, taskView.id);
        assertEquals("Updated Task", taskView.title);
        assertEquals(5, taskView.priority);
        assertEquals("2023-12-01", taskView.dueIso);
        assertEquals("updated", taskView.tagsCsv);
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work");
        api.delete(taskId);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Sample Task", 3, "2023-10-01", "work");
        api.setCompleted(taskId, true);

        List<Main.TaskView> tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testFilterAndSortTasks() {
        int taskId1 = api.create("Task A", 3, "2023-10-01", "work");
        int taskId2 = api.create("Task B", 5, "2023-09-01", "home");
        int taskId3 = api.create("Task C", 2, null, "work");

        List<Main.TaskView> tasks = api.list(null, 2, 4, "work", null, null, null);
        assertEquals(1, tasks.size());
        Main.TaskView taskView = tasks.get(0);
        assertEquals(taskId3, taskView.id);
        assertEquals("Task C", taskView.title);
        assertEquals(2, taskView.priority);
        assertNull(taskView.dueIso);
        assertEquals("work", taskView.tagsCsv);

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(3, tasks.size());
        assertEquals(taskId2, tasks.get(0).id);
        assertEquals(taskId1, tasks.get(1).id);
        assertEquals(taskId3, tasks.get(2).id);
    }

    @Test
    public void testSummarizeTasks() {
        int taskId1 = api.create("Task A", 3, "2023-10-01", "work");
        int taskId2 = api.create("Task B", 5, "2023-09-01", "home");
        int taskId3 = api.create("Task C", 2, null, "work");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.join("\n",
                "1|Task A|3|2023-10-01|false|work",
                "2|Task B|5|2023-09-01|false|home",
                "3|Task C|2||false|work"
        );
        assertEquals(expectedSummary, summary);
    }
}