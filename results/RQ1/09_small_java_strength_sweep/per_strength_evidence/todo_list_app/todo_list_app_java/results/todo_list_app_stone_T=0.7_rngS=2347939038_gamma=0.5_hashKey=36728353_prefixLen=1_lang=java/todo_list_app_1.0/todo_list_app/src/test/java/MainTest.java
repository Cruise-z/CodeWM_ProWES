import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{});
        api = new Main.API();
        api.reset();
    }

    @Test
    public void testCreateTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, taskId);

        taskId = api.create("Task B", 5, null, "Home");
        assertEquals(2, taskId);
    }

    @Test
    public void testEditTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(taskId, "Task A Edited", 4, "2024-01-11", "UpdatedTag");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Task A Edited", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-01-11", taskView.dueIso);
        assertTrue(taskView.tagsCsv.contains("updatedtag"));
    }

    @Test
    public void testDeleteTask() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.delete(taskId);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testSetCompleted() {
        int taskId = api.create("Task A", 3, "2024-01-10", "Work");
        api.setCompleted(taskId, true);

        Main.TaskView taskView = api.list(true, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");
        api.create("Task C", 2, "2024-01-09", "Work");

        List<Main.TaskView> tasks = api.list(false, 2, 4, "work", null, null, null);
        assertEquals(2, tasks.size());
        assertEquals("Task C", tasks.get(0).title);
        assertEquals("Task A", tasks.get(1).title);
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work");
        api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work\n2|Task B|5|null|false|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 0, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date", "Work"));
    }
}