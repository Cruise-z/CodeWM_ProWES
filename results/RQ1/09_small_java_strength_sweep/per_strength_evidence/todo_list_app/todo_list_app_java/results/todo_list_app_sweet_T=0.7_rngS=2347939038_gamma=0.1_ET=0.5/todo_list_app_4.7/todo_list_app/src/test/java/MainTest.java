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
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("   ", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 0, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task C", 3, "invalid-date"));
    }

    @Test
    public void testEditTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10", "Work");
        api.edit(id, "Updated Task A", 4, "2024-02-10", "Updated Tag");

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", taskView.title);
        assertEquals(4, taskView.priority);
        assertEquals("2024-02-10", taskView.dueIso);
        assertEquals("updated tag", taskView.tagsCsv);
    }

    @Test
    public void testEditTaskWithInvalidInput() {
        int id = api.create("Task A", 3, "2024-01-10");

        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 4, "2024-02-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "   ", 4, "2024-02-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 6, "2024-02-10"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Task A", 4, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(999, "Updated Task A", 4, "2024-02-10"));
    }

    @Test
    public void testDeleteTaskSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.delete(id);
        assertTrue(api.list(null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    public void testDeleteNonExistentTask() {
        assertThrows(IllegalArgumentException.class, () -> api.delete(999));
    }

    @Test
    public void testSetTaskCompletedSuccessfully() {
        int id = api.create("Task A", 3, "2024-01-10");
        api.setCompleted(id, true);

        Main.TaskView taskView = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(taskView.completed);
    }

    @Test
    public void testSetNonExistentTaskCompleted() {
        assertThrows(IllegalArgumentException.class, () -> api.setCompleted(999, true));
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        tasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);

        tasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);

        tasks = api.list(null, 4, 5, null, null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id2, tasks.get(0).id);

        tasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);

        tasks = api.list(null, null, null, null, "2024-01-31", "2024-01-01", null);
        assertEquals(1, tasks.size());
        assertEquals(id1, tasks.get(0).id);
    }

    @Test
    public void testSummarizeTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");
        api.setCompleted(id2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        String expectedSummary = String.format(
                "%d|Task A|3|2024-01-10|false|work,urgent\n%d|Task B|5||true|home",
                id1, id2
        );
        assertEquals(expectedSummary, summary);
    }
}