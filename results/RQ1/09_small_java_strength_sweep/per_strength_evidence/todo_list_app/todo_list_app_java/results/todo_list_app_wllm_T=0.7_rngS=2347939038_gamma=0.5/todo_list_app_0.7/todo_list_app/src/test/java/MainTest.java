import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.API api;

    @BeforeEach
    public void setUp() {
        Main.main(new String[]{}); // Bootstrap the application
        api = new Main.API();
        api.reset(); // Ensure clean state for each test
    }

    @Test
    public void testCreateAndListTasks() {
        int id1 = api.create("Task A", 3, "2024-01-10", "Work", "Urgent");
        int id2 = api.create("Task B", 5, null, "Home");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(2, tasks.size());

        Main.TaskView taskA = tasks.stream().filter(t -> t.getId() == id1).findFirst().orElse(null);
        assertNotNull(taskA);
        assertEquals("Task A", taskA.getTitle());
        assertEquals(3, taskA.getPriority());
        assertEquals("2024-01-10", taskA.getDueIso());
        assertTrue(taskA.getTagsCsv().contains("work"));
        assertTrue(taskA.getTagsCsv().contains("urgent"));

        Main.TaskView taskB = tasks.stream().filter(t -> t.getId() == id2).findFirst().orElse(null);
        assertNotNull(taskB);
        assertEquals("Task B", taskB.getTitle());
        assertEquals(5, taskB.getPriority());
        assertNull(taskB.getDueIso());
        assertTrue(taskB.getTagsCsv().contains("home"));
    }

    @Test
    public void testEditAndDeleteTasks() {
        int id = api.create("Initial Title", 2, "2024-02-15", "Initial Tag");

        api.edit(id, "Updated Title", 4, "2024-02-20", "Updated Tag");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(1, tasks.size());

        Main.TaskView task = tasks.get(0);
        assertEquals("Updated Title", task.getTitle());
        assertEquals(4, task.getPriority());
        assertEquals("2024-02-20", task.getDueIso());
        assertTrue(task.getTagsCsv().contains("updated tag"));

        api.delete(id);
        tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(0, tasks.size());
    }

    @Test
    public void testCompletionAndFiltering() {
        int id1 = api.create("Task C", 1, "2024-03-10", "Work");
        int id2 = api.create("Task D", 2, "2024-03-20", "Personal");
        api.setCompleted(id2, true);

        List<Main.TaskView> incompleteTasks = api.list(false, null, null, null, null, null, null);
        assertEquals(1, incompleteTasks.size());
        assertEquals(id1, incompleteTasks.get(0).getId());

        List<Main.TaskView> completedTasks = api.list(true, null, null, null, null, null, null);
        assertEquals(1, completedTasks.size());
        assertEquals(id2, completedTasks.get(0).getId());

        List<Main.TaskView> workTasks = api.list(null, null, null, "work", null, null, null);
        assertEquals(1, workTasks.size());
        assertEquals(id1, workTasks.get(0).getId());

        List<Main.TaskView> priorityFilteredTasks = api.list(null, 2, 2, null, null, null, null);
        assertEquals(1, priorityFilteredTasks.size());
        assertEquals(id2, priorityFilteredTasks.get(0).getId());

        List<Main.TaskView> dueDateFilteredTasks = api.list(null, null, null, null, "2024-03-15", "2024-03-15", null);
        assertEquals(1, dueDateFilteredTasks.size());
        assertEquals(id1, dueDateFilteredTasks.get(0).getId());
    }

    @Test
    public void testSorting() {
        api.create("Task E", 3, "2024-04-10", "Tag1");
        api.create("Task F", 2, "2024-04-05", "Tag2");
        api.create("Task G", 3, null, "Tag3");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        assertEquals(3, tasks.size());

        assertEquals("2024-04-05", tasks.get(0).getDueIso()); // earliest due date
        assertEquals(null, tasks.get(2).getDueIso()); // null due date comes last
        assertEquals(3, tasks.get(2).getPriority()); // higher priority within null due dates
    }

    @Test
    public void testSummarize() {
        int id1 = api.create("Task H", 4, "2024-05-01", "TagX");
        int id2 = api.create("Task I", 1, null, "TagY");

        List<Main.TaskView> tasks = api.list(null, null, null, null, null, null, null);
        String summary = api.summarize(tasks);

        String expectedSummary = String.format("%d|Task H|4|2024-05-01|false|tagx\n%d|Task I|1||false|tagy", id1, id2);
        assertEquals(expectedSummary, summary);
    }

    @Test
    public void testValidation() {
        assertThrows(IllegalArgumentException.class, () -> api.create("", 1, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 0, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 6, "2024-01-01"));
        assertThrows(IllegalArgumentException.class, () -> api.create("Valid Title", 3, "invalid-date"));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 0, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 6, null));
        assertThrows(IllegalArgumentException.class, () -> api.edit(1, null, 3, "invalid-date"));
    }
}