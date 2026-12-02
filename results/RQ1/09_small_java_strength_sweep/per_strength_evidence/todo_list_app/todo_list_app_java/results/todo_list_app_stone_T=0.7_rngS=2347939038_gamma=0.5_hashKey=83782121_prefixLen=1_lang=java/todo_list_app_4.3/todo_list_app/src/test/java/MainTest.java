import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setup() {
        Main main = new Main();
        api = main.new API();
        api.reset();
    }

    @Test
    public void testCreateAndListTasks() {
        // Create tasks
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(task -> task.id == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.title);
        assertEquals(3, taskA.priority);
        assertEquals("2024-01-10", taskA.dueIso);
        assertEquals(false, taskA.completed);
        assertEquals("urgent,work", taskA.tagsCsv);

        Main.TaskView taskB = tasks.stream().filter(task -> task.id == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.title);
        assertEquals(5, taskB.priority);
        assertNull(taskB.dueIso);
        assertEquals(false, taskB.completed);
        assertEquals("home", taskB.tagsCsv);

        // Summarize tasks
        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task A|3|2024-01-10|false|urgent,work%n%d|Task B|5||false|home", id1, id2), summary.trim());
    }

    @Test
    public void testEditTask() {
        // Create task
        int id = api.create("Task C", 1, "2023-12-25", "Christmas");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView originalTask = tasks.get(0);
        assertEquals("Task C", originalTask.title);

        // Edit task
        api.edit(id, "Updated Task C", 5, "2023-12-26", "Festive", "Important");

        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals("Updated Task C", updatedTask.title);
        assertEquals(5, updatedTask.priority);
        assertEquals("2023-12-26", updatedTask.dueIso);
        assertEquals(false, updatedTask.completed);
        assertEquals("festive,important", updatedTask.tagsCsv);

        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Updated Task C|5|2023-12-26|false|festive,important", id), summary.trim());
    }

    @Test
    public void testSetCompleted() {
        // Create task
        int id = api.create("Task D", 1, "2023-11-11");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView originalTask = tasks.get(0);
        assertEquals(false, originalTask.completed);

        // Mark as completed
        api.setCompleted(id, true);

        tasks = api.list(null, null, null, null, null, null, null);

        Main.TaskView updatedTask = tasks.get(0);
        assertEquals(true, updatedTask.completed);

        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task D|1|2023-11-11|true|", id), summary.trim());
    }

    @Test
    public void testDeleteTask() {
        // Create task
        int id = api.create("Task E", 1, "2023-11-12");

        // List tasks
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(1, tasks.size());

        // Delete task
        api.delete(id);

        tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(0, tasks.size());

        String summary = api.summarize(tasks);
        assertTrue(summary.isEmpty());
    }

    @Test
    public void testValidationFailureScenarios() {
        assertThrows(IllegalArgumentException.class, () -> api.create(null, 1, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("     ", 1, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 0, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 6, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 1, "2023-13-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Task G", 1, "2023-11-12", null));

        int id = api.create("Task G", 1, "2023-11-12", "Work");

        assertThrows(IllegalArgumentException.class, () -> api.edit(id, null, 1, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "   ", 1, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task G", 0, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task G", 6, "2023-11-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task G", 1, "2023-13-12", "Work"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(id, "Updated Task G", 1, "2023-11-12", null));

        String summary = api.summarize(api.list(null, null, null, null, null, null, null));
        assertEquals(String.format("%d|Task G|1|2023-11-12|false|work", id), summary.trim());
    }

    @Test
    public void testSortingAndFilters() {
        // Create tasks
        int idA = api.create("Task Alpha", 1, "2023-12-12", "Alpha");
        int idB = api.create("Task Beta", 5, "2023-12-12", "Beta");
        int idC = api.create("Task Gamma", 1, "2023-12-13", "Gamma");

        // List tasks by dueDate, then priority, then id
        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        assertEquals(idA, tasks.get(0).id);
        assertEquals(idC, tasks.get(1).id);
        assertEquals(idB, tasks.get(2).id);

        String summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task Alpha|1|2023-12-12|false|alpha%n%d|Task Gamma|1|2023-12-13|false|gamma%n%d|Task Beta|5|2023-12-12|false|beta", idA, idC, idB).trim(), summary.trim());

        // Filter by tag
        tasks = api.list(null, null, null, "beta", null, null, null);

        assertEquals(1, tasks.size());

        assertEquals(idB, tasks.get(0).id);

        summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task Beta|5|2023-12-12|false|beta", idB).trim(), summary.trim());

        // Filter by dueDate range
        tasks = api.list(null, null, null, null, "2023-12-12", "2023-12-12", null);

        assertEquals(2, tasks.size());

        assertEquals(idA, tasks.get(1).id);
        assertEquals(idB, tasks.get(0).id);

        summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task Beta|5|2023-12-12|false|beta%n%d|Task Alpha|1|2023-12-12|false|alpha", idB, idA).trim(), summary.trim());

        // Filter by priority range
        tasks = api.list(null, 1, 1, null, null, null, null);

        assertEquals(2, tasks.size());

        assertEquals(idA, tasks.get(1).id);
        assertEquals(idC, tasks.get(0).id);

        summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task Gamma|1|2023-12-13|false|gamma%n%d|Task Alpha|1|2023-12-12|false|alpha", idC, idA).trim(), summary.trim());

        // Filter by completed
        tasks = api.list(false, null, null, null, null, null, null);

        assertEquals(3, tasks.size());

        summary = api.summarize(tasks);
        assertEquals(String.format("%d|Task Alpha|1|2023-12-12|false|alpha%n%d|Task Gamma|1|2023-12-13|false|gamma%n%d|Task Beta|5|2023-12-12|false|beta", idA, idC, idB).trim(), summary.trim());

        tasks = api.list(true, null, null, null, null, null, null);

        assertEquals(0, tasks.size());

        summary = api.summarize(tasks);
        assertTrue(summary.isEmpty());
    }
}