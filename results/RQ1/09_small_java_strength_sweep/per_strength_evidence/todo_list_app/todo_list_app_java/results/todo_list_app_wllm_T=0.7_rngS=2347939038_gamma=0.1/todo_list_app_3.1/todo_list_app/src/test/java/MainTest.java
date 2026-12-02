import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        // Initialize the API before each test
        api = new Main.API();
        api.reset(); // Ensure clean state before each test
    }

    @Test
    public void testCreateTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        assertEquals(1, id);

        id = api.create("Task B", 5, null, "Home");
        assertEquals(2, id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals(1, taskA.id);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));

        Main.TaskView taskB = tasks.get(1);
        assertEquals(2, taskB.id);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertTrue(taskB.tagsCsv.contains("home"));
    }

    @Test
    public void testEditTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.edit(id, "Updated Task A", 4, "2024-02-15", "Updated Tag");

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertEquals("Updated Task A", task.title);
        assertEquals(4, task.priority);
        assertEquals("2024-02-15", task.dueIso);
        assertTrue(task.tagsCsv.contains("updated tag"));
    }

    @Test
    public void testDeleteTask() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.delete(id);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testSetCompleted() {
        int id = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.setCompleted(id, true);

        Main.TaskView task = api.list(null, null, null, null, null, null, null).get(0);
        assertTrue(task.completed);
    }

    @Test
    public void testListTasksWithFiltersAndSorting() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, "2024-02-15", "Home");
        api.create("Task C", 4, "2024-02-15", "Work");

        // Filter by completed, tag, priority range, due bounds
        List<Main.TaskView> tasks = api.list(false, 3, 4, "work", "2024-02-15", "2024-01-01", null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.get(0);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertTrue(taskA.tagsCsv.contains("work"));
        assertTrue(taskA.tagsCsv.contains("urgent"));

        Main.TaskView taskC = tasks.get(1);
        assertEquals("Task C", taskC.title);
        assertEquals(4, taskC.priority);
        assertEquals("2024-02-15", taskC.dueIso);
        assertTrue(taskC.tagsCsv.contains("work"));
    }

    @Test
    public void testSummarizeTasks() {
        api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        api.create("Task B", 5, null, "Home");
        api.setCompleted(2, true);

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);
        assertEquals("1|Task A|3|2024-01-10|false|work,urgent\n2|Task B|5||true|home", summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 3, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 6, "2024-01-10"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task A", 3, "invalid-date"));
    }
}